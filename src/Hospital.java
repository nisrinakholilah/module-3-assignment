public class Hospital extends Building {
    int numberOfBeds;
    double monthlyRevenue;

    public Hospital(String hospitalName, String hospitalAddress, int hospitalFloors, int numberOfBeds, double revenue) {
        super(hospitalName, hospitalAddress, hospitalFloors);
        this.numberOfBeds = numberOfBeds;
        this.monthlyRevenue = revenue;
    }

    @Override
    public void showBuilding() {
        super.showBuilding();
        System.out.println("Number of Beds: " + numberOfBeds);
        System.out.println("Monthly Revenue: " + monthlyRevenue);
    }
}