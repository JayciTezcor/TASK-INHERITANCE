class famPremium extends Parent  {
    public famPremium(String user){
        super(user);
    }
    
    public void famPremFeatures(){
        System.out.println("You upgraded to Premium Family User!");
        System.out.println("-------------------------------------------");
        System.out.println("Premium Features includes: ");
        Parent parent = new Parent(user);
        parent.PremFeatures();
        System.err.println();
        System.out.println("Additional: ");
        System.out.println();
        System.out.println("6 Individual Accounts for the family");
        System.out.println("Parental Controls: The Plan Manager (the person who pays) can toggle Explicit Content Filters for other members");
        System.out.println();
        System.out.println("Monthly charge will be: 279Php");
    }
}
