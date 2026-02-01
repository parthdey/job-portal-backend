package com.Jobportal.service;

import com.Jobportal.dto.LoginDTO;
import com.Jobportal.dto.UserDTO;
import com.Jobportal.exception.JobPortalException;
import jakarta.validation.Valid;

public interface UserService {
    public UserDTO registerUser(UserDTO userDTO) throws JobPortalException;

    public UserDTO loginUser( LoginDTO loginDTO) throws JobPortalException;

    public  Boolean sendOtp(String email) throws JobPortalException;
}
