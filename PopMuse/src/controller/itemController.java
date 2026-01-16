/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.util.LinkedList;
import model.ItemModel;
import javax.swing.table.DefaultTableModel;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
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
    //adding all the hardcoded items to the list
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
    //accepting item details from view
    public boolean addItem(String imagePath, String name, String price, String type, String artist) {
        if (!isFieldFilled(name)||!isFieldFilled(price)||!isFieldFilled(type)||!isFieldFilled(artist)||!isFieldFilled(imagePath)){
             JOptionPane.showMessageDialog(null,"Fill in all fields.","Input Error",JOptionPane.ERROR_MESSAGE);
            return false;
        }
         if (isDuplicateItem(name, type)) {
             JOptionPane.showMessageDialog(null,"This item already exists in the system.", "Duplicate Item", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            Double.parseDouble(price);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,"Price must be a numeric value.","Invalid Price",JOptionPane.ERROR_MESSAGE);
                return false;
            }
        if (Double.parseDouble(price) < 0) {
        JOptionPane.showMessageDialog(null,"Price cannot be negative.","Invalid Price",JOptionPane.ERROR_MESSAGE);
        return false;
            }
        File file = new File(imagePath);
        if (!file.exists()) {
            JOptionPane.showMessageDialog(null,"Selected image file does not exist.","Invalid Image Path",JOptionPane.ERROR_MESSAGE);
            return false;
        }
        ItemModel item = new ItemModel(imagePath, name, price, type, artist); //Creates a new ItemModel object and stores it
        itemList.add(item);
        return true;
    }
    //deletes item based on selected row
    public ItemModel deleteItemByIndex(int index) {
    if (index < 0 || index >= itemList.size()) {
        return null;
    }
    ItemModel removedItem = itemList.remove(index);
    deleteHistory.addLast(removedItem); 
    return removedItem;
}
    //updates existing item using index from table
    public boolean updateItem(int index,String imagePath, String name, String price, String type, String artist) {
        if (index < 0 || index >= itemList.size()) {
            return false;
        }
        if (!isFieldFilled(name) || !isFieldFilled(price)
            || !isFieldFilled(type) || !isFieldFilled(artist)) {
            JOptionPane.showMessageDialog(null,"All fields must be filled before updating.","Input Error",JOptionPane.ERROR_MESSAGE);
            return false;
        }
         try {
            Double.parseDouble(price);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,"Price must be a numeric value.","Invalid Price",JOptionPane.ERROR_MESSAGE);
            return false;
        }
         if (Double.parseDouble(price) < 0) {
        JOptionPane.showMessageDialog(null,"Price cannot be negative.","Invalid Price",JOptionPane.ERROR_MESSAGE);
        return false;
            }
        ItemModel item = itemList.get(index); //retrieve selected item
        //update each fields using setters
        item.setImagePath(imagePath);
        item.setName(name);
        item.setPrice(price);
        item.setType(type);
        item.setArtist(artist);
        return true;
    }
    
    
    
    //To Load the table data (converts itemList into table format)
    public DefaultTableModel loadItemTable() {
        DefaultTableModel model = new DefaultTableModel(new Object[][] {},new String[] {"Item Image", "Item Name", "Item Price", "Item Type", "Artist"});  // table structure   
        for (ItemModel i : itemList) {
            ImageIcon icon = null;
            if (i.getImagePath() != null && isFieldFilled(i.getImagePath())) {
                ImageIcon raw = new ImageIcon(i.getImagePath());
                Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            }
            model.addRow(new Object[]{icon,i.getName(),i.getPrice(),i.getType(),i.getArtist()}); // adding each item in table row
        }
        return model;
    }    
 // To Load the history table
   public DefaultTableModel loadHistoryTableStack() {
    DefaultTableModel model = new DefaultTableModel(new Object[][] {},new String[] {"Item Name", "Item Price", "Item type", "Artist", "Status"});

    // Simple stack using an array
    int n = deleteHistory.size();
    ItemModel[] stack = new ItemModel[n];
    int top = -1;

    // Push all items into stack
    for (int i = 0; i < n; i++) {
        stack[++top] = deleteHistory.get(i);
    }
    // Pop items from stack and add to table
    while (top >= 0) {
        ItemModel i = stack[top--];

        ImageIcon icon = null;
        if (i.getImagePath() != null && isFieldFilled(i.getImagePath())) {
            ImageIcon raw = new ImageIcon(i.getImagePath());
            Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
            icon = new ImageIcon(img);
        }

        model.addRow(new Object[]{icon,i.getName(),i.getPrice(),i.getType(),i.getArtist()});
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
    public int binarySearchArtist(ArrayList<String> list, String key) {
    int low = 0;
    int high = list.size() - 1;

    while (low <= high) {
        int mid = (low + high) / 2;
        int cmp = list.get(mid).compareToIgnoreCase(key);

        if (cmp == 0) return mid;
        else if (cmp < 0) low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}
public DefaultTableModel searchItemsByNamePartial(String keyword) {
    DefaultTableModel model = new DefaultTableModel(
        new Object[][]{},
        new String[]{"Item Image", "Item Name", "Item Price", "Item Type", "Artist"}
    );

    for (ItemModel item : itemList) {   // LINEAR SEARCH
        if (item.getName().toLowerCase().contains(keyword.toLowerCase())) {

            ImageIcon icon = null;
            if (item.getImagePath() != null && isFieldFilled(item.getImagePath())) {
                ImageIcon raw = new ImageIcon(item.getImagePath());
                Image img = raw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                icon = new ImageIcon(img);
            }

            model.addRow(new Object[]{
                icon,
                item.getName(),
                item.getPrice(),
                item.getType(),
                item.getArtist()
            });
        }
    }
    return model;
}

    public void sortItemsByName(){
    int size = itemList.size();

    for (int step = 0; step < size - 1; step++){
        int minIndex = step;
        for (int i = step + 1; i < size; i++){
            if (itemList.get(i).getName().compareToIgnoreCase(itemList.get(minIndex).getName()) < 0){
                minIndex = i;
            }
        }
        ItemModel temp = itemList.get(step);
        itemList.set(step, itemList.get(minIndex));
        itemList.set(minIndex, temp);
    }
}
public void sortItemsByPrice(){
    int size = itemList.size();
    for (int step = 0; step < size - 1; step++){
        int minIndex = step;
        for (int i = step + 1; i < size; i++){
            int price1 = Integer.parseInt(itemList.get(i).getPrice());
            int price2 = Integer.parseInt(itemList.get(minIndex).getPrice());
            if (price1 < price2) {
                minIndex = i;
            }
        }
        ItemModel temp = itemList.get(step);
        itemList.set(step, itemList.get(minIndex));
        itemList.set(minIndex, temp);
    }
}
public boolean isFieldFilled(String text){
    if (text == null){
        return false;
    }

    if (text.length() == 0){
        return false;
    }
    return true;
}
//loop through existing items and prevent duplicate items 
private boolean isDuplicateItem(String name, String type) {
    for (ItemModel item : itemList) {
        if (item.getName().equalsIgnoreCase(name)
                && item.getType().equalsIgnoreCase(type)) {
            return true;
        }
    }
    return false;
}

}



