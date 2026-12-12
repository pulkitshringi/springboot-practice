// com/pulkit/postbackend/model/Job.java
package com.pulkit.postbackend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// Plain data class (not a Spring bean): a new Job is created for every form submission
@Data  // Getters, setters, toString(), equals(), hashCode()
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Job {
    @Id
    private int jobId;
    private String jobProfile;
    private String jobDescription;
    private Integer jobReqExperience; // Integer (not int) so it can be null: "not sent" in a PATCH
    private List<String> jobStack;
}
