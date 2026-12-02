package org.example;

public class KiemTraDoTuoi {
    public boolean kiemTraTuoi(int tuoi) {
        if (tuoi < 18 || tuoi > 60) {
            throw new IllegalArgumentException("Do tuoi phai nam trong khoang 18 den 60");
        }
        return true;
    }
}
