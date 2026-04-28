package com.app.rewards.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rewardsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Customer Rewards Calculator API")
                        .description("""
                                RESTful API for calculating customer reward points based on purchase history.
                                
                                **Reward Rules:**
                                - 2 points for every dollar spent **over $100** in a transaction
                                - 1 point for every dollar spent **between $50 and $100** in a transaction
                                - Amounts at or below $50 earn 0 points
                                
                                **Example:** $120 purchase = (2 × $20) + (1 × $50) = **90 points**
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Rewards API Team")
                                .email("rewards@example.com"))
                        .license(new License()
                                .name("Apache 2.0")));
    }
}
