
package petstore;

import java.util.InputMismatchException;
import java.util.ArrayList;
import java.util.Scanner;


import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
//GUI imports

public class PetStoreApp extends Application {

    @Override
    public void start(Stage stage) {
        // GridPane 
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(30));
        grid.setBackground(new Background(new BackgroundFill(Color.PINK, null, null)));

        //Name of store
        Text msg = new Text("**La Bella Paw**");//Store Name
        msg.setFont(Font.font("Tahoma", FontWeight.EXTRA_BOLD, 16));
        msg.setFill(Color.DARKBLUE);
        grid.add(msg, 0, 0, 2, 1);

        // Center text area
        TextArea tArea = new TextArea();
        tArea.setEditable(false);
        grid.add(tArea, 0, 1, 2, 2);

        // Button and
        Button btn = new Button("Display Items");
        btn.setTextFill(Color.AZURE);
        btn.setBackground(new Background(new BackgroundFill(Color.DARKBLUE, null, null)));
        btn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
              
                //inside the gui
                ArrayList<Item> list = new ArrayList<>();
                fillList(list);
                String s = "";
                for (Item item : list) {
                    s += item + "\n=========================\n";
                }
                tArea.setText(s);
            }
        });
        grid.add(btn, 1, 3);

        // Scene, Stage 
        Scene scene = new Scene(grid, 400, 300);
        stage.setScene(scene);
        stage.setTitle("La Bella Paw");
        stage.setResizable(false);
        stage.show();
    }
  
    
    
    public static void main(String[] args){

     
        
ArrayList<Item>list=new ArrayList<>();
Scanner input=new Scanner(System.in);
    fillList(list);
      
int x=0;
  Order order=null;       
        do {
            try{
            System.out.println("1|   Accessories");
            System.out.println("2|   Pets Lists");
            System.out.println("3|   Place An Order");
            System.out.println("4|   Cancel The Order");
            System.out.println("5|   Display The Order");
            System.out.println("6|   Read From File");
            System.out.println("7|   Save Order");
            System.out.println("8|   GUI");
            System.out.println("9|   Exit");
            
            x=input.nextInt(); //catch
            
            switch (x) {
                
                case 1://Accesory
                    System.out.println("====All Accesories====");
                    for (Item e:list ) {
                     if (e instanceof Accessory) {
                            System.out.println(e);
                            System.out.println("--------------");
                     }   
                }
                    break;
                    
                case 2://Pet
                          System.out.println("====All Pets====");
                    for (Item e:list ) {
                     if (e instanceof Pet) {
                            System.out.println(e);
                            System.out.println("--------------");
                     }   
                }
                    break;
                case 3://Place Order
                   
                    int numOfItem;
                    System.out.println("To Make an Order Some Informaiton Are Needed");
                       Owner c1=new Owner();  //Start of owner info
                      
         System.out.print("Enter Your Name: ");
         c1.setName(input.next());
         System.out.print("Enter Your Phone Number: ");
         c1.setPhone(input.next());//End of owner info
         
         //need to display a message here
         
                    System.out.println("How Many Items Are You Planning To Buy?");
                  numOfItem=input.nextInt();
               if(numOfItem<=0){
                   System.out.println("Invalid Number!");
                   break;
              }else{//for item size
               Item [] t1=new Item[numOfItem];
                   for (int i = 0; i < t1.length; i++) {
                    
                       System.out.printf("Enter The ID Of Item %d: ",i+1); //look up a product
                      int id=input.nextInt();
                   boolean find=false;
                       for (Item item : list) {
                           if(item.getID()==id){
                             t1[i] =item;  
                               find=true;
                               System.out.println("Item Found!");// need to check output
                           }
                           
                       }if (!find){
                        System.out.printf("Item With id:%d is not found!\n",id);}
                      
                   }//end of loop
                order=new Order(c1,t1);
               
               
               
               }//end of else    
                    
                    System.out.println("Confirm The Following Order");
                    order.print();
                  
                    System.out.println("==========");
                    System.out.println("To Confirm Your Order Type \"Yes\" To Cancel Type \"No\"");
                  String confirm=input.next();
                  if(confirm.equals("Yes")){
                        order.setStatus("Confirmed");
                      System.out.println("Your Order Is Cofirmed!");
                           System.out.println("Thank You!");
                  }else if(confirm.equals("No")){
                            order=null;
                   System.out.println("Your Order Is Canceled!");
                      
                  }else{   
                
                   System.out.println("Invalid!");
                 
       
                  }
                  
                      break;//End of case 3
                  
                case 4://Cancel Order
                if(order==null){
                    System.out.println("You Did Not Make an Order Yet"); 
                }else{
                    System.out.println("To Confirm Your Cancellation Type \"Yes\" To Keep The Order Type \"No\"");
                  String cancel=input.next();
                  if(cancel.equals("Yes")){
                      
                       order.setStatus("Cancelled");
                    System.out.println("Your Order Is Canceled");   
                  }if(cancel.equals("No")){
                      
                   System.out.println("Your Order Is Not Canceled");
       
                  }else{   
                
                   System.out.println("Invalid!");
                }
                }
                    
                    
                      break;
                      
                case 5: //Display Order
              if(order!=null)
                    order.print();
              else
                        System.out.println("You Have No Order To Display");
                      break;//End of case 5
                 
                 case 6://Read from text file
                        ReadText rt = new ReadText();
                        rt.openTextFile("Order.txt");
                        rt.readFromFile();
                        rt.closeFile();
                        break;     
                      
                           case 7://Save/Write to text file
                       WriteText wf = new WriteText();
    wf.openTextFile("Order.txt");

           if (order == null) {
            System.out.println("No order has been placed yet.");
        } else {
       
        order.print();

        
        wf.writeToFile(order);
        System.out.println("Order saved to order.txt");
    }

    wf.closeFile();
    break;
          
    
                           case 8://GUI
                                launch(args);
                                break;
    
    
                case 9://Exit
                    System.out.println("Exsting System");
                    
                      break;//end of case 
                      
                      
                      
                      
                default:
                    System.out.println("Invalid Option!");
            }
            
            }catch (InputMismatchException ex) {
                System.err.println("Invalid input Type!");
                input.nextLine();
            } catch (NullPointerException ex) {
                System.err.println(ex);
            } catch (ClassCastException ex) {
                System.err.println(ex);
            } catch (ArrayIndexOutOfBoundsException ex) {
                System.err.println(ex);
            } catch (Exception ex) {
                System.err.println(ex);
            }  
            
        } while (x!=9);



        
        
        } 
public static void fillList(ArrayList<Item>list){
 list.add(new Toy(true,"Apple Laws",112,"Mice for Cats",13.4));
 list.add(new Food(10,"Royal Canin",121,"Dry Food for Dogs",20));
 
 list.add(new Cat(true,'F',"Orange",2,true,221,"Cute curios Cat",350));
  list.add(new Dog("Low",true,'M',"Black",5,false,231,"Well Trained Shephred",5300));   
}
  


}
