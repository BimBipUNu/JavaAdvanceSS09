import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductFactory factory = new ProductFactory();
        ProductDatabase database = new ProductDatabase();

        int choice = 0;
        do {
            System.out.println("1. Thêm mới sản phẩm \n" +
                    "2. Xem danh sách sản phẩm\n" +
                    "3. Cập nhật thông tin sản phẩm \n" +
                    "4. Xoá sản phẩm \n" +
                    "5. Thoát ");
            System.out.println("Nhap lua chon");

            boolean flag = false;
            while (!flag){
                try{
                    choice = Integer.parseInt(sc.nextLine());
                    flag = true;
                }catch (NumberFormatException e){
                    System.out.println("Vui long nhap lai Lua chon la so!!!");
                }
            }

            switch (choice){
                case 1:
                    System.out.println("Nhap loai san pham muon tu dong tao (1 | 2)");
                    String type = sc.nextLine();
                    Product newProduct = factory.createProduct(type);
                    if (newProduct != null){
                        database.addProduct(newProduct);
                    }
                    break;
                case 2:
                    database.displayList();
                    break;
                case 3:
                    database.displayList();
                    System.out.println("Nhap ID SP muon chinh sua");
                    String id = sc.nextLine();
                    if (!database.checkIdExist(id)){
                        System.out.println("Nhap ten sp");
                        String newName = sc.nextLine();
                        System.out.println("Nhap gia");
                        double newPrice = Double.parseDouble(sc.nextLine());

                        database.update(new PhysicalProduct(id,newName,newPrice));
                    }
                    break;
                case 4:
                    System.out.println("Nhap id muon xoa");
                    String deleteId = sc.nextLine();
                    database.delete(deleteId);
                    break;
                case 5:
                    System.out.println("Thoat");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        }while (choice != 5);
    }
}