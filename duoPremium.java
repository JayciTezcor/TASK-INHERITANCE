class duoPremium extends Parent {
    public duoPremium(String user){
        super(user);
    }

    public void duoPremFeatures(){
        System.out.println("You upgraded to Premium Duo User!");
        System.out.println("-------------------------------------------");
        System.out.println("Premium Features includes: ");
        Parent parent = new Parent(user);
        parent.PremFeatures();
        System.err.println();
        System.out.println("Additional: ");
        System.out.println();
        System.out.println("Two Premium ad-free accounts for each user");
        System.out.println("Duo Mix: a shared, automatically updated playlist based on both users' listening habits.");
        System.out.println();
        System.out.println("Monthly charge will be: 229Php");
    }
}