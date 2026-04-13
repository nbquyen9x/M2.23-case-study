import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private static CustomerService instance;
    private List<Customer> ds;

    private CustomerService() {
        ds = new ArrayList<>();
    }

    public static CustomerService getInstance() {
        if (instance == null) {
            instance = new CustomerService();
        }
        return instance;
    }

    public void add(Customer c) {
        ds.add(c);
    }

    public void showAll() {
        if (ds.size() == 0) {
            System.out.println("Trong tron!");
        }
        for (Customer c : ds) {
            System.out.println(c);
        }
    }

    public void delete(int id) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getId() == id) {
                ds.remove(i);
                System.out.println("Xoa ok!");
                return;
            }
        }
        System.out.println("Khong tim thay!");
    }
}