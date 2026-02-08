package com.iAcademy.Document;

import ch.qos.logback.core.status.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.management.relation.Role;
import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "users")
public class User {
    private String id;
    private String name;
    private String email;
    private Role role;
    private Date dob;
    private String phone;
    private String address;
    private Status status;
    private String parentId;
    private String password;



}
