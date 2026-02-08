package com.iAcademy.dtos;

import ch.qos.logback.core.status.Status;
import com.iAcademy.Document.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.management.relation.Role;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
@NotBlank
    private String id;
    @NotNull
    private String name;
    @Email
    @NotBlank
    private String email;
    @NotNull
    private Role role;
    @NotNull
    private Date dob;
    private String phone;
    private String address;
    private Status status;
    @NotBlank
    private String parentId;

    public UserDto(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.dob = user.getDob();
        this.phone = user.getPhone();
        this.address = user.getAddress();
        this.status = user.getStatus();
        this.parentId = user.getParentId();
    }
}






