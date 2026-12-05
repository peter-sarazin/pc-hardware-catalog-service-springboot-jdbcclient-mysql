package dev.petersarazin.pc_hardware_catalog_service.model;

public class Component {

    private Integer componentId;
    private Integer brandId;
    private String name;
    private String modelNumber;
    private Integer releaseDateYear;
    private Integer releaseDateMonth;
    private Integer releaseDateDay;

    public Integer getComponentId() { return componentId; }
    public void setComponentId( Integer componentId ) { this.componentId = componentId; }

    public Integer getBrandId() { return brandId; }
    public void setBrandId( Integer brandId ) { this.brandId = brandId; }

    public String getName() { return name; }
    public void setName( String name ) { this.name = name; }

    public String getModelNumber() { return modelNumber; }
    public void setModelNumber( String modelNumber ) { this.modelNumber = modelNumber; }

    public Integer getReleaseDateYear() { return releaseDateYear; }
    public void setReleaseDateYear( Integer releaseDateYear ) { this.releaseDateYear = releaseDateYear; }

    public Integer getReleaseDateMonth() { return releaseDateMonth; }
    public void setReleaseDateMonth( Integer releaseDateMonth ) { this.releaseDateMonth = releaseDateMonth; }

    public Integer getReleaseDateDay() { return releaseDateDay; }
    public void setReleaseDateDay( Integer releaseDateDay ) { this.releaseDateDay = releaseDateDay; }
}
