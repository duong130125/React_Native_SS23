package com.todo.controller;

import com.todo.model.Contact;
import com.todo.request.ContactRequest;
import com.todo.response.ContactResponse;
import com.todo.service.Interface.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    private ContactResponse toResponse(Contact contact) {
        ContactResponse res = new ContactResponse();
        res.setId(contact.getId());
        res.setName(contact.getName());
        res.setPhone(contact.getPhone());
        res.setTag(contact.getTag());
        res.setIsBlocked(contact.getIsBlocked());
        return res;
    }

    @PostMapping
    public ResponseEntity<ContactResponse> create(@Valid @RequestBody ContactRequest request) {
        Contact created = contactService.create(request);
        ContactResponse body = toResponse(created);
        return ResponseEntity.created(URI.create("/api/v1/contacts/" + created.getId())).body(body);
    }

    @GetMapping
    public ResponseEntity<List<ContactResponse>> findAll() {
        List<ContactResponse> body = contactService.findAll().stream().map(this::toResponse).toList();
        return ResponseEntity.ok(body);
    }

    @GetMapping("/blocked")
    public ResponseEntity<List<ContactResponse>> findBlocked() {
        List<ContactResponse> body = contactService.findBlocked().stream().map(this::toResponse).toList();
        return ResponseEntity.ok(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactResponse> findById(@PathVariable Long id) {
        Contact contact = contactService.findById(id);
        return ResponseEntity.ok(toResponse(contact));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactResponse> update(@PathVariable Long id, @Valid @RequestBody ContactRequest request) {
        Contact updated = contactService.update(id, request);
        return ResponseEntity.ok(toResponse(updated));
    }

    @PatchMapping("/{id}/toggle-block")
    public ResponseEntity<ContactResponse> toggleBlock(@PathVariable Long id) {
        Contact updated = contactService.toggleBlock(id);
        return ResponseEntity.ok(toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
