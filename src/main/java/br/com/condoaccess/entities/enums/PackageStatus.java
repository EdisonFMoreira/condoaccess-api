package br.com.condoaccess.entities.enums;

public enum PackageStatus {

    WAITING_PICKUP(1),
    DELIVERED(2),
    RETURNED(3);

    private int code;

    private PackageStatus(int code){
        this.code = code;
    }

    public int getCode(){
        return code;
    }

    public static PackageStatus valueOf(int code){
        for (PackageStatus value : PackageStatus.values()){
            if (value.getCode() == code){
                return value;
            }
        }
        throw  new IllegalArgumentException("Invalid PackageStatus code");
    }

}
