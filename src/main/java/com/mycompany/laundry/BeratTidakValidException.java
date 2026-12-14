package com.mycompany.laundry;

/** Exception khusus ketika berat cucian tidak memenuhi ketentuan. */
public class BeratTidakValidException extends Exception {
    public BeratTidakValidException(String pesan) {
        super(pesan);
    }
}
