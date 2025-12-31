package com.example.RoleBasesSecurity;

import java.util.List;

public class UserListRequest {

    public List<UserRequest> getUsers() {
        return users;
    }

    public void setUsers(List<UserRequest> users) {
        this.users = users;
    }

    private List<UserRequest> users;
}
