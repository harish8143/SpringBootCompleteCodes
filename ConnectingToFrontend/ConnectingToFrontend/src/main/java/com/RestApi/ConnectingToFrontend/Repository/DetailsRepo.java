package com.RestApi.ConnectingToFrontend.Repository;

import com.RestApi.ConnectingToFrontend.Model.Questions1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailsRepo  extends JpaRepository<Questions1,Integer> {
}
