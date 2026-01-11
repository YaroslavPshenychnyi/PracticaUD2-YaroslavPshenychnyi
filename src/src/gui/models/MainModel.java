package src.gui.models;

import src.gui.Model;
import src.products.DevOpsTool;
import src.products.Framework;
import src.products.IDE;
import src.products.SoftwareProduct;

import java.util.ArrayList;

public class MainModel implements Model {
    private ArrayList<SoftwareProduct> allProducts;
    private ArrayList<IDE> allIDEs;
    private ArrayList<Framework> allFrameworks;
    private ArrayList<DevOpsTool> allDevOpsTools;

    public MainModel() {
        this.products = new ArrayList<SoftwareProduct>();
    }

    public void addProduct(SoftwareProduct product) {
        this.products.add(product);
    }

    public ArrayList<SoftwareProduct> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<SoftwareProduct> products) {
        this.products = products;
    }
}
