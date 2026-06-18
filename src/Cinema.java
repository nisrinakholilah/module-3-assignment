public class Cinema extends Building {
    double monthlyRevenue;

    public Cinema(String name, String address, int floors, double revenue) {
        super(name, address, floors);
        this.monthlyRevenue = revenue;
    }

    @Override
    public void showBuilding() {
        super.showBuilding();
        System.out.println("Monthly Revenue: " + monthlyRevenue);
    }
}