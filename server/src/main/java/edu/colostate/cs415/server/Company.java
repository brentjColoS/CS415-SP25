package edu.colostate.cs415.server;
//import java.util.ArrayList;
//import java.util.List;

public class Company {
    private String name;
    //private List<String> worker;
    //private List<String> qualifications;
    //private List<String> projects;

    public Company(String name){
        this.name = name;

    }

    public String getname(){
        return name;
    }

    @Override
    public boolean equals(Object a) {
        if (this == a) return true; 
        if (a == null || getClass() != a.getClass()) return false; 
        Company company = (Company) a; 
        return name.equals(company.name);
    }

    public String toString(){
        int workersnum = 0;
        int projectsnum = 0;
        return name + ":" + workersnum +":" +projectsnum;

    }



    
}
