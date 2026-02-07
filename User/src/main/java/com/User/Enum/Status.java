package com.User.Enum;

import java.util.Arrays;
import java.util.Optional;

public enum Status {
    ACTIVE("active"),
    INACTIVE("inactive"),
    BLOCKED("blocked");
    private String status;
    Status(String status){
        this.status= status;
    }
    public String getStatus(){
        return status;
    }
    public static Optional<Status> fromUserType(String status){
        return Arrays.stream(values())
                .filter(status1->status1.getStatus().equals(status))
                .findFirst();
    }

}
