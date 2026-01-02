package org.backend.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.SpringBootConfiguration;
import org.backend.enums.Status;
import org.backend.exceptions.DomainException;

import java.sql.Timestamp;

@MappedSuperclass
public class Person {
    public enum Role { CLIENT, EMPLOYEE, CLIENT_EMPLOYEE }

    @Id
    private Long pesel;

    @NotNull
    private String name;

    @NotNull
    private String surname;

    private String clientNumber;

    private String employeeNumber;

    @NotNull
    private String phone;

    @NotNull
    private String email;

    @NotNull
    private String address;

    @NotNull
    private Timestamp registered;

    @NotNull
    @Enumerated(value = EnumType.STRING)
    private Role role;

    public Person() {}
    public Person(String name, String surname, String clientNumber, String employeeNumber, String phone, String email, String address,  Timestamp registered, Role role) {
        this.name = name;
        this.surname = surname;
        this.clientNumber = clientNumber;
        this.employeeNumber = employeeNumber;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.registered = registered;
        this.role = role;
    }

    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setClientNumber(String clientNumber) { this.clientNumber = clientNumber; }
    public void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setRegistered(Timestamp registered) { this.registered = registered; }
    public void setRole(Role role) { this.role = role; }

    public Long getPesel() { return pesel; }
    public String getName() { return name; }
    public String getSurname() { return surname; }

    private void setUpRole() {
        boolean hasClientNumber = clientNumber != null;
        boolean hasEmployeeNumber = employeeNumber != null;

        if (hasClientNumber && hasEmployeeNumber) role = Role.CLIENT_EMPLOYEE;
        else if (hasClientNumber) role = Role.CLIENT;
        else if (hasEmployeeNumber) role = Role.EMPLOYEE;
        else throw new DomainException("error.invalid.user.arguments");
    }
}
