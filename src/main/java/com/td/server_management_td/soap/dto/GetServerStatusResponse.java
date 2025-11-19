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
    "status"
})
@XmlRootElement(name = "GetServerStatusResponse", namespace = "http://supnum.com/servers")
@NoArgsConstructor
@AllArgsConstructor
public class GetServerStatusResponse {
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private ServerStatusDto status;

    public ServerStatusDto getStatus() {
        return status;
    }

    public void setStatus(ServerStatusDto status) {
        this.status = status;
    }
}

