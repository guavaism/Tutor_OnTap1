package org.example;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> dsSinhVien = new ArrayList<>();

    // them
    public void themSinhVien(SinhVien sv) {
        dsSinhVien.add(sv);
    }
    // sua
    public void suaSinhVien(SinhVien svMoi) {
        if (svMoi == null) {
            throw new IllegalArgumentException("Doi tuong sinh vien khond dc de trong");
        }
        if (svMoi.getMa() == null || svMoi.getMa().trim().isEmpty() ||
                svMoi.getTen() == null || svMoi.getTen().trim().isEmpty() ||
                svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong k duoc de trong");
        }

        //validate diem: 0 den 10
        if (svMoi.getDiemTB() < 0 || svMoi.getDiemTB() > 10) {
            throw new IllegalArgumentException("Diem phai nam trong khoang tu 0 den 10");
        }
        for (SinhVien sv : dsSinhVien) {
            if (sv.getMa().equals(svMoi.getMa())) {
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTB(svMoi.getDiemTB());
                sv.setHocKy(svMoi.getHocKy());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
            }
        }
    }
}
