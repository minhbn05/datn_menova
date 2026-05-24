package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_wardrobes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserWardrobe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    @Column(name = "so_lan_su_dung")
    private Integer soLanSuDung;

    @Column(name = "ngay_su_dung_gan_nhat")
    private LocalDate ngaySuDungGanNhat;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
