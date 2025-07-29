package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.pojo.login;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.Enum.Levels;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.enums.UserRole;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.enums.UserStatus;
import lombok.Data;



@Data
public class CreateUserReq {
    private String name;
    private String ecNumber;
//    private Levels level;
    private String email;
    private String school;
    private UserRole role;
    private UserStatus status;
}
