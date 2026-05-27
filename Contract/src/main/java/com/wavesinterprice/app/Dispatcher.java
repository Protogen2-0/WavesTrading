package com.wavesinterprice.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wavesenterprise.sdk.contract.grpc.GrpcJacksonContractDispatcherBuilder;
import com.wavesinterprice.app.app.Contract;

public class Dispatcher {
    public static void main(String[] args){
        GrpcJacksonContractDispatcherBuilder
                .builder()
                .contractHandlerType(Contract.class)
                .objectMapper(new ObjectMapper())
                .build()
                .dispatch();
    }
}
