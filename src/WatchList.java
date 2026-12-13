public class WatchList {
    static void main() {
        // store anime series
        String topPick = "Demon Slayer";
        String ogTitle = new String("Attack of Titan");

        System.out.println(topPick);
        System.out.println(ogTitle);

        System.out.println(topPick.toUpperCase());
        System.out.println(topPick.toLowerCase());
        System.out.println(topPick.length());
        System.out.println(topPick.charAt(0));

        System.out.println(topPick.contains("m"));
        System.out.println(topPick.contains("z"));

        System.out.println(topPick == ogTitle);

        // equals method
        String s1 = new String("John");
        String s2 = new String("John");

        System.out.println(s1 == s2);       // false — different  references
        System.out.println(s1.equals(s2));  // true  — same characters

        System.out.println(formatAnimeTitle(ogTitle));

        // arrays
        String[] watchList = {
                "Jujutsu Kaisen", "One Piece", "Jojo's Bizarre Adventure", "I Parry Everything", "One Punch Man"
        };
        String[] recommendedList = new String[3];

        System.out.println("Watch list:");

        // Enhanched for loop
        for (String anime : watchList) {
            System.out.print(anime + ", " );
        }

        System.out.println("\nRecommended list:");
        for (String anime : recommendedList) {
            System.out.println(anime);
        }
    }

        // Declare custom method or function

        static String formatAnimeTitle(String animeTitle){
            System.out.println("Before format: " + animeTitle );
            return animeTitle.toLowerCase();

    }
}
