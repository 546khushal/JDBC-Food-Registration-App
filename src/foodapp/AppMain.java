
package foodapp;

import java.util.List;
import java.util.Scanner;


public class AppMain {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in); 
        FoodDAO dao = new FoodDAO();
        
        while(true){
            System.out.println("\n=== Food Management ===");
            System.out.println("1. Add Food");
            System.out.println("2. List All");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Search by id");
            System.out.println("6. Exit");
            System.out.print("Enter your Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();
            switch(ch){
                case 1:
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Category: "); String cat = sc.nextLine();
                    System.out.print("Price: "); double price = sc.nextDouble();
                    System.out.print("Quantity: "); int qty = sc.nextInt(); sc.nextLine();
                    dao.addFood(new FoodItem(name,cat,price,qty));
                    break;
                case 2:
                    List<FoodItem> list = dao.getAll();
                    list.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    FoodItem f = dao.findById(uid);
                    
                    if(f==null){
                        System.out.println("Not found"); 
                        break; 
                    }
                    System.out.print("New Name ("+f.getName()+"): ");
                    String nn = sc.nextLine();
                    System.out.print("New Category ("+f.getCategory()+"): "); 
                    String nc = sc.nextLine();
                    System.out.print("New Price ("+f.getPrice()+"): "); 
                    double np = sc.nextDouble();
                    System.out.print("New Qty ("+f.getQuantity()+"): "); 
                    int nq = sc.nextInt(); sc.nextLine();
                    f.setName(nn.isEmpty()?f.getName():nn);
                    f.setCategory(nc.isEmpty()?f.getCategory():nc);
                    f.setPrice(np);
                    f.setQuantity(nq);
                    
                    dao.update(f);
                    break;
                case 4:
                    System.out.print("ID to delete: "); 
                    int did = sc.nextInt(); 
                    sc.nextLine();
                    dao.delete(did);
                    break;
                case 5:
                    System.out.print("Enter ID : ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    FoodItem fs = dao.findById(sid);
                    System.out.print("Id : "+fs.getId());
                    System.out.print("Name: "+fs.getName());
                    System.out.print("Category: "+fs.getCategory());
                    System.out.print("Price: "+fs.getPrice());
                    System.out.print("Quantity: "+fs.getQuantity());
                    break;
                case 6:
                    System.out.println("Bye");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid");
            }   
            
            
        }
    }
}
