package com.example.bach_api.infrastructure.external.config;

import com.example.bach_api.infrastructure.external.client.IGouvCommunesProvider;
import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class ApiGouvRestClientConfig {

    @Bean
    public RestClient restClient(RestClientCustomizer restClientCustomizer, ApiGouvProperties props) {
        RestClient.Builder builder = RestClient.builder().baseUrl(props.getBaseUrl());
        restClientCustomizer.customize(builder);
        return builder.build();
    }

    @Bean
    public IGouvCommunesProvider gouvCommunesProvider(RestClient restClient){
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        return factory.createClient(IGouvCommunesProvider.class);
    }
}
