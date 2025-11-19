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
    "name",
    "ipAddress"
})
@XmlRootElement(name = "CreateServerRequest", namespace = "http://supnum.com/servers")
@NoArgsConstructor
@AllArgsConstructor
public class CreateServerRequest {
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private String name;
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private String ipAddress;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
}

