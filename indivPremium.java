class indivPremium extends Parent {
    public indivPremium(String user){
        super(user);
    }

    public void PremiumAcc() {
        System.out.println("You upgraded to Premium User!");
        System.out.println("-------------------------------------------");
        System.out.println("Premium Features includes: ");
        Parent parent = new Parent(user);
        parent.PremFeatures();
        System.out.println();
        System.out.println("Monthly charge will be: 169Php");
    }   

}
