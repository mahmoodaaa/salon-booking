package com.microservice.offering_service.error;

import org.springframework.http.HttpStatus;

public class RecordNotFoundExciption extends ApiBaseException {


    public RecordNotFoundExciption(String message) {
        super(message);
    }

    public HttpStatus getStatusCode(){

       return  HttpStatus.NOT_FOUND;

    }


}
