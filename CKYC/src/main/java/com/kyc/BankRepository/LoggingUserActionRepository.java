package com.kyc.BankRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kyc.Bankentity.LoggingUserAction;

public interface LoggingUserActionRepository extends JpaRepository<LoggingUserAction, Integer>{

}
