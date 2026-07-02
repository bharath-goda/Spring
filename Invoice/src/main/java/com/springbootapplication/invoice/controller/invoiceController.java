package com.springbootapplication.invoice.controller;

import com.springbootapplication.invoice.model.Invoice;
import com.springbootapplication.invoice.service.invoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoice")
public class invoiceController {

    @Autowired
    private invoiceService service;

    @PostMapping
    public ResponseEntity<Invoice> create(@RequestBody Invoice invoice)
    {
        return new ResponseEntity<>(service.createInvoice(invoice), HttpStatus.ACCEPTED);
    }

    @GetMapping
    public ResponseEntity<List<Invoice>> getAll()
    {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invoice> get(@PathVariable String id)
    {
        return new ResponseEntity<>(service.getById(id), HttpStatus.FOUND);
    }

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable String id)
    {

        byte[] pdf =
                service.generatePdf(id);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=invoice.pdf"
                )
                .contentType(
                        MediaType.APPLICATION_PDF
                )
                .body(pdf);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable String id)
    {
        service.delete(id);
        return ResponseEntity.ok("Invoice deleted successfully");
    }

    @PatchMapping("/patch/{id}")
    public ResponseEntity<Invoice> update(@PathVariable String id, @RequestBody Invoice updatedInvoice){

        Invoice invoice = service.update(id, updatedInvoice);

        return new ResponseEntity<>(invoice, HttpStatus.OK);
    }
}
