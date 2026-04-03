package ru.irlix.partners.model.statistic;

public enum GroupType {

    DAY("Day", "по дням"),
    WEEK("Week", "по неделям"),
    MONTH("Month", "по месяцам");

    final String name;
    final String description;

    GroupType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
