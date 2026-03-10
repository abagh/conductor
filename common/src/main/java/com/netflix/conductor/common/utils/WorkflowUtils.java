package com.netflix.conductor.common.utils;

import com.netflix.conductor.common.metadata.workflow.WorkflowDef;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WorkflowUtils {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    public static WorkflowDef convertToWorkflowDef(final Object workflowDef) {
        return objectMapper.convertValue(workflowDef, new TypeReference<WorkflowDef>() {});
    }
}
