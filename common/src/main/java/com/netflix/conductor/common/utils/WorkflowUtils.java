package com.netflix.conductor.common.utils;

import com.netflix.conductor.common.metadata.workflow.WorkflowDef;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WorkflowUtils {
    public static WorkflowDef convertToWorkflowDef(final Object workflowDef) {
        final var objectMapper = new ObjectMapper();
        return objectMapper.convertValue(workflowDef, new TypeReference<WorkflowDef>() {});
    }
}
