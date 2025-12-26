/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.ArrayList;
import java.util.LinkedList;
import javax.swing.table.DefaultTableModel;
import model.CartModel;
import model.ItemModel;
/**
 *
 * @author anwes
 */
public class CartController {
    private ArrayList<ItemModel> cartList = new ArrayList<>();
    
    
    public void addToCart(ItemModel item) {
        cartList.add(item);
    }
    public void clearCart() {
        cartList.clear();
    }
public DefaultTableModel getCartTableModel() {
        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Item Name", "Price"}, 0
        );

        for (ItemModel item : cartList) {
            model.addRow(new Object[]{
                item.getName(),
                item.getPrice()
            });
        }

        return model;
    }
}
