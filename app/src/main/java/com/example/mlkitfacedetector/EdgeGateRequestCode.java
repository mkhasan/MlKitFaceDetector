package com.example.mlkitfacedetector;

public enum EdgeGateRequestCode {
    REGISTER("register"),
    AUTHENTICATE("authenticate"),
    IDENTIFY("identify");

    private final String code;

    EdgeGateRequestCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}