package com.example.param;

public class user {
    private static String name;
    private static String email;
    private static String phone;
    private static String vechile;
    private  static Boolean parked;
    private  static  String booking;
    private static  String amount;
    private static String parkingrate;
    public static Boolean vTypel;  //vechile type
    public static String getAmount() {
        return amount;
    }

    public static void setAmount(String amount) {
        user.amount = amount;
    }

    public static Boolean getParked() {
        return parked;
    }

    public static void setParked(Boolean parked) {
        user.parked = parked;
    }

    public static String getName() {
        return name;
    }

    public static String getEmail() {
        return email;
    }

    public static void setEmail(String email) {
        user.email = email;
    }

    public static void setName(String name) {
        user.name = name;
    }

    public static String getVechile() {
        return vechile;
    }

    public static void setVechile(String vechile) {
        user.vechile = vechile;
    }

    public static String getPhone() {
        return phone;
    }

    public static void setPhone(String phone) {
        user.phone = phone;
    }

    public static String getParkingrate() {
        return parkingrate;
    }

    public static void setParkingrate(String parkingrate) {
        user.parkingrate = parkingrate;
    }

    public static String getBooking() {
        return booking;
    }

    public static void setBooking(String booking) {
        user.booking = booking;
    }
}
