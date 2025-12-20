/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import javax.swing.ImageIcon;
/**
 *
 * @author anwes
 */
public class Products {
   private String name;
    private double price;
    private ImageIcon image;

    public Product(String name, double price, ImageIcon image) {
        this.name = name;
        this.price = price;
        this.image = image;
    }

    public String getName() { 
        return name; 
    }
    public double getPrice() {
        return price; 
    }
    public ImageIcon getImage() { 
        return image; 
    } 
}
