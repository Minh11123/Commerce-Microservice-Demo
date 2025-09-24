package com.example.aggregatorservice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Optional;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerEnvelope {
    private Boolean present;
    private Boolean empty;
    private CustomerDto value;
    private Long id;
    private String email;
    private String fullName;
    private String phoneNumber;
    private String extraInfo;

    public Boolean getPresent() {
        return present;
    }

    public void setPresent(Boolean present) {
        this.present = present;
    }

    public Boolean getEmpty() {
        return empty;
    }

    public void setEmpty(Boolean empty) {
        this.empty = empty;
    }

    public CustomerDto getValue() {
        return value;
    }

    public void setValue(CustomerDto value) {
        this.value = value;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getExtraInfo() {
        return extraInfo;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public Optional<CustomerDto> unwrap() {
        if (value != null) {
            return Optional.of(value);
        }
        if (id != null || email != null || fullName != null || phoneNumber != null || extraInfo != null) {
            CustomerDto dto = new CustomerDto();
            dto.setId(id);
            dto.setEmail(email);
            dto.setFullName(fullName);
            dto.setPhoneNumber(phoneNumber);
            dto.setExtraInfo(extraInfo);
            return Optional.of(dto);
        }
        return Optional.empty();
    }
}
