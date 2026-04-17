class DocumentRegistry {
    private PdfDocument pdfPrototype;
    private TextDocument textPrototype;
    private SpreadsheetDocument spreadsheetPrototype;

    public DocumentRegistry() {
        pdfPrototype = new PdfDocument();
        textPrototype = new TextDocument();
        spreadsheetPrototype = new SpreadsheetDocument();
    }

    public PdfDocument createPdfDocument(String fileName, String author, int pages) {
        PdfDocument doc = (PdfDocument) pdfPrototype.clone();
        doc.setData(fileName, author, pages);
        return doc;
    }

    public TextDocument createTextDocument(String path, String encoding, int words) {
        TextDocument doc = (TextDocument) textPrototype.clone();
        doc.setData(path, encoding, words);
        return doc;
    }

    public SpreadsheetDocument createSpreadsheetDocument(String name, int rows, int cols) {
        SpreadsheetDocument doc = (SpreadsheetDocument) spreadsheetPrototype.clone();
        doc.setData(name, rows, cols);
        return doc;
    }
}