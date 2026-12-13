public class CourseAccess {
    static void main() {
        String paymentStatus = "SUCCESS";

        if (paymentStatus.equals("SUCCESS")) {
            System.out.println("You have successfully logged in");
        }
        else if(paymentStatus.equals("FAILURE")) {
            System.out.println("Payment Status is not successful");
        }
        else if(paymentStatus.equals("UNAUTHORIZED")) {
            System.out.println("Unauthorized User");
        }
        else {
            System.out.println("Access denied");
        }

        // Switch conditions

        switch (paymentStatus) {
            case "SUCCESS" -> System.out.println("You have successfully logged in");
            case "FAILURE" -> System.out.println("Payment Status is not successful");
            case "UNAUTHORIZED" -> System.out.println("Unauthorized User");
            default -> System.out.println("Access denied");
        }

        // for loop

        for(int lesson = 1; lesson <= 5; lesson++) {
            System.out.println("Lesson " + lesson + " is completed");
        }

        // while loop
        int playing_forzaHorizon = 1;

        while(playing_forzaHorizon <= 5) {

            System.out.println("Playing forza horizon " + playing_forzaHorizon + " number of times");
            playing_forzaHorizon++;
        }
    }
}
