package com.taxi.microservices.registration.orchestrator.service;

import com.taxi.microservices.contracts.registration.v1.RegistrationByPhoneRequest;
import com.taxi.microservices.contracts.registration.v1.RegistrationResponse;
import com.taxi.microservices.contracts.registration.v1.RegistrationServiceGrpc;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class RegistrationService extends RegistrationServiceGrpc.RegistrationServiceImplBase {

    @Override
    public void registerByPhone(
            RegistrationByPhoneRequest request,
            StreamObserver<RegistrationResponse> responseObserver
    ) {
        RegistrationResponse response = RegistrationResponse.newBuilder()
                .setRegistrationSessionId("sessionId v1")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
