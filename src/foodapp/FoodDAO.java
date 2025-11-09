
package foodapp;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class FoodDAO {
    public void addFood(FoodItem f){
        String sql = "INSERT INTO food_items(name, category, price, quantity) VALUES(?,?,?,?)";
        try(Connection con=DBConnection.getConnection();
                PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1, f.getName());
            ps.setString(2,f.getCategory());
            ps.setDouble(3,f.getPrice());
            ps.setInt(4, f.getQuantity());
            ps.executeUpdate();
            System.out.println("Added: "+f.getName());
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public List<FoodItem> getAll(){
        List<FoodItem> list = new ArrayList<>();
        String sql = "Select * from food_items";
        try(Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)){
            
            while(rs.next()){
                list.add(new FoodItem(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                ));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }
    
    public boolean update(FoodItem f){
        String sql = "Update food_items SET name=?,category=?,price=?,quantity=? WHERE id=?";
        try(Connection con=DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, f.getName());
            ps.setString(2,f.getCategory());
            ps.setDouble(3,f.getPrice());
            ps.setInt(4, f.getQuantity());
            ps.setInt(5, f.getId());
            return ps.executeUpdate()>0;        
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean delete(int id) {
        String sql = "DELETE FROM food_items WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
    
    public FoodItem findById(int id){
         String sql = "SELECT * FROM food_items WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new FoodItem(rs.getInt("id"),rs.getString("name"),rs.getString("category"),rs.getDouble("price"),rs.getInt("quantity"));
                }
            }
        }catch(Exception e){e.printStackTrace();
        }
         return null;
    }
    
}
