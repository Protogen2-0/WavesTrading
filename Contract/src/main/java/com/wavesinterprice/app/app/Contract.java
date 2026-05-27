package com.wavesinterprice.app.app;


import com.wavesenterprise.sdk.contract.api.annotation.ContractAction;
import com.wavesenterprise.sdk.contract.api.annotation.ContractHandler;

import com.wavesenterprise.sdk.contract.api.domain.ContractCall;
import com.wavesenterprise.sdk.contract.api.state.ContractState;
import com.wavesenterprise.sdk.contract.api.state.TypeReference;
import com.wavesenterprise.sdk.contract.api.state.mapping.Mapping;

import com.wavesinterprice.app.domain.OrderRequest;
import com.wavesinterprice.app.domain.Organization;
import com.wavesinterprice.app.domain.Product;
import com.wavesinterprice.app.domain.User;


import java.util.*;

@ContractHandler
public class Contract {
    final private ContractCall call;
    final private Mapping<User> users;
    final private Mapping<Organization> organizations;
    public Mapping<Product> products;
    public Mapping<OrderRequest> orderRequests;
    public Map< String, ArrayList<String> > history;

    private long count;

    public Contract(ContractCall call, ContractState state) {
        this.call = call;
        this.users = state.getMapping(new TypeReference<User>() {}, "USER_MAPPING");
        this.products = state.getMapping(new TypeReference<Product>() {}, "PRODUCT_MAPPING");
        this.orderRequests = state.getMapping(new TypeReference<OrderRequest>() {}, "ORDER_REQUEST_MAPPING");
        this.organizations = state.getMapping(new TypeReference<Organization>() {}, "ORGANIZATION_MAPPING");
    }

    public void createUser(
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
    ) {
        users.put(
                publicKey,
                new User(
                        regionsOfManufacture,
                        regionsOfDelivery,
                        description,
                        regionCurrent,
                        FIO,
                        organizationName,
                        post,
                        isAdmin,
                        contactDetails,
                        publicKey
                )
        );
    }

    public void addHashToHistory(String id, String hash){
        ArrayList<String> list = this.history.get(id);
        list.add(hash);
        this.history.put(id, list);
    }

    @ContractAction
    public void regNewUser(
            String[] regionsOfManufacture,
            String[] regionsOfDelivery,
            String description,
            String regionCurrent,
            String FIO,
            String organizationName,
            String post,
            String[] contactDetails,
            String publicKey
    ) {
        if (!users.get(call.getCaller()).isAdmin())
            return; //only for admins, only operators can be admins, no need to check whether caller is operator
        if (users.has(publicKey)) return; //same public key cant be used for multiple accounts (?)
        createUser(
                regionsOfManufacture,
                regionsOfDelivery,
                description,
                regionCurrent,
                FIO,
                organizationName,
                post,
                false,
                contactDetails,
                publicKey
        );
        //user cant be insta-blocked when created
    }

    @ContractAction
    public void createOrganization(
            String locationAddress,
            String name,
            String type,
            String wallet,
            String description,
            String[] workersAddresses
    ){
        if( organizations.has(wallet) ) {
            Organization organization = organizations.get(wallet);
            String[] addresses = organization.getWorkersAddresses(); //get addresses array
            ArrayList<String> list = new ArrayList<>(List.of(addresses)); // cast to array list
            list.add(wallet); //add address
            addresses = list.toArray(new String[0]); // cast list back to array
            organization.setWorkersAddresses(addresses); // set array in org
            organizations.put(wallet, organization);
            return;
        }
        if( !users.hasAll( new HashSet<>( List.of(workersAddresses) ) ) ) return;
        organizations.put(wallet, new Organization(
                locationAddress,
                name,
                type,
                wallet,
                description,
                workersAddresses
        ));
        //organization cant be insta-blocked when created
    }

    @ContractAction
    public void changeAccountInfo(
            String[] regionsOfManufacture,
            String[] regionsOfDelivery,
            String description,
            String regionCurrent,
            String FIO,
            String organizationName,
            String post,
            String[] contactDetails,
            String publicKey
    ) {
        if (!users.get(call.getCaller()).isAdmin())
            return; //caller must be admin, since only operators can be admins no need to check whether caller is operator
        if (!users.has(publicKey)) return; // user must exist in mapping
        // creating new user instance is better cuz we won't need to call 8 change-functions
        User user = users.get(publicKey);
        createUser( //create func will put this user in mapping too
                regionsOfManufacture,
                regionsOfDelivery,
                description,
                regionCurrent,
                FIO,
                organizationName,
                post,
                user.isAdmin(),
                contactDetails,
                user.getPublicKey()
        );
        // admin can change any user's info (except the role/ public key)
    }

    @ContractAction
    public void blockOrUnblockUser(String wallet, boolean needToBeBlocked) {
        if (!users.get(call.getCaller()).isAdmin())
            return; //caller must be admin, since only operators can be admins no need to check whether caller is operator
        if (users.get(wallet).isAdmin()) return; //cant block other admins
        //no need to check whether user's block state is same as input
        User user = users.get(wallet);
        user.setBlocked(needToBeBlocked);
        users.put(wallet, user);
    }

    @ContractAction
    public void blockOrUnblockOrganization(String wallet, boolean needToBeBlocked){
        if (!users.get(call.getCaller()).isAdmin())
            return; //caller must be admin, since only operators can be admins no need to check whether caller is operator
        //no need to check whether organization's block state is same as input
        Organization organization = organizations.get(wallet);
        organization.setBlocked(needToBeBlocked);
        organizations.put(wallet, organization);
    }

    @ContractAction
    public void acceptProduct(String id) {
        if (!users.get(call.getCaller()).getPost().equalsIgnoreCase("operator")) return; //caller must be operator
        if (users.get(call.getCaller()).isBlocked()) return; //operator account cant be blocked
        Product product = products.get(id);
        //no need to check whether product is already accepted
        product.setAcceptedByOperator(true);
        products.put(id, product);
    }

    @ContractAction
    public void acceptRequest(
            String id,
            String relevantDeliveryTime,
            String relevantDeliveryTerms,
            String relevantPaymentTerms,
            String producerWallet,
            String locationOfProducer,
            double finalCost
    ) {
        if (!users.get(call.getCaller()).getPost().equalsIgnoreCase("producer"))
            return; //only producer can accept request
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("waiting for operator/producer accept") )
            return; //order must be created recently (state already cant be canceled)
        request.setRelevantDeliveryTime(relevantDeliveryTime);
        request.setRelevantDeliveryTerms(relevantDeliveryTerms);
        request.setRelevantPaymentTerms(relevantPaymentTerms);
        request.setLocationOfProducer(locationOfProducer);
        request.setProducerWallet(producerWallet);
        request.setFinalCost(finalCost);
        request.setState("waiting client confirmation");
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void cancelRequest(String id){
        // no need to check who is canceling request (?) // at least client CAN
        OrderRequest request = orderRequests.get(id);
        //no need to check current status
        request.setState("canceled");
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void acceptRequestTerms(String id){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("customer") ) return; //only for customers
        OrderRequest request = orderRequests.get(id);
        if( request.getState().equalsIgnoreCase("canceled") ) return; //order must not be canceled
        request.setState( request.isPrepayment() ? "waiting for prepayment" : "executing" );
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void prepayOrder(String id){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("customer") ) return; //only for customers
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("waiting for prepayment") )
            return; //order must be in prepayment state (state already cant be canceled)
        request.setState("executing");
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void stopExecutingOrder(String id){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("producer") ) return; //only for producers
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("executing") )
            return; //order must be in executing state (state already cant be canceled)
        request.setState("waiting for payment");
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void startComplaintProcess(String id){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("operator") ) return; //only for operators
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("waiting for payment") )
            return; //order must be waiting for payment (state already cant be canceled)
        request.setState("complaint work");
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }


    @ContractAction
    public void endComplaintProcess(String id, String comment){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("operator") ) return; //only for operators
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("complaint work") )
            return; //order must be in complaint work state (state already cant be canceled)
        request.setState("waiting for payment");
        request.setComments(comment);
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void payForOrder(String id){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("operator") ) return; //only for operators
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("waiting for payment") )
            return; //order must be waiting for payment (state already cant be canceled)
        request.setState("completed");
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void changeStage(String id, String stage){
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("producer") ) return; //only for producers
        OrderRequest request = orderRequests.get(id);
        if( !request.getState().equalsIgnoreCase("executing") )
            return; //order need to be in executing state (state already cant be canceled)
        request.setStage(stage + " : " + new Date());
        addHashToHistory(id, request.getHash());
        orderRequests.put(id, request);
    }

    @ContractAction
    public void createOrderRequest(
            long productAmount,
            String customerWallet,
            String productName,
            String requirements,
            boolean prepayment
    ){
        if( users.get(call.getCaller()).getPost().equalsIgnoreCase("producer") ) return;
        // no need to check whether current product exist
        OrderRequest request = new OrderRequest(
                productAmount,
                customerWallet,
                productName,
                "waiting for operator/producer accept",
                "",
                requirements,
                "",
                "",
                "",
                0.0d,
                "",
                "",
                "",
                prepayment
        );
        addHashToHistory(String.valueOf(++count), request.getHash());
        orderRequests.put(String.valueOf(count), request);
    }

    @ContractAction
    public void addUserToOrganization(String userWallet, String organizationWallet){
        if( !users.has(userWallet) ) return;
        if( !organizations.has(organizationWallet) ) return;
        Organization organization = organizations.get(organizationWallet);
        String[] addresses = organization.getWorkersAddresses(); //get addresses array
        ArrayList<String> list = new ArrayList<>(List.of(addresses)); // cast to array list
        list.add(userWallet); //add address
        addresses = list.toArray(new String[0]); // cast list back to array
        organization.setWorkersAddresses(addresses); // set array in org
        organizations.put(organizationWallet, organization);
    }

    @ContractAction
    public void createProduct(
            String name,
            String image,
            String description,
            String[] regions,
            double min_productionVolume,
            double max_productionVolume,
            String producerWallet,
            String requirements
    ) {
        if( !users.get(call.getCaller()).getPost().equalsIgnoreCase("operator") &&
            !users.get(call.getCaller()).getPost().equalsIgnoreCase("producer") ) return; //only for operator/producer
        Product product = new Product(
                name,
                image,
                description,
                regions,
                min_productionVolume,
                max_productionVolume,
                producerWallet,
                requirements,
                false
        );
        products.put(String.valueOf(++count), product);
    }

}
