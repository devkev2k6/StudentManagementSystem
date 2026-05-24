package sms.util;

// Prints data as aligned ASCII tables in the console
public class TablePrinter {

    private TablePrinter() {}

    public static void printDivider(int width) {
        System.out.println("-".repeat(width));
    }

    public static void printHeader(String title, int width) {
        printDivider(width);
        System.out.printf("| %-" + (width - 4) + "s |\n", title);
        printDivider(width);
    }

    public static void printRow(String... cols) {
        StringBuilder sb = new StringBuilder("| ");
        for (String col : cols) {
            sb.append(String.format("%-20s", col)).append(" | ");
        }
        System.out.println(sb);
    }

    public static void printEmptyMessage(String msg) {
        System.out.println("  >> " + msg);
    }
}
