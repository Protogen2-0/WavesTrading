package com.wavesinterprice.app.domain;

public class Organization {
    public String locationAddress;
    public String name;
    public String type;
    public String wallet;
    public String description;
    public String[] workersAddresses;
    public boolean blocked;

    public Organization(
        String locationAddress,
        String name,
        String type,
        String wallet,
        String description,
        String[] workersAddresses
    ){
        this.locationAddress = locationAddress;
        this.name = name;
        this.type = type;
        this.wallet = wallet;
        this.description = description;
        this.workersAddresses = workersAddresses;
    }

    public Organization(){};

    public String getLocationAddress() {
        return locationAddress;
    }

    public void setLocationAddress(String locationAddress) {
        this.locationAddress = locationAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getWallet() {
        return wallet;
    }

    public void setWallet(String wallet) {
        this.wallet = wallet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String[] getWorkersAddresses() {
        return workersAddresses;
    }

    public void setWorkersAddresses(String[] workersAddresses) {
        this.workersAddresses = workersAddresses;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}
