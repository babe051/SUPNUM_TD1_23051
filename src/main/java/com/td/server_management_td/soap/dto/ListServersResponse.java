package com.td.server_management_td.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", namespace = "http://supnum.com/servers", propOrder = {
    "servers"
})
@XmlRootElement(name = "ListServersResponse", namespace = "http://supnum.com/servers")
@NoArgsConstructor
@AllArgsConstructor
public class ListServersResponse {
    
    @XmlElement(name = "servers", namespace = "http://supnum.com/servers", required = true)
    private List<ServerDto> servers = new ArrayList<>();

    public List<ServerDto> getServers() {
        return servers;
    }

    public void setServers(List<ServerDto> servers) {
        this.servers = servers;
    }
}

