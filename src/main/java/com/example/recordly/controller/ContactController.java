package com.example.recordly.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import com.example.recordly.model.Contact;
import com.example.recordly.service.ContactService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = {
        "https://crud-livid-seven.vercel.app",
        "http://localhost:5173"
})
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    // INSERT CONTACT
    @PostMapping
    public Contact addContact(@RequestBody Contact contact) {
        return contactService.addContact(contact);
    }

    // GET ALL CONTACTS
    @GetMapping
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }

    // GET CONTACT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Contact> getContactById(
            @PathVariable int id) {

        return contactService.getContactById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE CONTACT
    @PutMapping("/{id}")
    public ResponseEntity<Contact> updateContact(
            @PathVariable int id,
            @RequestBody Contact contact) {

        return contactService.updateContact(id, contact)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE CONTACT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(
            @PathVariable int id) {

        if (contactService.deleteContact(id)) {
            return ResponseEntity.ok("Contact deleted successfully");
        }

        return ResponseEntity.notFound().build();
    }
}
