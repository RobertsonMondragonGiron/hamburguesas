package com.burger.service;
import com.burger.dao.VentaDAO;
import com.burger.model.Venta;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportService {
    private final VentaDAO dao = new VentaDAO();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public void printDailyReport() throws SQLException {
        LocalDateTime from = LocalDate.now().atStartOfDay();
        LocalDateTime to   = from.plusDays(1);
        List<Venta> ventas = dao.findByPeriod(from, to);

        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage();
            doc.addPage(page);
            try (PDPageContentStream cs = new PDPageContentStream(doc, page)) {
                cs.beginText();
                cs.setFont(PDType1Font.HELVETICA_BOLD, 12);
                cs.newLineAtOffset(100, 700);
                cs.showText("Reporte diario " + fmt.format(from));
                cs.newLineAtOffset(0, -20);
                BigDecimal total = BigDecimal.ZERO;
                for (Venta v : ventas) {
                    cs.showText("Venta #" + v.id() + " total: " + v.total());
                    cs.newLineAtOffset(0, -15);
                    total = total.add(v.total());
                }
                cs.showText("Gran total: " + total);
                cs.endText();
            }
            doc.save("reporte_diario.pdf");
            System.out.println("PDF guardado → reporte_diario.pdf");
        } catch (IOException ex) { ex.printStackTrace(); }
    }
}