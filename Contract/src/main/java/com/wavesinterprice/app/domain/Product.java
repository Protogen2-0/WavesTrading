package com.wavesinterprice.app.domain;

public class Product {
    public String name;
    public String image;
    public String description;
    public String[] regions;
    public double min_productionVolume;
    public double max_productionVolume;
    public String[] distributors;
    public String producerWallet;
    public String requirements;
    public boolean acceptedByOperator;

    public Product(
        String name,
        String image,
        String description,
        String[] regions,
        double min_productionVolume,
        double max_productionVolume,
        String producerWallet,
        String requirements,
        boolean acceptedByOperator
    ){
        this.name = name;
        this.image = image;
        this.description = description;
        this.regions = regions;
        this.min_productionVolume = min_productionVolume;
        this.max_productionVolume = max_productionVolume;
        this.producerWallet = producerWallet;
        this.requirements = requirements;
        this.acceptedByOperator = acceptedByOperator;
    }

    public Product(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getProducerWallet() {
        return producerWallet;
    }

    public void setProducerWallet(String producerWallet) {
        this.producerWallet = producerWallet;
    }

    public String[] getDistributors() {
        return distributors;
    }

    public void setDistributors(String[] distributors) {
        this.distributors = distributors;
    }

    public double getMax_productionVolume() {
        return max_productionVolume;
    }

    public void setMax_productionVolume(double max_productionVolume) {
        this.max_productionVolume = max_productionVolume;
    }

    public double getMin_productionVolume() {
        return min_productionVolume;
    }

    public void setMin_productionVolume(double min_productionVolume) {
        this.min_productionVolume = min_productionVolume;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String[] getRegions() {
        return regions;
    }

    public void setRegions(String[] regions) {
        this.regions = regions;
    }

    public boolean isAcceptedByOperator() {
        return acceptedByOperator;
    }

    public void setAcceptedByOperator(boolean acceptedByOperator) {
        this.acceptedByOperator = acceptedByOperator;
    }
}
