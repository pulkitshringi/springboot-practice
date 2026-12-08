// com/pulkit/job/Job.java
package com.pulkit.job.model;

public class Job {
    int jobId;
    String jobProfile;
    String jobDescription;
    int jobReqExperience;
    String jobStack;


    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public String getJobProfile() {
        return jobProfile;
    }

    public void setJobProfile(String jobProfile) {
        this.jobProfile = jobProfile;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }

    public int getJobReqExperience() {
        return jobReqExperience;
    }

    public void setJobReqExperience(int jobReqExperience) {
        this.jobReqExperience = jobReqExperience;
    }

    public String getJobStack() {
        return jobStack;
    }

    public void setJobStack(String jobStack) {
        this.jobStack = jobStack;
    }


    @Override
    public String toString() {
        return "Job{" +
                "jobId=" + jobId +
                ", jobProfile='" + jobProfile + '\'' +
                ", jobDescription='" + jobDescription + '\'' +
                ", jobReqExperience=" + jobReqExperience +
                ", jobStack='" + jobStack + '\'' +
                '}';
    }
}
