package model;

import java.util.List;

public interface OrderService {
    void addOrder(Order order);
    List<Order> getAllOrders();
    Order findById(String id);
    void updateOrder(String id, int newQuantity);
    void deleteOrder(String id);
}