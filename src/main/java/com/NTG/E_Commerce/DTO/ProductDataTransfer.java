package com.NTG.E_Commerce.DTO;

public class ProductDataTransfer {

    private Long id;
    private String name;
    private String description;
    private double weight;
    private double price;
    private String imageName;
    private Integer categoryId;

    public ProductDataTransfer() {
        super();
    }

    public ProductDataTransfer(Long id, String name, String description, double weight, double price, String imageName, Integer categoryId) {
        super();
        this.id = id;
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.price = price;
        this.imageName = imageName;
        this.categoryId = categoryId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    @Override
    public String toString() {
        return "ProductDataTransfer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", weight=" + weight +
                ", price=" + price +
                ", imageName='" + imageName + '\'' +
                ", categoryId=" + categoryId +
                '}';
    }
}
