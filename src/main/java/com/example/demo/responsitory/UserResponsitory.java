package com.example.demo.responsitory;

import java.util.List;
import java.util.Optional;

import org.hibernate.query.Page;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.User;

@Repository 

public interface UserResponsitory extends JpaRepository<User, Integer> {
    User findByUserNameAndPassword(String userName,String password);
    
	User findByUserName(String userName);
	
	@Query("SELECT u FROM User u WHERE u.userName = :name")
	User findUser(@Param("name") String name);
	
	
	@Query(value="SELECT * FROM user", nativeQuery = true)
	List<User> findAllUsers();
	
	User findByEmail(String email);

	
	
}
