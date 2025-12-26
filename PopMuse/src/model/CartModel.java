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
  private ItemModel item;
    private int price;

    public CartModel(ItemModel item, int price) {
        this.item = item;
        this.price = price;
    }

    public ItemModel getItem() {
        return item;
    }

    public int getPrice() {
        return price;
    }

}
