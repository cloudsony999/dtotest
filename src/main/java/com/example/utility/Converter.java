package com.example.utility;

import com.example.dto.UserDto;
import com.example.entity.User;

public class Converter {
    public static UserDto createUserDto(User user) {
        UserDto jali=new UserDto(
                user.getId(),
                user.getName(),
                user.getAddress(),
                user.getPhone());

                return jali;
    }
    public static User createUser(UserDto userdto) {
        User org=new User(
                userdto.getId(),
                userdto.getName(),
                userdto.getAddress(),
                userdto.getPhone()
        );
        return org;
    }


}
