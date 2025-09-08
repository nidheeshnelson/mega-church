package io.github.nidheeshnelson.mega_church.common.enumeration;

public enum AccessPreviledges {

    SENIOR_PASTOR(1, "S", "Senior Pastor"),
    ADMIN(2, "A", "Admin"),
    PASTOR(3, "P", "Pastor"),
    NON_PASTOR(4, "N", "Non Pastor"),
    OFFICE_STAFF(5, "O", "Office Staff"),
    VOLUNTEER(6, "V", "Volunteer"),
    MEMBER_ONLY(7, "M", "Member Only");

    private final int order;
    private final String code;
    private final String label;

    AccessPreviledges(int order, String code, String label){
        this.order = order;
        this.code = code;
        this.label = label;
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

}
