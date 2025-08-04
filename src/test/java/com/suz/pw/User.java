package com.suz.pw;

import net.datafaker.Faker;

public record User(String first_name, String last_name, String street, String city, String state, String country,
                   String postal_code, String phone, String dob, String email, String password) {


    public static User randomUser(){
        Faker fake =new Faker();
        return new User(
                fake.name().firstName(),
                fake.name().lastName(),
                fake.address().streetAddress(),
                        fake.address().city(),
                        fake.address().state(),
                fake.address().country(),
                fake.address().postcode(),
            fake.phoneNumber().toString(),
            "25-08-1977",
            fake.internet().emailAddress(),
                "xyc334@kdkl"



        );
    }
}
