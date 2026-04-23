package com.example.it210session13b2.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "medicines") // fix tên bảng theo yêu cầu (không dùng mặc định Medicine)
public class Medicine {

    // BẮT BUỘC: Hibernate cần @Id để xác định khóa chính
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicine_id")
    private Long id;

    @Column(name = "medicine_code", nullable = false, unique = true)
    private String code;

    @Column(name = "medicine_name", nullable = false)
    private String name;

    @Column(name = "unit", nullable = false)
    private String unit;

    // Constructor rỗng (bắt buộc cho Hibernate)
    public Medicine() {
    }

    // Constructor đầy đủ
    public Medicine(String code, String name, String unit) {
        this.code = code;
        this.name = name;
        this.unit = unit;
    }

    // Getter - Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}