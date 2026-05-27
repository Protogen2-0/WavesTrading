package com.wavesinterprice.app.domain;

import static java.util.Objects.hash;

public class OrderRequest {

    public long productAmount;
    public String customerWallet;
    public String productName;
    public String state;
    public String stage;
    public String requirements;
    public String locationOfProducer;
    public String producerWallet;
    public String comments;
    public double finalCost;
    public String relevantDeliveryTime;
    public String relevantDeliveryTerms;
    public String relevantPaymentTerms;
    public boolean prepayment;
    public String hash;

    public OrderRequest(
        long productAmount,
        String customerWallet,
        String productName,
        String state,
        String stage,
        String requirements,
        String locationOfProducer,
        String producerWallet,
        String comments,
        double finalCost,
        String relevantDeliveryTime,
        String relevantDeliveryTerms,
        String relevantPaymentTerms,
        boolean prepayment
    ){
        this.productAmount = productAmount;
        this.customerWallet = customerWallet;
        this.productName = productName;
        this.state = state;
        this.stage = stage;
        this.requirements = requirements;
        this.locationOfProducer = locationOfProducer;
        this.producerWallet = producerWallet;
        this.comments = comments;
        this.finalCost = finalCost;
        this.relevantDeliveryTime = relevantDeliveryTime;
        this.relevantDeliveryTerms = relevantDeliveryTerms;
        this.relevantPaymentTerms = relevantPaymentTerms;
        this.prepayment  = prepayment;
        setHash();
    }

    public OrderRequest(){}

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
        setHash();
    }

    public String getHash() {
        return hash;
    }

    public void setHash() {
        this.hash = String.valueOf(hash(
                this.productAmount,
                this.customerWallet,
                this.productName,
                this.state,
                this.requirements,
                this.locationOfProducer,
                this.producerWallet,
                this.comments,
                this.finalCost,
                this.relevantDeliveryTime,
                this.relevantDeliveryTerms,
                this.relevantPaymentTerms,
                this.prepayment,
                this.stage
        ));
    }

    public boolean isPrepayment() {
        return prepayment;
    }

    public void setPrepayment(boolean prepayment) {
        this.prepayment = prepayment;
        setHash();
    }

    public long getProductAmount() {
        return productAmount;
    }

    public void setProductAmount(long productAmount) {
        this.productAmount = productAmount;
        setHash();
    }

    public String getCustomerWallet() {
        return customerWallet;
    }

    public void setCustomerWallet(String customerWallet) {
        this.customerWallet = customerWallet;
        setHash();
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
        setHash();
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
        setHash();
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
        setHash();
    }

    public String getLocationOfProducer() {
        return locationOfProducer;
    }

    public void setLocationOfProducer(String locationOfProducer) {
        this.locationOfProducer = locationOfProducer;
        setHash();
    }

    public String getProducerWallet() {
        return producerWallet;
    }

    public void setProducerWallet(String producerWallet) {
        this.producerWallet = producerWallet;
        setHash();
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
        setHash();
    }

    public String getRelevantDeliveryTime() {
        return relevantDeliveryTime;
    }

    public void setRelevantDeliveryTime(String relevantDeliveryTime) {
        this.relevantDeliveryTime = relevantDeliveryTime;
        setHash();
    }

    public double getFinalCost() {
        return finalCost;
    }

    public void setFinalCost(double finalCost) {
        this.finalCost = finalCost;
        setHash();
    }

    public String getRelevantDeliveryTerms() {
        return relevantDeliveryTerms;
    }

    public void setRelevantDeliveryTerms(String relevantDeliveryTerms) {
        this.relevantDeliveryTerms = relevantDeliveryTerms;
        setHash();
    }

    public String getRelevantPaymentTerms() {
        return relevantPaymentTerms;
    }

    public void setRelevantPaymentTerms(String relevantPaymentTerms) {
        this.relevantPaymentTerms = relevantPaymentTerms;
        setHash();
    }

}
