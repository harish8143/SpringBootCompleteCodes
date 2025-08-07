package com.FetchingFromDb.UserServiceData.Repository;

import com.FetchingFromDb.UserServiceData.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users,Integer> {
}
