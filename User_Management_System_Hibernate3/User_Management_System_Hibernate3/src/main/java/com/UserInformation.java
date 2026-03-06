package com;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "user_info")
public class UserInformation {
    
    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "name", nullable = false)  // NOT NULL constraint
    private String nm;
    
    @Column(name = "email", nullable = false, unique = true)  // NOT NULL + UNIQUE
    private String eml;
    
    @Column(name = "mobile", nullable = false, unique = true, length = 10)  // NOT NULL + UNIQUE + max 10 chars
    private long mb;
    
    @Column(name = "gender", nullable = false)  // NOT NULL constraint
    private String gdr;
    
    public UserInformation() {
        // Default constructor
    }
    
    public UserInformation(String nm, String eml, long mb, String gdr) {
        setNm(nm);
        setEml(eml);
        setMb(mb);
        setGdr(gdr);
    }
    
    // Getters and setters (same as before)
    public int getId(){ 
    	return id; 
    }
    public void setId(int id){ 
    	this.id = id; 
    }
    
    public String getNm(){ 
    	return nm; 
    }
    public void setNm(String nm){ 
    	this.nm = nm; 
    }
    
    public String getEml(){ 
    	return eml; 
    }
    public void setEml(String eml){ 
    	this.eml = eml; 
    }
    
    public long getMb(){ 
    	return mb; 
    }
    public void setMb(long mb){ 
    	this.mb = mb; 
    }

    public String getGdr(){ 
    	return gdr; 
    }
    public void setGdr(String gdr){ 
    	this.gdr = gdr; 
    }
    
    @Override
    public String toString() {
        return ("User-Information:\nName: " + nm + "\t|Email: " + eml + "\t|Mob.-No.: " + mb + "\t|Gender: " + gdr);
    }
    
    public String printDetails() {
        return ("User-Information:\nId:"+id+"\t|Name: " + nm + "\t|Email: " + eml + "\t|Mob.-No.: " + mb + "\t|Gender: " + gdr);
    }
}