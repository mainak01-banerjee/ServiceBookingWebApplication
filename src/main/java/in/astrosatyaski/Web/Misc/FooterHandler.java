package in.astrosatyaski.Web.Misc;

import com.itextpdf.kernel.events.IEventHandler;
import com.itextpdf.kernel.events.Event;
import com.itextpdf.kernel.events.PdfDocumentEvent;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.font.PdfFontFactory;

public class FooterHandler implements IEventHandler {

    private String secret;
    private String supportNumber;

    public FooterHandler(String secret, String supportNumber) {
        this.secret = secret;
        this.supportNumber = supportNumber;
    }

    @Override
    public void handleEvent(Event event) {
        PdfDocumentEvent docEvent = (PdfDocumentEvent) event;
        PdfDocument pdfDoc = docEvent.getDocument();
        PdfPage page = docEvent.getPage();
        int pageNumber = pdfDoc.getPageNumber(page);
        int totalPages = pdfDoc.getNumberOfPages();

        PdfCanvas canvas = new PdfCanvas(page);

        float x = page.getPageSize().getWidth() / 2;
        float y = 20; // distance from bottom

        try {
            canvas.beginText();
            canvas.setFontAndSize(PdfFontFactory.createFont(), 9);
            canvas.moveText(x - 200, y);
            canvas.showText("Secret: " + secret + " | Only downloadable for 7 days | Support: " + supportNumber
                    + " | Page " + pageNumber + " of " + totalPages);
            canvas.endText();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            canvas.release();
        }
    }
}
