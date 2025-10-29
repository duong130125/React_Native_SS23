package com.todo.service.Impl;

import com.todo.model.Contact;
import com.todo.repository.ContactRepository;
import com.todo.request.ContactRequest;
import com.todo.service.Interface.ContactService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public Contact create(ContactRequest request) {
        if (contactRepository.existsByPhone(request.getPhone())) {
            throw new IllegalArgumentException("Số điện thoại đã tồn tại");
        }
        Contact contact = new Contact();
        contact.setName(request.getName());
        contact.setPhone(request.getPhone());
        contact.setTag(request.getTag());
        contact.setIsBlocked(false);
        return contactRepository.save(contact);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contact> findBlocked() {
        return contactRepository.findByIsBlockedTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Contact findById(Long id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact không tồn tại với id=" + id));
    }

    @Override
    public Contact update(Long id, ContactRequest request) {
        Contact contact = findById(id);
        if (contactRepository.existsByPhoneAndIdNot(request.getPhone(), id)) {
            throw new IllegalArgumentException("Số điện thoại đã tồn tại");
        }
        contact.setName(request.getName());
        contact.setPhone(request.getPhone());
        contact.setTag(request.getTag());
        return contactRepository.save(contact);
    }

    @Override
    public Contact toggleBlock(Long id) {
        Contact contact = findById(id);
        contact.setIsBlocked(!Boolean.TRUE.equals(contact.getIsBlocked()));
        return contactRepository.save(contact);
    }

    @Override
    public void delete(Long id) {
        Contact contact = findById(id);
        contactRepository.delete(contact);
    }
}
