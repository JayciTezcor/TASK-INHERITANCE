import java.util.Scanner;
class studentPremium extends Parent {
    public studentPremium(String user){
        super(user);
    }

    public void studentPremFeatures(){
        Scanner s = new Scanner(System.in);
        
        System.out.println("Student Verification Required");

        System.out.print("Enter Full Student Name: ");
        String studName = s.nextLine();

        System.out.print("Enter University: ");
        String uniName = s.nextLine();
        System.out.println();
        System.out.println("===========================================");
        System.out.println();
        System.out.println("Verification Complete");
        System.out.println();
        System.out.println("Student: " + studName);
        System.out.println("University: " + uniName);
        
        System.out.println("IS VERIFIED");
        System.out.println();
        System.out.println("===========================================");
        System.out.println();
        System.out.println("You upgraded to Premium Student User!");
        System.out.println("-------------------------------------------");
        System.out.println("Premium Features includes: ");
        Parent parent = new Parent(user);
        parent.PremFeatures();
        System.out.println();
        System.out.println("Monthly charge will be: 85Php");
    }
}
