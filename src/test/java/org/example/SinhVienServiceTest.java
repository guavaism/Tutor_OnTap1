package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService service;
    @BeforeEach
    void setService() {
        service = new SinhVienService();
        service.themSinhVien(new SinhVien("SV01", "Nguyen Thi Hoa", 18, 7.2f, 1, "CNTT"));
    }
    // tuong duong
    @Test
    public void HL_suaSV_tuongDuong() {
        SinhVien svMoi = new SinhVien("SV01", "Nguyen Thi Hoa", 18, 7.2f, 1, "CNTT");
    }
    // Bien diem HL: 0, 1, 9, 10
    @Test
    public void HL_bien0(){
        SinhVien svMoi = new SinhVien("SV01", "Nguyen Thi Hoa", 18, 0, 1, "CNTT");
    }
    @Test
    public void HL_bien1(){
        SinhVien svMoi = new SinhVien("SV01", "Nguyen Thi Hoa", 18, 1, 1, "CNTT");
    }
    @Test
    public void HL_bien9(){
        SinhVien svMoi = new SinhVien("SV01", "Nguyen Thi Hoa", 18, 9, 1, "CNTT");
    }
    @Test
    public void HL_bien10(){
        SinhVien svMoi = new SinhVien("SV01", "Nguyen Thi Hoa", 18, 10, 1, "CNTT");
    }
    // validate cac truong ko dc de trong
    @Test
    public void KHL_maTrong(){
        SinhVien svMoi = new SinhVien("", "Nguyen Thi Hoa", 18, 10, 1, "CNTT");
    }
    @Test
    public void KHL_tenTrong(){
        SinhVien svMoi = new SinhVien("SV01", "", 18, 10, 1, "CNTT");
    }
    @Test
    public void KHL_chuyenNganhTrong(){
        SinhVien svMoi = new SinhVien("SV01", "Nguyen Thi Hoa", 18, 10, 1, "");
    }
}