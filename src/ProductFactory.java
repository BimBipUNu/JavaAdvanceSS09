public class ProductFactory {
    public Product createProduct (String type){
        if (type.equals("1")){
            return new PhysicalProduct("PP" + PhysicalProduct.idCount, "PP" + PhysicalProduct.idCount, 5000);
        } else if (type.equals("2")) {
            return new DigitalProduct("PP" + DigitalProduct.idCount, "PP" + DigitalProduct.idCount, 10000);
        }else {
            System.out.println("Loai sp khong hop le");
            return null;
        }
    }
}
