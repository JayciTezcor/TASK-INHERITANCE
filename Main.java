import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("                  SPOTIFY");
        System.out.println();
        System.out.print("Enter Username: ");
        String userName = user.nextLine();
        System.out.println();
        System.out.println("===========================================");
        System.out.println();
        System.out.println("You are now logged in as Non Premium User: " + userName);
        System.out.println();
        
        Parent non = new Parent(userName);
        non.nonPremFeatures();
    
        System.out.println();
        System.out.println("-------------------------------------------");
        System.out.println();
        System.out.print("You want to upgrade to a Premium User? (Yes/No): ");
        String c = user.nextLine();



        System.out.println();
        System.out.println("===========================================");
        System.out.println();
        if (c.equals("Yes")){
            System.out.println("");
        } else{
            System.out.println();
            System.out.println("Continuing Free Premium Plan!");
            System.out.println();
            System.out.println("===========================================");
            return;
        }

        System.out.println("1. Gcash");
        System.out.println("2. MasterCard");
        System.out.println("3. Visa");
        System.out.println("4. Load Balance");
        System.out.println();
        System.out.print("Enter desired payment method: ");
        String pay = user.nextLine();

        String assign = "";

        if (pay.equals ("1")){
             assign = "Gcash";
        } else if (pay.equals ("2")) {
             assign = "MasterCard"; 
        } else if (pay.equals ("3")) {
             assign = "Visa"; 
        } else if (pay.equals ("4")){
             assign = "Load Balance"; 
        }
       

        
        Parent payParent = new Parent(userName);
        payParent.assignPayMethod(assign);
        System.out.println();

        payParent.payMethod();


        System.out.println();
        System.out.println("1. Premium Individual(169/monthly)");
        System.out.println("2. Premium Duo(229/monthly)");
        System.out.println("3. Premium Family(279/monthly)");
        System.out.println("4. Premium Student(85/monthly)");

        System.out.println();

        System.out.println("===========================================");
        
        System.out.println();

        System.out.print("Enter Choice: ");
        int choice = user.nextInt();
        System.out.println("-------------------------------------------");
        System.out.println();

        switch(choice){

            case 1:
                indivPremium indiv = new indivPremium(userName);
                indiv.PremiumAcc(); break;
            
            case 2:
                duoPremium duo = new duoPremium(userName);
                duo.duoPremFeatures(); break;

            case 3: 
                famPremium fam = new famPremium(userName);
                fam.famPremFeatures(); break;
            
            case 4:
                studentPremium stud = new studentPremium(userName);
                stud.studentPremFeatures(); break;
        }

        System.out.println();
        System.out.println("===========================================");
        System.out.println("THANK YOU FOR USING SPOTIFY!!");
    }
}