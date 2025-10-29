package com.todo.service.Interface;

import com.todo.model.Contact;
import com.todo.request.ContactRequest;

import java.util.List;

public interface ContactService {
    Contact create(ContactRequest request);

    List<Contact> findAll();

    List<Contact> findBlocked();

    Contact findById(Long id);

    Contact update(Long id, ContactRequest request);

    Contact toggleBlock(Long id);

    void delete(Long id);
}
