package Model;

public class RoomType {
    private String typeId; 
    private String typeName;
    private String facility;
    private double basePrice;

    public RoomType(String typeId, String typeName, String facility, double basePrice) {
        this.typeId = typeId; 
        this.typeName = typeName;
        this.facility = facility;
        this.basePrice = basePrice;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getFacility() {
        return facility;
    }

    public void setFacility(String facility) {
        this.facility = facility;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
}