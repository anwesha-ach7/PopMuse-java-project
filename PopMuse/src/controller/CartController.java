/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.table.DefaultTableModel;
import model.CartModel;
import model.ItemModel;
 
/** 
 *
 * @author anwes
 */
public class CartController {
    private CartModel[] queue;
    private int front;
    private int rear;
    private int size;
    
    public CartController() {
        queue = new CartModel[50]; //capacity
        front = 0;
        rear = -1;
        size = 0;
    }
    // ENQUEUE (Add to Cart)
    public void enqueue(ItemModel item) {
        //if item already exists: increase quantity
      try{
        for (int i = front; i <= rear; i++) {
            if (queue[i] != null &&
                queue[i].getItem().getName().equals(item.getName())) {
                queue[i].increaseQuantity();
                return;
            }
        }
        // Add new item
        if (rear < queue.length - 1) {
            rear++;
            queue[rear] = new CartModel(
                item,
                Double.parseDouble(item.getPrice().replace("$", ""))
            );
            size++;
        }
      }
      catch (NumberFormatException e) {
        System.out.println("Invalid price format.");
          
      }
    }
    // DEQUEUE
    public void dequeue() {
        if (size == 0) return;

        queue[front] = null;
        front++;
        size--;
    }
    // Send data to JTable
    public DefaultTableModel getCartTableModel() {
        String[] cols = {"Item", "Price", "Quantity", "Total"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        for (int i = front; i <= rear; i++) {
            if (queue[i] != null) {
                model.addRow(new Object[]{
                    queue[i].getItem().getName(),
                    queue[i].getPrice(),
                    queue[i].getQuantity(),
                    queue[i].getTotalPrice()
                });
            }
        }
        return model;
    }
    // Removing items in cart (using index)
    public void removeItem(int index) {
    if (index < 0 || index >= size){
        return;
    }
    // Shifting everything after index to the left
    for (int i = front + index; i < rear; i++) {
        queue[i] = queue[i + 1];
    }
    queue[rear] = null;
    rear--;
    size--;
}
public double getTotalPrice() {
    double total = 0; // store total cart price

    // loop through queue from front to rear
    for (int i = front; i <= rear; i++) {
        if (queue[i] != null) {
            total += queue[i].getTotalPrice(); // price × quantity
        }
    }
    return total;
}
public boolean isCartEmpty() {
    return size == 0;   // if no items in cart
}
public void clearCart() {
    queue = new CartModel[50]; // reset queue
    front = 0;
    rear = -1;
    size = 0;
}

}
