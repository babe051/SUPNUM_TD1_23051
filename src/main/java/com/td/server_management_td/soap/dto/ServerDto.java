package com.td.server_management_td.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Server", namespace = "http://supnum.com/servers", propOrder = {
    "id",
    "name",
    "ipAddress",
    "status"
})
@NoArgsConstructor
@AllArgsConstructor
public class ServerDto {
    
    @XmlElement(namespace = "http://supnum.com/servers")
    private Long id;
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private String name;
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private String ipAddress;
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private ServerStatusDto status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public ServerStatusDto getStatus() {
        return status;
    }

    public void setStatus(ServerStatusDto status) {
        this.status = status;
    }
}

