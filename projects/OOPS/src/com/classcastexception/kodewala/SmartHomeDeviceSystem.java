/*🚀 Practice Question: Smart Home Device System
💡 Use Case

A smart home app controls different devices.

class Device {}

class SmartLight extends Device {
    void turnOnLight() {
        System.out.println("Light turned ON");
    }
}

class SmartFan extends Device {
    void startFan() {
        System.out.println("Fan started");
    }
}

class SmartTV extends Device {
    void playChannel() {
        System.out.println("TV is playing channel");
    }
}
🎯 Problem Statement

You are given:

Device device = getDevice(); // runtime decides type

👉 Requirement:

Call the correct method:
turnOnLight()
startFan()
playChannel()
❌ Do NOT use instanceof
❌ Avoid ClassCastException
⚠️ Trap (Important)

You might try this:

SmartLight light = (SmartLight) device;
light.turnOnLight(); // 💥 crash if device is SmartFan or SmartTV
💡 Hint (Without instanceof)

Since you don’t know the type, you must design your code so casting is not needed.

👉 Modify base class:

class Device {
    void operate() {
        System.out.println("Operating device...");
    }
}

Override in child classes:

class SmartLight extends Device {
    @Override
    void operate() {
        turnOnLight();
    }
}

class SmartFan extends Device {
    @Override
    void operate() {
        startFan();
    }
}

class SmartTV extends Device {
    @Override
    void operate() {
        playChannel();
    }
}
✅ Your Task

Write:

public static void controlDevice(Device device) {
    // your logic
}

✔ Expected approach:

device.operate();
🔥 Bonus Challenge (Real Interview Twist)

Add this:

class UnknownDevice extends Device {}

👉 Expected behavior:

Should NOT crash
Should print default message from base class*/
package com.classcastexception.kodewala;

class Device {
    void operate() {
        System.out.println("Operating unknown device...");
    }
}

class SmartLight extends Device {
    void turnOnLight() {
        System.out.println("Light turned ON");
    }

    @Override
    void operate() {
        turnOnLight();
    }
}

class SmartFan extends Device {
    void startFan() {
        System.out.println("Fan started");
    }

    @Override
    void operate() {
        startFan();
    }
}

class SmartTV extends Device {
    void playChannel() {
        System.out.println("TV is playing channel");
    }

    @Override
    void operate() {
        playChannel();
    }
}

// Bonus class
class UnknownDevice extends Device {
    // No override → will use parent method
}

public class SmartHomeDeviceSystem {

    public static void controlDevice(Device device) {
        // No casting, no instanceof
        device.operate();
    }

    public static void main(String[] args) {

        Device d1 = new SmartLight();
        Device d2 = new SmartFan();
        Device d3 = new SmartTV();
        Device d4 = new UnknownDevice();
        Device d5 = new Device(); // edge case

        controlDevice(d1);
        controlDevice(d2);
        controlDevice(d3);
        controlDevice(d4);
        controlDevice(d5);
    }
}