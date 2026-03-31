import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    private static ProductDatabase instance;

    List<Product> products;

    public ProductDatabase() {
        products = new ArrayList<>();
    }

    public boolean checkIdExist (String id) {
        for(Product p: products){
            if (p.getId().equals(id)){
                return true;
            }
        }
        return false;
    }

    public void addProduct (Product newProduct) {
        products.add(newProduct);
    }

    public void update (Product product) {
        boolean flag = false;
        for(int i = 0; i< products.size(); i++){
            if (products.get(i).getId().equals(product.getId())){
                flag = true;
                products.set(i,product);
            }
        }
        if (!flag) {
            System.out.println("Khong tim thay sp de sua");
        }else {
            System.out.println("Da sua thanh cong");
        }
    }

    public void delete (String id) {
        boolean flag = false;
        for(int i = 0; i< products.size(); i++){
            if (products.get(i).getId().equals(id)){
                flag = true;
                products.remove(i);
                i--;
            }
        }
        if (!flag) {
            System.out.println("Khong tim thay sp de xoa");
        }else {
            System.out.println("Da xoa thanh cong");
        }
    }

    public void displayList () {
        for(Product p : products){
            p.displayInfo();
        }
    }
}
