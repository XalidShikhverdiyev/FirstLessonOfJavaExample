import jdk.jshell.EvalException;

public class Department {
    private String departmetName;
    private int departmentId;
    private int countOFEmployee;
    private double balanceOfDepatrment;
    public double statisticsOfDepartment;
    public String masterOfDeparment;
    private CameraRoom cameraRoom;


    public Department(String departmetName , int departmentId , int countOFEmployee , double balanceOfDepatrment){
        this.departmetName = departmetName;
        this.departmentId = departmentId;
        this.countOFEmployee = countOFEmployee;
        this.balanceOfDepatrment = balanceOfDepatrment;
    }

    public Department(){

    }

    public CameraRoom getCameraRoom() {
        return cameraRoom;
    }

    public void setCameraRoom(CameraRoom cameraRoom) {
        this.cameraRoom = cameraRoom;
    }

    public String getDepartmetName() {
        return departmetName;
    }

    public void setDepartmetName(String departmetName) {
        this.departmetName = departmetName;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public int getCountOFEmployee() {
        return countOFEmployee;
    }

    public void setCountOFEmployee(int countOFEmployee) {
        this.countOFEmployee = countOFEmployee;
    }

    public double getBalanceOfDepatrment() {
        return balanceOfDepatrment;
    }

    public void setBalanceOfDepatrment(double balanceOfDepatrment) {
        this.balanceOfDepatrment = balanceOfDepatrment;
    }

    public double getStatisticsOfDepartment() {
        return statisticsOfDepartment;
    }

    public void setStatisticsOfDepartment(double statisticsOfDepartment) {
        this.statisticsOfDepartment = statisticsOfDepartment;
    }

    public String getMasterOfDeparment() {
        return masterOfDeparment;
    }

    public void setMasterOfDeparment(String masterOfDeparment) {
        this.masterOfDeparment = masterOfDeparment;
    }

    public void showStatistics(){
        System.out.println("Statistics is: ");
    }
    public void nameOfMaster(){
        System.out.println("Master ");
    }

    public static void countOfDepartments(){
        System.out.println("Two");
    }


}
