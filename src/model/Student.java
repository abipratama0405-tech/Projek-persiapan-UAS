/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import java.util.ArrayList;

/**
 *
 * @author ABI-PRATAMA
 */
public class Student extends Person {
    private String nim;
    private String Programstudy;
    private ArrayList<KRS> krsList;
    
    public Student(String idCard,String name, String nim,
            String Programstudy) {
        super(idCard, name);
        
        this.nim = nim;
        this.Programstudy = Programstudy;
        krsList = new ArrayList<>();
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public String getNim() {
        return nim;
    }
    public String getCardID() {
        return idCard;
    }
    
    public String getName() {
        return name;
    }
    
    public String getProgramstudy() {
        return Programstudy;
    }
    
    public void addKRS(KRS krs){
        krsList.add(krs);
    }
}
