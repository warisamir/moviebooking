package com.User.Enum;

import java.util.Arrays;
import java.util.Optional;

//Singleton type instance
public enum Roles{
    CUSTOMER ("customer"),
    ADMIN("admin"),
    MANAGER("manager"),
    CASHIER("cashier"),
    SALESMAN("salesman");
    private String userType;
    Roles(String userType) {
        this.userType= userType;
    }
    public String getUserType(){
        return userType;
    }
    public static Optional<Roles> fromUserType(String userType){
        return Arrays.stream(values())
                .filter(role->role.getUserType().equals(userType))
                .findFirst();
    }
}
