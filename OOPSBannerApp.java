public class OOPSBannerApp {

    // Method to generate the pattern for the letter 'O'
    public static String[] getOPattern() {
        return new String[] {
            "  *** ",
            " ** ** ",
            "** **",
            "** **",
            "** **",
            " ** ** ",
            "  *** "
        };
    }

    // Method to generate the pattern for the letter 'P'
    public static String[] getPPattern() {
        return new String[] {
            "****** ",
            "** ** ",
            "** ** ",
            "****** ",
            "** ",
            "** ",
            "** "
        };
    }

    // Method to generate the pattern for the letter 'S'
    public static String[] getSPattern() {
        return new String[] {
            " ***** ",
            "** ",
            "** ",
            " ***** ",
            "     **",
            "     **",
            " ***** "
        };
    }

    public static void main(String[] args) {
        // Step 2: Call the methods to get the patterns
        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        // Step 3: Assemble and print each line using a loop
        for (int i = 0; i < oPattern.length; i++) {
            // Print O, O, P, S segments joined by spaces for the banner effect
            System.out.println(oPattern[i] + "  " + oPattern[i] + "  " + pPattern[i] + "  " + sPattern[i]);
        }
    }
}