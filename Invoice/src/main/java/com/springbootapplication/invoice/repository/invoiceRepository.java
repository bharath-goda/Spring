package com.springbootapplication.invoice.repository;

import com.springbootapplication.invoice.model.Invoice;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface invoiceRepository extends MongoRepository<Invoice, String> {


}
