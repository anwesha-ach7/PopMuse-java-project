/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/** 
 *
 * @author anwes
 */
public class ItemModel {
    private String name;
    private String price;
    private String type;
    private String artist;
    private String imagePath;

    //constructor initializes items
    public ItemModel(String imagePath, String name, String price, String type, String artist) {
    this.imagePath = imagePath;
    this.name = name;
    this.price = price;
    this.type = type;
    this.artist = artist;
}
// Getter Setter encapsulation
    public String getName() {
        return name; 
    }
    public String getImagePath() {
        return imagePath;
    }
    public String getPrice() {
        return price;
    }
    public String getType() {
        return type;
    }
    public String getArtist() {
        return artist; 
    }
    
    public void setName(String name) {
    this.name = name;
    }
    
    public void setImagePath(String path){
    this.imagePath = path;
    }


    public void setPrice(String price) {
        this.price = price;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
// for cart
    public ItemModel(String name, String price) {
        this.name = name;
        this.price = price;
    }
    
}
