package com.pt.mgmt.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class BillingGrpcService  extends BillingServiceImplBase{

    private static final Logger log = LoggerFactory.getLogger(BillingGrpcService.class);

    @Override
    public void createBillingAccount(BillingRequest request, StreamObserver<BillingResponse> responseObserver) {
        log.info("createBillingAccount request received {}", request.toString());

        // business logic - eg save to database or perform calculates
        BillingResponse response =BillingResponse.newBuilder()
                .setAccountId("56465")
                .setStatus("ACTIVE")
                .build();

        //sending response to client
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
