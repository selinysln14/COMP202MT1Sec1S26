package q1;



public class SmartHomeController{

   // public void runDevice(SmartDevice device) {
     //   device.turnOn();
        //device.playMusic();

    //}

    public void playMusic(SmartSpeaker speaker){
        speaker.playMusic();
    }
    public void setTempature(SmartDevice device){
        device.setTemperature(12);
    }

    public void turnOn(SmartLight light){
        light.turnOn();
    }

    public void turnOff(SmartLight light){
        light.turnOff();
    }

    // TODO:
    // 1. Apply ISP:
    //    - This controller should NOT depend on a fat interface
    //
    // 2. Refactor:
    //    - Create separate methods such as:
    //         playMusic(...)
    //         setTemperature(...)
    //    - Each method should depend ONLY on the required interface
    //
    // 3. Expected:
    //    - No method forces unsupported operations
    //    - Use proper abstractions (interfaces)
}
