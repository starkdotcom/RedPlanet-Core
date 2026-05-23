package com.air.orderservice.service;

import com.air.orderservice.entity.OrderResponseVO;
import com.air.orderservice.entity.Orders;
import com.air.orderservice.exception.OrderCreationException;
import com.air.orderservice.exception.OrderNotFoundException;
import com.air.orderservice.repository.OrderRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class OrdersService {
    @Autowired
    private OrderRepository orderRepository;

    OrderResponseVO orderResponseVO;

    public Orders getOrderOfId(String orderId) {
        Optional<Orders> optionalOrder=orderRepository.findById(orderId);
        if (optionalOrder.isPresent()) {
            return optionalOrder.get();
        } else {
            throw new OrderNotFoundException("Order of id: "+orderId+" not found");
        }
    }

    public List<Orders> getAllOrders() {
        try {
            return orderRepository.findAll();
        } catch (Exception e) {
            throw new OrderNotFoundException(e.getMessage()+" NO orders record in db");
        }
    }

    public OrderResponseVO genOrder(@Valid Orders newOrder){
        try {
            Orders placedOrder=orderRepository.save(newOrder);
            if(placedOrder.getOrderId()!=null){
                orderResponseVO=OrderResponseVO
                        .builder()
                        .message("Order placed successfully.")
                        .timeStamp(placedOrder.getTimeStamp())
                        .order(placedOrder)
                        .build();
            }else{
                orderResponseVO = OrderResponseVO
                        .builder()
                        .message("Something broken while placing the order")
                        .timeStamp(System.currentTimeMillis())
                        .order(placedOrder)
                        .build();
            }
            return orderResponseVO;
        }catch (Exception e){
            throw new OrderCreationException("Failed to create order due to a database processing error.");
        }
    }



    public OrderResponseVO updateOrder(String orderId, @Valid Orders order) {
        try{
            Optional<Orders> optionalOrder=orderRepository.findById(orderId);
            if(optionalOrder.isPresent()){
                Orders existingOrder=optionalOrder.get();
                existingOrder.setItems (order.getItems());
                Orders updatedOrder=orderRepository.save(existingOrder);
                orderResponseVO=OrderResponseVO.builder()
                        .message("Order of id: "+orderId+" is updated successfully.")
                        .timeStamp(updatedOrder.getTimeStamp())
                        .order(updatedOrder)
                        .build();
                return orderResponseVO;
            }else{
                throw new OrderNotFoundException("Order of id: "+orderId+" not found.");
            }
        } catch (Exception e) {
            throw new OrderCreationException("Failed to update order due to a database processing error.");
        }
    }

    public OrderResponseVO deleteOrderById(String orderId) {
        try{
            Optional<Orders> optionalOrder=orderRepository.findById(orderId);
            if(optionalOrder.isPresent()){

                orderRepository.delete(optionalOrder.get());
                orderResponseVO=OrderResponseVO.builder()
                        .message("Order of id: "+orderId+" is deleted successfully.")
                        .timeStamp(System.currentTimeMillis())
                        .order(optionalOrder.get())
                        .build();
                return orderResponseVO;
            }else{
                throw new OrderNotFoundException("Order of id: "+orderId+" not found.");
            }
        } catch (Exception e) {
            throw new OrderCreationException("Failed to delete order due to a database processing error.");
        }
    }
}
