package com.example.datn_menova_project.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_san_pham", unique = true, length = 100)
    private String maSanPham;

    @Column(name = "ten_san_pham", length = 255)
    private String tenSanPham;

    @Column(name = "mo_ta", columnDefinition = "NVARCHAR(MAX)")
    private String moTa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_id")
    private ShirtForm form;

    @Column(name = "chat_lieu", length = 255)
    private String chatLieu;

    @Column(name = "kieu_co_ao", length = 100)
    private String kieuCoAo;

    @Column(name = "kieu_tay_ao", length = 100)
    private String kieuTayAo;

    @Column(name = "muc_do_form", length = 50)
    private String mucDoForm;

    @Column(precision = 18, scale = 2)
    private BigDecimal gia;

    @Column(name = "gia_khuyen_mai", precision = 18, scale = 2)
    private BigDecimal giaKhuyenMai;

    @Column(name = "so_luong_ton")
    private Integer soLuongTon;

    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;

    @Column(name = "trang_thai", length = 30)
    private String trangThai;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
