package com.project.backend.entity;

import java.io.Serializable;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Table(name = "`user`")
@NoArgsConstructor
@AllArgsConstructor
public class User implements Serializable {
    private static final long serialVersionUID = 1l;

    private int userID;

    private String username;

    private String email;

    private String password;
}
