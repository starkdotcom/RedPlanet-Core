package com.air.orderservice.controller;

import com.air.orderservice.entity.OrderResponseVO;
import com.air.orderservice.entity.Orders;
import com.air.orderservice.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrdersService ordersService;

    @GetMapping("/{orderId}")
    public ResponseEntity<Orders> getOrderById(@PathVariable String orderId){
        Orders order=ordersService.getOrderOfId(orderId);
        return new ResponseEntity<>(order,HttpStatus.OK);
    }
    @GetMapping(path = "/")
    public ResponseEntity<List<Orders>> getAllOrders(){
        List<Orders> OrdersList=ordersService.getAllOrders();
        return new ResponseEntity<>(OrdersList,HttpStatus.OK);
    }

    @PostMapping("/")
    public ResponseEntity<OrderResponseVO> createNewOrder(@RequestBody Orders order){
        OrderResponseVO orderResponse=ordersService.genOrder(order);
        return new ResponseEntity<>(orderResponse, HttpStatus.CREATED);
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<OrderResponseVO> updateOrder(@PathVariable String orderId,@RequestBody Orders order){
        OrderResponseVO updatedOrder=ordersService.updateOrder(orderId,order);
        return new ResponseEntity<>(updatedOrder,HttpStatus.OK);

    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<OrderResponseVO> deleteOrder(@PathVariable String orderId ){
        OrderResponseVO deletedOrder=ordersService.deleteOrderById(orderId);
        return new ResponseEntity<>(deletedOrder,HttpStatus.OK);

    }
}
