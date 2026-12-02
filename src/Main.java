public class Main {

    public static void main(String[] args) {

        // HAS-A Relationship
        CameraRoom cameraRoom = new CameraRoom(101, "HD Camera");

        // IS-A Relationship
        ITDepartment it = new ITDepartment(
                "IT Department",
                1,
                20,
                50000,
                95.5
        );

        BusinessDepartment business = new BusinessDepartment(
                "Business Department",
                2,
                15,
                30000,
                88.5
        );

        // HAS-A əlaqəsini qururuq
        it.setCameraRoom(cameraRoom);

        // IT Department
        System.out.println("===== IT DEPARTMENT =====");

        it.showDepartmentInfo();
        it.showStatistics();
        it.timeToStart();

        // HAS-A
        it.showRoomInfo();

        // Business Department
        System.out.println("\n===== BUSINESS DEPARTMENT =====");

        business.showDepartmentInfo();
        business.showStatistics();
        business.timeToStart();

        // Static Method
        System.out.println("\n===== STATIC METHOD =====");

        Department.countOfDepartments();

        // IS-A
        System.out.println("\n===== POLYMORPHISM =====");

        Department dep = new ITDepartment(
                "IT",
                3,
                10,
                20000,
                99.5
        );

        dep.showStatistics();
    }
}
