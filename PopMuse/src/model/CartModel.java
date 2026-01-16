/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author anwes
 */ 
public class CartModel {
  //Stores item added to car
  private ItemModel item;
  private double price;
  private int quantity;

public CartModel(ItemModel item, double price) {
        this.item = item;
        this.price = price;
        this.quantity = 1;
}
//used by CartController from the ItemModel
public ItemModel getItem() {
        return item;
    }
public double getPrice() {
        return price;
    }
public int getQuantity() {
        return quantity;
    }
public void increaseQuantity() {
        quantity++;
    }

    public double getTotalPrice() {
        return price * quantity;
    }
}
