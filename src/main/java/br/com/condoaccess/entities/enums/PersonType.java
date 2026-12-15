package br.com.condoaccess.entities.enums;

public enum PersonType {

    VISITOR(1),
    SERVICE_PROVIDER(2),
    EMPLOYEE(3);

    private int code;

    private PersonType(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }

    public static PersonType valueOf(int code){
        for (PersonType value : PersonType.values()){
            if (value.getCode() == code){
                return value;
            }
        }
        throw  new IllegalArgumentException("Invalid PersonType code");
    }
}
