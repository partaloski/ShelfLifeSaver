package com.partaloski.common.model.aws;

import java.util.*;

public class Statement {

    String effect;
    String action;
    Map<String, Map<String, Object>> condition;

    private List<String> resourceList;

    public Statement() {}

    public Statement(
            String effect,
            String action,
            List<String> resourceList,
            Map<String, Map<String, Object>> condition) {
        this.effect = effect;
        this.action = action;
        this.resourceList = resourceList;
        this.condition = condition;
    }

    public static Statement getEmptyInvokeStatement(String effect) {
        return new Statement(effect, "execute-api:Invoke", new ArrayList<>(), new HashMap<>());
    }

    public String getEffect() {
        return effect;
    }

    public void setEffect(String effect) {
        this.effect = effect;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String[] getResource() {
        return resourceList.toArray(new String[resourceList.size()]);
    }

    public void addResource(String resource) {
        resourceList.add(resource);
    }

    public Map<String, Map<String, Object>> getCondition() {
        return condition;
    }

    public void addCondition(String operator, String key, Object value) {
        condition.put(operator, Collections.singletonMap(key, value));
    }
}
