package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.AccountDto;
import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountService {

    /*
    @param customerDto - CustomerDto Object
     */
    void createAccount(CustomerDto customerDto);

    /*
    @param mobileNumber - Input mobile number
    @return Account details based on given mobile number
     */
    CustomerDto fetchAccount(String mobileNumber);

    /*
    @param customerDto - customerDto object
    return boolean indicating if the update account detail is successful or not
     */
    boolean updateAccount(CustomerDto customerDto);

    /*
    @param mobileNumber
    return boolean indicating account is deleted or not
     */
    boolean deleteAccount(String mobileNumber);

}
