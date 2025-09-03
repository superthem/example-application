package com.exampleaaa.exampleeee.application.controller;

import com.magicvector.common.application.annotation.user.Public;
import com.magicvector.common.application.model.Request;
import com.magicvector.common.application.model.Response;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public interface ExampleController {


    @PostMapping("/sayHello")
    @ApiOperation(value = "示例", notes = "示例")
    @Public
    Response<String> sayHello(@RequestBody Request<String> request);


}
