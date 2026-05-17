public class TestPart1 {
    public static void main(String[] args) {

        TransitHub tr1 = new TransitHub("Unaizah Hub", "Unaizah");
        TransitHub tr2 = new TransitHub("Buraydah Hub", "Buraydah");
        Route r = new Route("Ryiadh", 200);
        Route r1 = new Route("Unaizah", 500);
        
        Vehicle v = new Vehicle(1220, 200, 20, 12);
        Bus b = new Bus(1220, 200, 20, 10, true);
        Train t = new Train(1100, 400, 100, 50, 15);
        
        Passenger p1 = new Passenger("Abdullah", 30); 
        Passenger p2 = new Passenger("Khalid", 50);
        
        TransitPass tp1 = new TransitPass(1120993490, 1200, "2026-2-23");
        TransitPass tp2 = new TransitPass(99887766, 200, "2027-1-1");
        
        CreditCard cr1 = new CreditCard(180, "1234123412341234", "2026-4-23", 232, "Abdullah");
        CreditCard cr2 = new CreditCard(300, "1234432112344321", "2026-2-23", 243, "Nasser");

        p1.addPass(tp1);
        p1.addCreditCard(cr1);
        p1.addCreditCard(cr2);
        p2.addPass(tp2);



        System.out.println("1- Testing Hubs & Routes");
        tr1.addRoute(r);
        tr1.addRoute(r1);
        System.out.println("Hubs in system: " + tr1.getHubNames()); 
        System.out.println("Average Route Distance: " + tr1.getAverageRouteDistance() + " KM\n");

        System.out.println("2- Testing Boarding");
        System.out.println("Abdullah boarding Bus:");
        p1.board(b, r, tp1.getPassID());
        
        System.out.println("\nKhalid boarding Train:");
        p2.board(t, r1, tp2.getPassID());
        System.out.println("");

        System.out.println("3- Testing Top-up & Redeem");
        p1.topUpPass(1, tp1.getPassID(), 121);
        p1.redeem(tp1.getPassID());
        System.out.println("");

        System.out.println("4- Final Passengers Status");
        System.out.println("|Abdullah Status|");
        System.out.println("Transit Pass Balance: " + tp1.getBalance());
        System.out.println("Credit Card Balance: " + cr1.getBalance());
        System.out.println("Points: " + p1.getPoints() + "\n");

        System.out.println("|Khalid Status|");
        System.out.println("Transit Pass Balance: " + tp2.getBalance());
        System.out.println("Points: " + p2.getPoints() + "\n"); 

    }
}