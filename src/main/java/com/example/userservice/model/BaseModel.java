package com.example.userservice.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
public class BaseModel {
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;
    private Date createdAt;
    private Date updatedAt;
    private Boolean deleted;
}


// 4 ways of representing inheritance in databases
// 1. MappedSuperClass
// 2. Joined Table - most common - table for parent, table for child - and then foreign key
// 3. Table per class
//4. Single table
