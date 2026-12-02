public class BusinessDepartment extends Department{
    private double busiessStatistics;

    public BusinessDepartment(String departmetName , int departmentId , int countOFEmployee , double balanceOfDepatrment , double busiessStatistic){
        super(departmetName , departmentId , countOFEmployee , balanceOfDepatrment);
        this.busiessStatistics = busiessStatistics;
    }
    public void timeToStart(){
        System.out.println("8-am");
    }

    public double getBusiessStatistics() {
        return busiessStatistics;
    }

    public void setBusiessStatistics(double busiessStatistics) {
        this.busiessStatistics = busiessStatistics;
    }

    @Override
    public void showStatistics(){
        System.out.println("Statistics is: " + getBusiessStatistics());
    }

    public void showDepartmentInfo() {
    }
}
