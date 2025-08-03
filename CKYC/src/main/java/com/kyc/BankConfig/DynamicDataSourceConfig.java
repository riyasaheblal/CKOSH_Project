package com.kyc.BankConfig;

import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import com.kyc.constant.TargetDataSources1;

@Configuration
public class DynamicDataSourceConfig {

    @Autowired
    private TargetDataSources1 targetSchemas;

    private AbstractRoutingDataSource router;

    @Bean
    @Primary
    public DataSource dataSource() {
        router = new AbstractRoutingDataSource() {
            @Override
            protected Object determineCurrentLookupKey() {
                return SchemaContextHolder.getSchemaType();
            }
        };

        router.setDefaultTargetDataSource(targetSchemas.createDataSource("BankMaster"));
        router.setTargetDataSources(new HashMap<>()); // empty initially
        router.afterPropertiesSet();  // initialize router
        return router;
    }

    public void updateTargetDataSources() {
        Map<Object, Object> schemaMap = targetSchemas.getSchemaMap();
        if (!schemaMap.isEmpty()) {
            router.setTargetDataSources(schemaMap);
            router.afterPropertiesSet(); 
            System.out.println("🔄 Routing datasource targets updated: " + schemaMap.keySet());
        }
    }
}
