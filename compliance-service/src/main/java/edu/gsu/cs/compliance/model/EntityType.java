package edu.gsu.cs.compliance.model;

public enum EntityType {
    LLC("Limited Liability Company","LLC"),
    CORP("Corporation","CORP"),
    LLP("Limited Liability Partnership","LLP");

    private final String fullName;
    private final String shortName;

    EntityType(String fullName, String shortName){
        this.fullName = fullName;
        this.shortName = shortName;
    }
    public String getFullName(){ return fullName; }
    public String getShortName(){ return shortName; }
}
