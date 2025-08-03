package com.kyc.constant;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.kyc.BankConfig.DynamicDataSourceConfig;
import com.kyc.BankMasterentity.BankMaster;
import com.kyc.bankMasterRepository.BankMasterRepository;

@Component
public class TargetDataSources1 {

    @Autowired
    private Environment environment;

    @Autowired
    private ApplicationContext context;

    @Autowired
   
    private DynamicDataSourceConfig dynamicDataSourceConfig;

    private final Map<Object, Object> dataSourceMap = new HashMap<>();

    @EventListener(ApplicationReadyEvent.class)
    public void loadDataSources() {
        BankMasterRepository repo = context.getBean(BankMasterRepository.class);
        List<String> shortNames = repo.findAllBankMasterShortNames();

        for (String schema : shortNames) {
            if (schema != null && !schema.trim().isEmpty()) {
                dataSourceMap.put(schema, createDataSource(schema));
            }
        }

        System.out.println("✅ Schemas loaded: " + dataSourceMap.keySet());
        dynamicDataSourceConfig.updateTargetDataSources();
    }

    public Map<Object, Object> getSchemaMap() {
        return dataSourceMap;
    }

    public DataSource createDataSource(String schema) {
        String baseUrl = environment.getProperty("spring.datasource.url");
        String finalUrl = baseUrl.replace("BankMaster", schema);
        return DataSourceBuilder.create()
            .url(finalUrl)
            .username(environment.getProperty("spring.datasource.username"))
            .password(environment.getProperty("spring.datasource.password"))
            .driverClassName(environment.getProperty("spring.datasource.driver-class-name"))
            .build();
    }
}
