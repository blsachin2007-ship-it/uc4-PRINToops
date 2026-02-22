public class OOPSBannerApp {

    public static void main(String[] args) {
        displayBanner();
    }

    // Method to display OOPS in banner format
    public static void displayBanner() {

        String[] banner = {

            " *****    *****    ******    ***** ",
            "*     *  *     *   *     *  *      ",
            "*     *  *     *   ******     ***  ",
            "*     *  *     *   *              *",
            " *****    *****    *         ***** "

        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}