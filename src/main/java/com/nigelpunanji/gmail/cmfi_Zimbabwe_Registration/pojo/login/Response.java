package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class Response {
    private String token;
    private User user;

//    public Response(String token, User user) {
//    }
}
