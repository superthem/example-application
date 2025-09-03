package com.magicvector.seller.application.controller.impl;
 
import com.magicvector.common.application.model.Request;
import com.magicvector.common.application.model.Response;
import com.magicvector.common.rest.annotation.SwaggerModule; 
import com.exampleaaa.exampleeee.application.controller.ExampleController;
import lombok.Data;
import lombok.extern.slf4j.Slf4j; 
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Data
@Slf4j
@Service
@SwaggerModule(name = "应用层示例",
        description = "应用层示例",
        author = "magicvector"
)
public class ExampleControllerImpl implements ExampleController {

//    @Autowired
//    private ClientDefinition.UserServiceClient userServiceClient;

    @Override
    public Response<String> sayHello(Request<String> request) {
        
        return Response.success("Hello, ");
    }
}
