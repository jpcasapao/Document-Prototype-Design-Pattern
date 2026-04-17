public class Main {
    public static void main(String[] args) {

        DocumentRegistry registry = new DocumentRegistry();

        System.out.println();

        PdfDocument pdf1 = registry.createPdfDocument("annual_report_2024.pdf", "Acme Corp", 150);
        pdf1.open();
        System.out.println(pdf1.getType());
        System.out.println();

        TextDocument txt1 = registry.createTextDocument("meeting_notes.txt", "UTF-8", 250);
        txt1.open();
        System.out.println(txt1.getType());
        System.out.println();

        SpreadsheetDocument sheet1 = registry.createSpreadsheetDocument("sales_data_q1.xlsx", 1000, 20);
        sheet1.open();
        System.out.println(sheet1.getType());
        System.out.println();

        PdfDocument pdf2 = registry.createPdfDocument("summary_report.pdf", "Acme Corp", 30);
        pdf2.open();
    }
}