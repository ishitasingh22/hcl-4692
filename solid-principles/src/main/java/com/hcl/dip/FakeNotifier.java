package com.hcl.dip;

public class FakeNotifier implements Notifier {

    public String message;

    public void send(String message) {
        this.message = message;
    }
}