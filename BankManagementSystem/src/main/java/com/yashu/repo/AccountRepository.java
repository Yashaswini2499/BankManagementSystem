package com.yashu.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yashu.entity.Account;

public interface AccountRepository  extends JpaRepository<Account, Long>{

}
