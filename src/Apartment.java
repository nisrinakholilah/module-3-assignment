public class Apartment extends Building {
    double monthlyRevenue;

    public Apartment(String name, String address, int floors, double revenue) {
        super(name, address, floors);
        this.monthlyRevenue = revenue;
    }

    @Override
    public void showBuilding() {
        super.showBuilding();
        System.out.println("Monthly Revenue: " + monthlyRevenue);
    }
}