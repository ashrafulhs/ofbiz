package com.company.meps;

import org.apache.ofbiz.entity.GenericValue;
import org.apache.ofbiz.service.GenericServiceException;
import org.apache.ofbiz.service.LocalDispatcher;
import org.apache.ofbiz.base.util.Debug;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service bridge exposing selected MEPS services.
 */
public class MEPSServiceBridge {
    public static final String module = MEPSServiceBridge.class.getName();

    private final LocalDispatcher dispatcher;

    public MEPSServiceBridge(LocalDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    public Map<String, Object> getProductionRunInfo(String productionRunId, GenericValue userLogin) {
        Map<String, Object> context = new HashMap<>();
        context.put("productionRunId", productionRunId);
        context.put("userLogin", userLogin);
        try {
            return dispatcher.runSync("getProductionRun", context);
        } catch (GenericServiceException e) {
            Debug.logError(e, "Error getting production run info", module);
            Map<String, Object> error = new HashMap<>();
            error.put("errorMessage", e.getMessage());
            return error;
        }
    }

    // Additional methods would follow similar patterns
    public Map<String, Object> createProductionRun(Map<String, Object> productionData, GenericValue userLogin) {
        Map<String, Object> context = new HashMap<>(productionData);
        context.put("userLogin", userLogin);
        try {
            return dispatcher.runSync("createProductionRun", context);
        } catch (GenericServiceException e) {
            Debug.logError(e, "Error creating production run", module);
            Map<String, Object> error = new HashMap<>();
            error.put("errorMessage", e.getMessage());
            return error;
        }
    }
}
