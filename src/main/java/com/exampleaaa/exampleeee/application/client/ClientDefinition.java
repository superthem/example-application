package com.exampleaaa.exampleeee.application.client;

import com.github.tbwork.anole.loader.Anole; 
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ClientDefinition {


    private static final String MTY_SERVICE_URL = "http://127.0.0.1:10081/";

//    @FeignClient(name = "BUYER-SERVICE", url = MTY_SERVICE_URL)
//    public interface UserServiceClient extends UserPortalService {
//
//    }

}
