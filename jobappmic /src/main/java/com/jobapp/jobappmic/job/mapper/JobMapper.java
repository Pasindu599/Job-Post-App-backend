package com.jobapp.jobappmic.job.mapper;

import com.jobapp.jobappmic.job.Job;
import com.jobapp.jobappmic.job.dto.JobDTO;
import com.jobapp.jobappmic.job.external.Company;
import com.jobapp.jobappmic.job.external.Review;

import java.util.List;

public class JobMapper {

    public static JobDTO mapToJobWithCompanyDto(
            Job job,
            Company company,
            List<Review> reviews
    ){
        JobDTO jobDto = new JobDTO();
        jobDto.setId(job.getId());
        jobDto.setTitle(job.getTitle());
        jobDto.setDescription(job.getDescription());
        jobDto.setMaxSalary(job.getMaxSalary());
        jobDto.setMinSalary(job.getMinSalary());
        jobDto.setCompany(company);
        jobDto.setReviews(reviews);

        return jobDto;
    }
}
