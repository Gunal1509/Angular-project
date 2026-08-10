package com.project.angular.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.angular.model.*;

public interface UserRepository extends JpaRepository<User, Long> {

}
