public class GameLobby {
    static void main() {
        int playerAge = 18;
        int coins = 120;
        int entryFess = 5;
        boolean isBanned = false;

        int coinsAfterEntry = coins - entryFess;
        boolean hasEnoughCoins = coins >= entryFess;
        boolean isAdult = playerAge >= 18;

        boolean canPlayerEnter = isAdult && hasEnoughCoins && !isBanned;

        System.out.println(canPlayerEnter);

        // Automatic Widening
        int marks = 90;
        double marksAsDecimal = marks;

        System.out.println("Marks: " + marksAsDecimal);

        //Manual Casting
        double playerScore  = 87.9;
        int roundedScore = (int) playerScore;

        System.out.println("Rounded Score: " + roundedScore);
     }
}
