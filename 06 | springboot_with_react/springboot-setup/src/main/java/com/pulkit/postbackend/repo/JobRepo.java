// com/pulkit/postbackend/repo/JobRepo.java
package com.pulkit.postbackend.repo;

import com.pulkit.postbackend.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface JobRepo extends JpaRepository<Job, Integer> {

    List<Job> findByJobDescriptionContainingOrJobProfileContaining(String jobDescription, String jobProfile);
}
