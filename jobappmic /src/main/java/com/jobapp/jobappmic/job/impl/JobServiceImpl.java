package com.jobapp.jobappmic.job.impl;

import com.jobapp.jobappmic.job.Job;
import com.jobapp.jobappmic.job.JobRepository;
import com.jobapp.jobappmic.job.JobService;
import com.jobapp.jobappmic.job.clients.CompanyClient;
import com.jobapp.jobappmic.job.clients.ReviewClient;
import com.jobapp.jobappmic.job.dto.JobDTO;
import com.jobapp.jobappmic.job.external.Company;
import com.jobapp.jobappmic.job.external.Review;
import com.jobapp.jobappmic.job.mapper.JobMapper;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobServiceImpl implements JobService {

//    private List<Job> jobs  = new ArrayList<>();

    JobRepository jobRepository;

    @Autowired
    RestTemplate restTemplate;

    private CompanyClient companyClient;
    private ReviewClient reviewClient;



    public JobServiceImpl(JobRepository jobRepository, CompanyClient companyClient, ReviewClient reviewClient) {

        this.jobRepository = jobRepository;
        this.companyClient = companyClient;
        this.reviewClient =  reviewClient;
    }




    @Override
//    @CircuitBreaker(name="companyBreaker", fallbackMethod = "companyBreakerFallback ")
    @Retry(name="companyBreaker", fallbackMethod = "companyBreakerFallback ")
    public List<JobDTO> findAll() {

        List<Job> jobs = jobRepository.findAll();

        List<JobDTO> jobDTOS = new ArrayList<>();

        return jobs.stream().map(this::convertTODto).collect(Collectors.toList());
    }

    public List<String> companyBreakerFallback(Exception e){
        List<String> list = new ArrayList<>();
        return list;
    }

    private JobDTO convertTODto(Job job){

//            RestTemplate restTemplate = new RestTemplate();
            Company company = companyClient.getCompany(job.getCompanyId());
            List<Review> reviews = reviewClient.getReviews(job.getCompanyId());
//            ResponseEntity<List<Review>> reviewResponse =  restTemplate.exchange(
//                    "http://REVIEWS-SERVICE:8081/reviews?companyId=" + job.getCompanyId(),
//                    HttpMethod.GET,
//                    null,
//                    new ParameterizedTypeReference<List<Review>>() {
//                    }
//
//            );
//            List<Review> reviews = reviewResponse.getBody();

            JobDTO jobDTO = JobMapper.mapToJobWithCompanyDto(job,company,reviews);

            return  JobMapper.mapToJobWithCompanyDto(job , company, reviews);
    }

    @Override
    public void createJob(Job job) {
        jobRepository.save(job);

    }

    @Override
    public JobDTO getJobById(Long id) {
        Job job = jobRepository.findById(id).orElse(null);
        return convertTODto(job);
    }

    @Override
    public Boolean deleteJobById(Long id) {
        try{
            jobRepository.deleteById(id);
            return  true;

        } catch ( Exception e){
            return false;
        }

    }

    @Override
    public Boolean updateJob(Long id, Job updatedJob) {
        Optional<Job> jobOptional = jobRepository.findById(id);
        if ( jobOptional.isPresent()){
            Job job = jobOptional.get();
            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setLocation(updatedJob.getLocation());
            job.setMinSalary(updatedJob.getMinSalary());
            job.setMaxSalary(updatedJob.getMaxSalary());
            jobRepository.save(job);
            return true;
        }
        return false;
    }
}
