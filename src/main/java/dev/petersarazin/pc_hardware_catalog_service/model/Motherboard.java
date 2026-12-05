package dev.petersarazin.pc_hardware_catalog_service.model;

public class Motherboard {

    private Integer motherboardId;
    private Integer componentId;
    private Integer chipsetId;

    public Integer getMotherboardId() { return motherboardId; }
    public void setMotherboardId( Integer motherboardId ) { this.motherboardId = motherboardId; }

    public Integer getComponentId() { return componentId; }
    public void setComponentId( Integer componentId ) { this.componentId = componentId; }

    public Integer getChipsetId() { return chipsetId; }
    public void setChipsetId( Integer chipsetId ) { this.chipsetId = chipsetId; }
}
