package weeklyassignment;
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

interface SmartFeatures {
    void connectToWifi();
}

class SmartPhone implements Camera, MusicPlayer, SmartFeatures {
    @Override
    public void takePhoto() {
        System.out.println("Photo captured successfully");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music...");
    }
    @Override
    public void connectToWifi() {
        System.out.println("Connected to WiFi");
    }
}


public class SmartDeviceDemo {
	public static void main(String[] args) {
		SmartPhone phone = new SmartPhone();
        phone.takePhoto();
        phone.playMusic();
        phone.connectToWifi();
    }
}
