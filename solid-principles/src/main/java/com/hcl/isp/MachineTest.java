package com.hcl.isp;

public class MachineTest {

    public static void main(String[] args) {

        BasicPrinter printer = new BasicPrinter();
        printer.print();

        MultiFunctionMachine machine =
                new MultiFunctionMachine();

        machine.print();
        machine.scan();
        machine.fax();
    }
}