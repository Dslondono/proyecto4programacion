package com.universidad.proyecto.model;

public class Student {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getFirstName(){return firstName;}
    public void setFirstName(String v){this.firstName=v;}
    public String getLastName(){return lastName;}
    public void setLastName(String v){this.lastName=v;}
    public String getEmail(){return email;}
    public void setEmail(String v){this.email=v;}
}
