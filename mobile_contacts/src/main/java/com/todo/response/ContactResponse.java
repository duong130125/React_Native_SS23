package com.todo.response;

import com.todo.model.ContactTag;

public class ContactResponse {

    private Long id;
    private String name;
    private String phone;
    private ContactTag tag;
    private Boolean isBlocked;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ContactTag getTag() {
        return tag;
    }

    public void setTag(ContactTag tag) {
        this.tag = tag;
    }

    public Boolean getIsBlocked() {
        return isBlocked;
    }

    public void setIsBlocked(Boolean blocked) {
        isBlocked = blocked;
    }
}
