package com.wavesinterprice.app.domain;

public class User {
    public String[] regionsOfManufacture;
    public String[] regionsOfDelivery;
    public String description;
    public String regionCurrent;
    public String FIO;
    public String organizationName;
    public String post;
    public boolean isAdmin;
    public String[] contactDetails;
    public String publicKey;
    public boolean blocked;
    // public String[] / Product[] products (?)

    public User(
        String[] regionsOfManufacture,
        String[] regionsOfDelivery,
        String description,
        String regionCurrent,
        String FIO,
        String organizationName,
        String post,
        boolean isAdmin,
        String[] contactDetails,
        String publicKey
        ){
        this.FIO = FIO;
        this.contactDetails = contactDetails;
        this.publicKey = publicKey;
        this.blocked = false;
        this.organizationName = organizationName;
        if(post.equalsIgnoreCase("operator")){
            this.isAdmin = isAdmin;
            this.regionsOfManufacture = new String[]{};
            this.regionsOfDelivery = regionsOfDelivery;
            this.description = "";
            this.regionCurrent = "";
            this.post = "operator";
        } else if(post.equalsIgnoreCase("producer")){
            this.regionsOfManufacture = regionsOfManufacture;
            this.regionsOfDelivery = regionsOfDelivery;
            this.description = description;
            this.regionCurrent = "";
            this.post = "producer";
        } else if(post.equalsIgnoreCase("distributor")){
            this.regionsOfManufacture = new String[]{};
            this.regionsOfDelivery = regionsOfDelivery;
            this.description = "";
            this.regionCurrent = "";
            this.post = "producer";
        } else {
            this.regionsOfManufacture = new String[]{};
            this.regionsOfDelivery = new String[]{};
            this.description = "";
            this.regionCurrent = regionCurrent;
            this.post = "customer";
        }
    }

    public User(){};

    public String[] getRegionsOfManufacture() {
        return regionsOfManufacture;
    }

    public void setRegionsOfManufacture(String[] regionsOfManufacture) {
        if( !this.post.equalsIgnoreCase("producer")) return; //can change only for producer post
        this.regionsOfManufacture = regionsOfManufacture;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    public String[] getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String[] contactDetails) {
        this.contactDetails = contactDetails;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        if(post.equalsIgnoreCase("operator")){
            this.regionsOfManufacture = new String[]{};
            this.description = "";
            this.regionCurrent = "";
        } else if(post.equalsIgnoreCase("producer")){
            this.regionCurrent = "";
        } else if(post.equalsIgnoreCase("distributor")){
            this.regionsOfManufacture = new String[]{};
            this.description = "";
            this.regionCurrent = "";
        } else {
            this.regionsOfManufacture = new String[]{};
            this.regionsOfDelivery = new String[]{};
            this.description = "";
        }
        this.post = post;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getFIO() {
        return FIO;
    }

    public void setFIO(String FIO) {
        this.FIO = FIO;
    }

    public String getRegionCurrent() {
        return regionCurrent;
    }

    public void setRegionCurrent(String regionCurrent) {
        if( this.post.equalsIgnoreCase("customer") ) return; //can change only for non-customer posts
        this.regionCurrent = regionCurrent;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if( !this.post.equalsIgnoreCase("producer")) return; //can change only for producer post
        this.description = description;
    }

    public String[] getRegionsOfDelivery() {
        return regionsOfDelivery;
    }

    public void setRegionsOfDelivery(String[] regionsOfDelivery) {
        if( this.post.equalsIgnoreCase("customer") ) return; //can change only for non-customer posts
        this.regionsOfDelivery = regionsOfDelivery;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}
