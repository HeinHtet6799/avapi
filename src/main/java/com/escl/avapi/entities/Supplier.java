package com.escl.avapi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "supplier")
public class Supplier extends AbstractEntity {

    private String name;
    private String address;
    private String tel;
    private String email;
    private String updateUser;

}
