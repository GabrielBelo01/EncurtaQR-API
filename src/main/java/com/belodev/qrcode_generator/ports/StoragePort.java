package com.belodev.qrcode_generator.ports;

public interface StoragePort {

    String uploadFile(byte[] filedate, String fileName, String contentType);
}
