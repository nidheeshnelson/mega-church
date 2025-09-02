package io.github.nidheeshnelson.mega_church.common.enumeration;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Nationality of a person")
public enum Nationality {
    @Schema(name = "SAME",description = "Nationality of a person is same")
    SAME(1, "same"),
    @Schema(name = "OTHER",description = "Nationality of a person is not same")
    OTHER(2, "other");
        
    private final int code;
    private final String label;
    
    Nationality(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public int getCode(){
        return code;
    }
    public String getLabel(){
        return label;
    }
}
