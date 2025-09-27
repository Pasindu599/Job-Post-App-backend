package com.jobapp.companymic.company.messaging;


import com.jobapp.companymic.company.CompanyService;
import com.jobapp.companymic.company.dto.ReviewMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ReviewMessageConsumer {


    private final CompanyService companyService;

    public ReviewMessageConsumer(CompanyService companyService){
        this.companyService = companyService;
    }



    @RabbitListener(queues = "companyRatingQueue")
    public void consumeMessage(ReviewMessage reviewMessage){
        companyService.updateCompanyRating(reviewMessage);

    }




}
