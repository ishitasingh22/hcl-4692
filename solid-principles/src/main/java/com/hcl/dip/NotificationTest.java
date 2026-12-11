package com.hcl.dip;

public class NotificationTest {

    public static void main(String[] args) {

        FakeNotifier fake = new FakeNotifier();

        NotificationService service =
                new NotificationService(fake);

        service.notifyUser("User registered successfully");

        if (fake.message.equals("User registered successfully")) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }
    }
}