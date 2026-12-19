package shop;

import io.cucumber.java.ParameterType;

public class ParameterTypes {
    @ParameterType("\\$?\\d+(?:\\.\\d{1,2})?")
    public Double money(String value) {
        return Double.parseDouble(value.replace("$", ""));
    }

    @ParameterType("[A-Za-z0-9]+")
    public String promoCode(String code) {
        return code.trim();
    }
}