package com.TaskManagementTool_b72.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskManagementTool_b72.Entity.Sprint;

@Repository
public interface SpritRepository extends JpaRepository<Sprint,Long>{

}
