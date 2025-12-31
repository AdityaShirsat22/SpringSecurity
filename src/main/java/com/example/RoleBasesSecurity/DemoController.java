package com.example.RoleBasesSecurity;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class DemoController {

    public String addUsers(@ResponseBody UserListRequest userListRequest)

}
