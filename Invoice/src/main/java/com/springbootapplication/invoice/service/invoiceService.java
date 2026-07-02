package com.springbootapplication.invoice.service;

import com.springbootapplication.invoice.model.Invoice;
import com.springbootapplication.invoice.model.invoiceItem;
import com.springbootapplication.invoice.repository.invoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.*;

@Service
public class invoiceService {

    private final invoiceRepository repository;

    private final PdfGeneratorService pdfGeneratorService;

    public invoiceService(PdfGeneratorService pdfGeneratorService, invoiceRepository repository){
        this.pdfGeneratorService = pdfGeneratorService;
        this.repository = repository;
    }

    public Invoice createInvoice(Invoice invoice){
        double subtotal = 0;

        for(invoiceItem item : invoice.getItems()){
            subtotal += item.getQuantity() * item.getUnitPrice();
        }

        double tax = subtotal * 0.18;

        invoice.setSubtotal(subtotal);
        invoice.setTax(tax);
        invoice.setTotal(subtotal + tax);

        return repository.save(invoice);
    }

    public List<Invoice> getAll()
    {
        return repository.findAll();
    }

    public Invoice getById(String id){
       return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid Not Found!"));
    }

    public byte[] generatePdf(String id){
        Invoice invoice = getById(id);

        return pdfGeneratorService.generate(invoice);
    }

    public void delete(String id){

        Invoice invoice = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("invoice not found"));

        repository.delete(invoice);
    }


    public Invoice update(String id, Invoice updatedInvoice)
    {
        Invoice existingInvoice;
        existingInvoice = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid Invoice Id!"));

        if(updatedInvoice.getCustomerName() != null){
            existingInvoice.setCustomerName(updatedInvoice.getCustomerName());
        }

        if(updatedInvoice.getInvoiceNumber() != null)
        {
            existingInvoice.setInvoiceNumber(updatedInvoice.getInvoiceNumber());
        }

        if(updatedInvoice.getInvoiceDate() != null)
        {
            existingInvoice.setInvoiceDate(updatedInvoice.getInvoiceDate());
        }

        if(updatedInvoice.getItems() != null)
        {
            existingInvoice.setItems(updatedInvoice.getItems());

            double subtotal = 0;

            for(invoiceItem item : updatedInvoice.getItems())
            {
                subtotal += item.getQuantity() * item.getUnitPrice();

            }

            double tax = subtotal * 0.18;

            existingInvoice.setSubtotal(subtotal);

            existingInvoice.setTax(tax);

            existingInvoice.setTotal(subtotal + tax);
        }

        return repository.save(existingInvoice);

    }
}
