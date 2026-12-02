package model;

import java.util.ArrayList;
import java.util.List;

public class OrderServiceImpl implements OrderService {
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Đơn hàng không được rỗng.");
        }
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
        }
        orders.add(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }

    @Override
    public Order findById(String id) {
        for (Order o : orders) {
            if (o.getId().equalsIgnoreCase(id)) {
                return o;
            }
        }
        throw new IllegalArgumentException("Không tìm thấy đơn hàng.");
    }

    @Override
    public void updateOrder(String id, int newQuantity) {
        Order order = findById(id);
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
        }
        order.setQuantity(newQuantity);
    }

    @Override
    public void deleteOrder(String id) {
        Order order = findById(id);
        orders.remove(order);
    }
}