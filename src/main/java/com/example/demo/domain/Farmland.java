package com.example.demo.domain;


public class Farmland {

  private long id;
  private String farmlandName;
  private String crop;


  public Long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public String getFarmlandName() {
    return farmlandName;
  }

  public void setFarmlandName(String farmlandName) {
    this.farmlandName = farmlandName;
  }


  public String getCrop() {
    return crop;
  }

  public void setCrop(String crop) {
    this.crop = crop;
  }

  @Override
  public String toString() {
    return "Farmland{" +
            "id=" + id +
            ", farmlandName='" + farmlandName + '\'' +
            ", crop='" + crop + '\'' +
            '}';
  }
}
