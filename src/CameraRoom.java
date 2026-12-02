public class CameraRoom {

    private int roomNumber;
    private String cameraType;

    public CameraRoom() {

    }

    public CameraRoom(int roomNumber, String cameraType) {
        this.roomNumber = roomNumber;
        this.cameraType = cameraType;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCameraType() {
        return cameraType;
    }

    public void setCameraType(String cameraType) {
        this.cameraType = cameraType;
    }

    public void showCameraRoom() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Camera Type: " + cameraType);
    }
}