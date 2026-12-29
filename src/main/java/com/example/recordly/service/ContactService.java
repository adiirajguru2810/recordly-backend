
package com.example.recordly.service;

import com.example.recordly.model.Contact;
import com.example.recordly.repository.ContactRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    // INSERT CONTACT
    public Contact addContact(Contact contact) {
        contact.setId(null);
        return contactRepository.save(contact);
    }

    // GET ALL CONTACTS
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    // GET CONTACT BY ID
    public Optional<Contact> getContactById(int id) {
        return contactRepository.findById(id);
    }

    // UPDATE CONTACT
    public Optional<Contact> updateContact(
            int id, Contact updatedContact) {

        return contactRepository.findById(id)
                .map(existingContact -> {
                    existingContact.setName(updatedContact.getName());
                    existingContact.setEmail(updatedContact.getEmail());

                    return contactRepository.save(existingContact);
                });
    }

    // DELETE CONTACT
    public boolean deleteContact(int id) {

        if (!contactRepository.existsById(id)) {
            return false;
        }

        contactRepository.deleteById(id);
        return true;
    }
}
