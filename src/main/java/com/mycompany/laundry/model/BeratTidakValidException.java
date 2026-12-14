package com.mycompany.laundry.model;

/** Exception khusus ketika berat cucian tidak memenuhi ketentuan. */
public class BeratTidakValidException extends Exception {
    public BeratTidakValidException(String pesan) {
        super(pesan);
    }
}
