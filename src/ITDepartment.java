public class ITDepartment extends Department{
    private double itStatistics;

    public ITDepartment(String departmetName , int departmentId , int countOFEmployee , double balanceOfDepatrment , double itStatistics){
        super(departmetName , departmentId , countOFEmployee , balanceOfDepatrment);
        this.itStatistics = itStatistics;
    }

    public double getItStatistics() {
        return itStatistics;
    }

    public void setItStatistics(double itStatistics) {
        this.itStatistics = itStatistics;
    }

    public void timeToStart(){
        System.out.println("9-pm");
    }

    @Override
    public void showStatistics(){
        System.out.println("Statistics is: " + getItStatistics());
    }


    public void showDepartmentInfo() {
    }


    public void showRoomInfo() {
        System.out.println("First room");
    }
}
