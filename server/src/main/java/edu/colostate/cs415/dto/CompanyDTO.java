package edu.colostate.cs415.dto;

public class CompanyDTO {
    private String name;

    public CompanyDTO() {}

    public CompanyDTO(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
