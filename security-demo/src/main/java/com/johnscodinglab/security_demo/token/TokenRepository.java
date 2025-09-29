package com.johnscodinglab.security_demo.token;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TokenRepository extends JpaRepository<Token, Integer> {

    @Query("""
select t from Token t inner join User
""")
    List<Token> findAllValidTokensByUser(Integer userId);
}
