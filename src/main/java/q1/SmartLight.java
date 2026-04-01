package q1;





public class SmartLight implements Switchable {

    // TODO:
    // 1. Apply ISP:
    //    - This class should ONLY support turning on/off
    //    - It must NOT support music or temperature features
    //
    // 2. Apply LSP:
    //    - After refactoring, this class must NOT inherit behavior
    //      that it cannot support
    //


    @java.lang.Override
    public void turnOn() {
        System.out.println("Turning on...");
    }

    @java.lang.Override
    public void turnOff() {
        System.out.println("Turning off...");
    }
}