/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.LinkedList;
import model.ItemModel;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
/**
 *
 * @author anwes
 */
public class itemController {
    private LinkedList<ItemModel> itemList = new LinkedList<>();  // Queue for current items
    private LinkedList<ItemModel> deleteHistory = new LinkedList<>();  // Stack for history
    public itemController() {
        prepareInitialItems();
    }
    public void prepareInitialItems() {
    itemList.add(new ItemModel("Images/taylor-merch-1.png", "The Eras Tour Hoodie - Beige", "75", "merch", "taylor swift"));
    itemList.add(new ItemModel("Images/taylor-merch-2.png", "Speak Now Tote bag", "35", "merch", "taylor swift"));
    itemList.add(new ItemModel("Images/taylor-merch-3.png", "The Eras Tour Sweatshirt", "75", "merch", "taylor swift"));

    itemList.add(new ItemModel("Images/ts1.png", "Taylor Swift Album", "50", "music", "taylor swift"));

    
    itemList.add(new ItemModel("Images/harry-merch-1.png", "Love On Tour - Hoodie", "75", "merch", "harry styles"));
    itemList.add(new ItemModel("Images/harry-merch-2.png", "Fine line - tshirt", "60", "merch", "harry styles"));
    itemList.add(new ItemModel("Images/harry-merch-3.png", "Love On Tour - tshirt", "65", "merch", "harry styles"));

    itemList.add(new ItemModel("Images/loveontour.png", "Love On Tour Ticket", "200", "tour", "harry styles"));

    itemList.add(new ItemModel("Images/hs1.png", "Harry Styles Album", "50", "music", "harry styles"));

    itemList.add(new ItemModel("Images/olivia-merch-1.png", "Olivia Rodrigo - jacket", "75", "merch", "olivia rodrigo"));
    itemList.add(new ItemModel("Images/olivia-merch-2.png", "Olivia Rodrigo - sweatshirt", "65", "merch", "olivia rodrigo"));
    itemList.add(new ItemModel("Images/olivia-merch-3.png", "Olivia Rodrigo - tshirt", "55", "merch", "olivia rodrigo"));

    itemList.add(new ItemModel("Images/or1.png", "Olivia Rodrigo Album", "50", "music", "olivia rodrigo"));

}
    public boolean addItem(String imagePath, String name, String price, String type, String artist) {
         if (name.isEmpty() || price.isEmpty() || type.isEmpty() || artist.isEmpty()) {
            return false;
        }
        ItemModel item = new ItemModel(imagePath, name, price, type, artist);
        itemList.add(item);
        return true;
    }

    public ItemModel deleteItem(String deleteName, String deleteType){
        if (deleteName.isEmpty() || deleteType.isEmpty()) {
            return null;
        }

        ItemModel found = null;
        for (ItemModel item : itemList) {
            if (item.getName().equalsIgnoreCase(deleteName) && item.getType().equalsIgnoreCase(deleteType)) {
                found = item;
                break;
            }
        }

        if (found != null) {
            itemList.remove(found);
            deleteHistory.addLast(found);
            return found;
        }
        return null;
    }

    public boolean updateItem(int index, String name, String price, String type, String artist) {
        if (index < 0 || index >= itemList.size()) {
            return false;
        }
        
        ItemModel item = itemList.get(index);
        item.setName(name);
        item.setPrice(price);
        item.setType(type);
        item.setArtist(artist);
        return true;
    }
    
    //To Load the table data
    public DefaultTableModel loadItemTable() {
        DefaultTableModel model = new DefaultTableModel(
            new Object[][] {},
            new String[] {"Item Image", "Item Name", "Item Price", "Item Type", "Artist"}
        );
        
        for (ItemModel i : itemList) {
            ImageIcon icon = null;
            if (i.getImagePath() != null && !i.getImagePath().isEmpty()) {
                ImageIcon raw = new ImageIcon(i.getImagePath());
                Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            }
            model.addRow(new Object[]{
                icon,
                i.getName(),
                i.getPrice(),
                i.getType(),
                i.getArtist()
            });
        }
        return model;
    }
    
 // To Load the history table
    public DefaultTableModel loadHistoryTable() {
        DefaultTableModel model = new DefaultTableModel(
            new Object[][] {},
            new String[] {"Item Name", "Item Price", "Item type", "Artist", "Status"}
        );
        for (ItemModel i : deleteHistory) {
            ImageIcon icon = null;
            if (i.getImagePath() != null && !i.getImagePath().isEmpty()) {
                ImageIcon raw = new ImageIcon(i.getImagePath());
                Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            }
            model.addRow(new Object[]{
                icon,
                i.getName(),
                i.getPrice(),
                i.getType(),
                i.getArtist()
            });
        }
        return model;
    }
    // To get item by index
    public ItemModel getItem(int index) {
        if (index >= 0 && index < itemList.size()) {
            return itemList.get(index);
        }
        return null;
    }
    
    // To get all items
    public LinkedList<ItemModel> getItemList() {
        return itemList;
    }
    
    // To get delete history
    public LinkedList<ItemModel> getDeleteHistory() {
        return deleteHistory;
    }
    
    // To get item by row selection
    public ItemModel getSelectedItem(int row) {
        if (row >= 0 && row < itemList.size()) {
            return itemList.get(row);
        }
        return null;
    }
}
