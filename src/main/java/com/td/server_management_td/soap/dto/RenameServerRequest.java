package com.td.server_management_td.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", namespace = "http://supnum.com/servers", propOrder = {
    "id",
    "newName"
})
@XmlRootElement(name = "RenameServerRequest", namespace = "http://supnum.com/servers")
@NoArgsConstructor
@AllArgsConstructor
public class RenameServerRequest {
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private Long id;
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private String newName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }
}

