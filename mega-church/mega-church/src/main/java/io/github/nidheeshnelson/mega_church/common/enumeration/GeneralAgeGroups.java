package io.github.nidheeshnelson.mega_church.common.enumeration;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "GeneralAgeGroups")
public enum GeneralAgeGroups {

    @Schema(name = "BABY")
    BABY(1, "B", "Infant / Baby", "0–2 years"),

    @Schema(name = "TODDLER")
    TODDLER(2, "T", "Toddler", "2–5 years"),

    @Schema(name = "CHILD")
    CHILD(3, "C", "Child", "5–13 years"),

    @Schema(name = "ADOLESCENT")
    ADOLESCENT(4, "A", "Teenager / Adolescent", "13–20 years"),

    @Schema(name = "YOUNG_ADULT")
    YOUNG(5, "Y", "Young Adult", "20–36 years"),

    @Schema(name = "MIDDLE_AGED")
    MIDDLE(6, "M", "Middle Aged Adult", "36–56 years"),

    @Schema(name = "SENIOR")
    SENIOR(7, "S", "Senior / Older Adult", "56+ years");

private final int order;
private final String code;
private final String label;
private final String range;

GeneralAgeGroups(int order, String code, String label, String range){
    this.order = order;
    this.code = code;
    this.label = label;
    this.range = range;
}

public int getOrder(){
    return order;
}

public String getCode(){
    return code;
}

public String getLabel(){
    return label;
}

public String getRange(){
    return range;
}

}
