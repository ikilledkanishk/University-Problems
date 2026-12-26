/* Problem Statement:

A smart home system contains devices that can perform multiple 
independent functions.
A Camera can:
Capture images
Record video
A WiFiEnabled device can:
Connect to Wi-Fi
Disconnect from Wi-Fi
A SmartCamera should have both capabilities.
Since Java does not support multiple inheritance through classes, 
implement the solution using interfaces.
The program should demonstrate that SmartCamera can implement 
methods from both interfaces.
Test Case:
----- Camera Functions -----
SmartCamera is capturing an image.
SmartCamera is recording video.
----- Wi-Fi Functions -----
SmartCamera is connected to Wi-Fi.
SmartCamera is disconnected from Wi-Fi.*/

//Source Code:

interface Camera {
    void captureImage();
    void recordVideo();
}

interface WiFiEnabled {
    void connectWiFi();
    void disconnectWiFi();
}

class SmartCamera implements Camera, WiFiEnabled {
    public void captureImage() {
        System.out.println("SmartCamera is capturing an image.");
    }

    public void recordVideo() {
        System.out.println("SmartCamera is recording video.");
    }

    public void connectWiFi() {
        System.out.println("SmartCamera is connected to Wi-Fi.");
    }

    public void disconnectWiFi() {
        System.out.println("SmartCamera is disconnected from Wi-Fi.");
    }
}

public class Main {
    public static void main(String[] args) {
        SmartCamera sc = new SmartCamera();

        System.out.println("Camera Functions");
        sc.captureImage();
        sc.recordVideo();

        System.out.println("Wi-Fi Functions");
        sc.connectWiFi();
        sc.disconnectWiFi();
    }
}
