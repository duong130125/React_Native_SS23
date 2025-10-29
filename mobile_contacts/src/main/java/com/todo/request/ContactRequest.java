package com.todo.request;

import com.todo.model.ContactTag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ContactRequest {

    @NotBlank(message = "name không được để trống")
    @Size(max = 255, message = "name tối đa 255 ký tự")
    private String name;

    @NotBlank(message = "phone là bắt buộc")
    @Pattern(regexp = "^[+]?([0-9]{1,3})?[- .]?([0-9]{2,4})[- .]?([0-9]{3,4})[- .]?([0-9]{3,4})$", message = "phone không đúng định dạng")
    @Size(max = 32, message = "phone tối đa 32 ký tự")
    private String phone;

    @NotNull(message = "tag là bắt buộc")
    private ContactTag tag;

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
}
