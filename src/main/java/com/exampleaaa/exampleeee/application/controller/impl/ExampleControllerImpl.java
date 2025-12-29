package com.exampleaaa.exampleeee.application.controller.impl;

import cn.magicvector.common.application.model.Request;
import cn.magicvector.common.application.model.Response;
import cn.magicvector.common.rest.annotation.SwaggerModule;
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
