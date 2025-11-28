package com.example.appuser;

public class ItemModel {
    private String itm_id;
    private String itm_headline;
    private String itm_description;
    private String itm_price;
    private String itm_productBrand;
    private String itm_category;
    private String itm_productImage;
    private String image;
    private String name;
    private String price;
    private String description;


    public ItemModel(String itm_headline, String itm_description, String itm_price,
                     String itm_productBrand, String itm_category, String itm_productImage, String name, String price, String image, String description) {
        this.itm_headline = itm_headline;
        this.itm_description = itm_description;
        this.itm_price = itm_price;
        this.itm_productBrand = itm_productBrand;
        this.itm_category = itm_category;
        this.itm_productImage = itm_productImage;
        this.name = name;
        this.price = price;
        this.image = image;
        this.description = description;
    }


    public String getItm_headline() {
        return itm_headline;
    }

    public void setItm_headline(String itm_headline) {
        this.itm_headline = itm_headline;
    }

    public String getItm_description() {
        return itm_description;
    }

    public void setItm_description(String itm_description) {
        this.itm_description = itm_description;
    }

    public String getItm_price() {
        return itm_price;
    }

    public void setItm_price(String itm_price) {
        this.itm_price = itm_price;
    }

    public String getItm_productBrand() {
        return itm_productBrand;
    }

    public void setItm_productBrand(String itm_productBrand) {
        this.itm_productBrand = itm_productBrand;
    }

    public String getItm_category() {
        return itm_category;
    }

    public void setItm_category(String itm_category) {
        this.itm_category = itm_category;
    }

    public String getItm_productImage() {
        return itm_productImage;
    }

    public void setItm_productImage(String itm_productImage) {
        this.itm_productImage = itm_productImage;
    }

    public String getItm_id() {
        return itm_id;
    }

    public void setItm_id(String itm_id) {
        this.itm_id = itm_id;
    }




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getImage() { return image; }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() { return description; }

    public void setDescription(String description) {
        this.description = description;
    }

    public ItemModel() {
    }

}