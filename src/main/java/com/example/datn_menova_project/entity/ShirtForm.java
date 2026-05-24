package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "shirt_forms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShirtForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_form", length = 100)
    private String tenForm;

    @Column(name = "mo_ta", length = 255)
    private String moTa;
}
