package com.springbootapplication.invoice.service;

import com.springbootapplication.invoice.model.Invoice;
import com.springbootapplication.invoice.model.invoiceItem;
//import org.openpdf.text.Document;
//import org.openpdf.text.Paragraph;
//import org.openpdf.text.pdf.PdfWriter;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfGeneratorService {
    public byte[] generate(Invoice invoice) {

        try {

            ByteArrayOutputStream output = new ByteArrayOutputStream();

            Document document = new Document();

            PdfWriter.getInstance(
                    document,
                    output
            );

            document.open();

            document.add(new Paragraph("INVOICE"));

            document.add(new Paragraph("Customer: " + invoice.getCustomerName()));

            document.add(new Paragraph("Invoice Number: " + invoice.getInvoiceNumber()));

            document.add(new Paragraph(" "));

            for(invoiceItem item : invoice.getItems())
            {

                document.add(new Paragraph(item.getProductName() + " Qty:" + item.getQuantity() + " Price:" + item.getUnitPrice()));
            }

            document.add(new Paragraph("Subtotal: " + invoice.getSubtotal()));

            document.add(new Paragraph("Tax: " + invoice.getTax()));

            document.add(new Paragraph("Total: " + invoice.getTotal()));

            document.close();

            return output.toByteArray();

        }
        catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}

