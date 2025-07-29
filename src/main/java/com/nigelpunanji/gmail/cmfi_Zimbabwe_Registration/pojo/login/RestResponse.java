package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestResponse {
    boolean success;
    String message;
    Object body;

//    public RestResponse(boolean success, String message, Object body) {
//        this.success = success;
//        this.message = message;
//        this.body = body; // 'body' will hold the combined data
//    }


    public RestResponse(boolean success, String message, String token, Object originalBody) {
        this.success = success;
        this.message = message;


        Map<String, Object> combinedBody = new HashMap<>();
        combinedBody.put("data", originalBody);
        combinedBody.put("token", token);

        this.body = combinedBody;
    }
}