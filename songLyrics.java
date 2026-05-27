
public class songLyrics {

    // color codes
    static final String RESET   = "\033[0m";
    static final String CYAN    = "\033[96m";
    static final String YELLOW  = "\033[93m";
    static final String MAGENTA = "\033[95m";
    static final String BOLD    = "\033[1m";
    static final String DIM     = "\033[2m";


    static final Object[][] lyrics = {
            {2,   "Sun Mere Humsafar"},
            {5,   "Kya Tujhe Itni Si~Bhi Khabar"},
            {10,  "🎵🎶  Instrumental  🎶🎵"},
            {30,   "Sun Mere Humsafar"},
            {34,   "Kya Tujhe Itni Si~Bhi Khabar"},
            {40,   "Ki Teri Saansein Chalti Jidhar"},
            {45,  "Rahunga Bas Wahi~Umrr Bhar"},
            {50,  "Rahunga Bas Wahi~Umrr Bhar~Haaye"},
            {54,  ""},
            {55,  "Jitni Haseen Ye Mulaqatein Hai"},
            {61,  "Unse Bhi Pyari Teri Baatein Hai"},
            {66,  "Baaton Mein Teri Jo Kho Jaate Hai"},
            {70,  "Aau Na Hosh Mein Main Kabhi"},
            {75,  "Baahon Mein Hai Teri Zindagi~Haaye"},
            {79,  ""},
            {81,  "Sun Mere Humsafar"},
            {85,  "Kya Tujhe Itni Si~Bhi Khabar"},
            {90,  ""},
            {100,  "🎵🎶🎼  Instrumental  🎼🎶🎵"},
            {101,  "Zaalima tere ishqich mai ho gaiya kamli haaaayee"},
            {117,  "Main Toh Yun Khada Kis"},
            {119,  "Soch Mein Pada Tha"},
            {122,  "Kaise Jee Raha Tha Main Deewana"},
            {127,  "Chupke Se Aake Tune"},
            {129,  "Dil Mein Sama Ke Tune"},
            {132,  "Chhed Diya Kaisa Yeh Fasana"},
            {135,  ""},
            {136,  "Oo~Muskurana Bhi Tujhi Se Sikha Hai"},
            {141,  "Dil Lagane Ka Tu Hi Tareeka Hai"},
            {147,  "Aitbaar Bhi Tujhi Se Hota Hai"},
            {151,  "Aau Na Hosh Mein Main Kabhi"},
            {157,  "Baahon Mein Hai Teri Zindagi~Haaye"},
            {160,  ""},
            {161, "Hai nahi tha pata"},
            {166, "ki tujhe maan lunga khuda"},
            {171, "Ki Teri galiyon me is qadar"},
            {177, "Aaunga har pahar"},
            {182, "sun mere humsafar"},
            {186,   "Kya Tujhe Itni Si~Bhi Khabar"},
            {192,   "Ki Teri Saansein Chalti Jidhar"},
            {197,  "Rahunga Bas Wahi~Umrr Bhar"},
            {202,  "Rahunga Bas Wahi~Umrr Bhar~Haaye"},

            {205, ""},
    };


    static void typewriter(String line, int delayMs) throws InterruptedException {
        for (char ch : line.toCharArray()) {
            System.out.print(ch);
            System.out.flush();
            Thread.sleep(delayMs);
        }
        System.out.println();
    }

    static void printHeader() {
        System.out.println(YELLOW + BOLD + "═".repeat(47) + RESET);
        System.out.println(YELLOW + BOLD + "   🎵  Humsafar — Badrinath Ki Dulhania  🎵" + RESET);
        System.out.println(YELLOW + BOLD + "═".repeat(47) + RESET);
        System.out.println();
    }

    static void printFooter() {
        System.out.println();
        System.out.println(YELLOW + BOLD + "═".repeat(47) + RESET);
        System.out.println(YELLOW + BOLD + "   🎶  End of Song  🎶" + RESET);
        System.out.println(YELLOW + BOLD + "═".repeat(47) + RESET);
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {

        // Clear terminal
        System.out.print("\033[H\033[2J");
        System.out.flush();

        printHeader();

        // Countdown
        for (int i = 3; i >= 1; i--) {
            System.out.print(DIM + "\r   ♪ Starting in " + i + "..." + RESET);
            System.out.flush();
            Thread.sleep(1000);
        }
        System.out.print("\r" + " ".repeat(30) + "\r");
        System.out.flush();

        long startTime = System.currentTimeMillis();

        for (Object[] entry : lyrics) {
            int timestamp = (int) entry[0];
            String line   = (String) entry[1];

            long elapsed   = System.currentTimeMillis() - startTime;
            long waitTime  = (timestamp * 1000L) - elapsed;
            if (waitTime > 0) {
                Thread.sleep(waitTime);
            }

            if (line.isEmpty()) {
                System.out.println();
            } else if (line.contains("Instrumental") || line.contains("🎵")) {
                System.out.println("  " + MAGENTA + line + RESET);
            } else if (line.startsWith("Sun Mere Humsafar") || line.startsWith("Kya Tujhe")) {
                // Highlight chorus in yellow bold
                typewriter("  " + YELLOW + BOLD + line + RESET, 40);
            } else {
                typewriter("  " + CYAN + line + RESET, 30);
            }
        }

        printFooter();
    }
}