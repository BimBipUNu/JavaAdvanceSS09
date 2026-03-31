public class PhysicalProduct extends Product{
    static int idCount = 0;
    public PhysicalProduct(String id, String name, double price) {
        super(id, name, price);
        idCount++;
    }

    public void displayInfo(){
        System.out.println(
                "id: " + getId() + "'/" + "Name: " + getName() + "'/" + "Price: " +getPrice()
        );
    }
}
