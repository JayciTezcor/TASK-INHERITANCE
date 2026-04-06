class Parent{
    protected String user;
    protected String payMethod = "";
    protected int accBalance;

    public Parent(String user){
        this.user = user;
    }

    public void assignPayMethod(String method){
        this.payMethod = method;
    }

    public void payMethod(){
        System.out.println("Pyment method: " + payMethod);
        System.out.println("-------------------------------------------");
    }
    
    public void billingSys(){
        
    }

    public void nonPremFeatures() {
        System.out.println("Free Plan Features");
        System.out.println("Music streaming with ads");
        System.out.println("6 Skips per hour");
        System.out.println("Only Shuffle mode");
    }

    public void PremFeatures(){
        System.out.println();
        System.out.println("Ad-Free Listening");
        System.out.println("Offline Downloads");
        System.out.println("On-Demand Playback");
        System.out.println("Higher Sound Quality");
    }
} 
