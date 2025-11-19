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
    "server"
})
@XmlRootElement(name = "RenameServerResponse", namespace = "http://supnum.com/servers")
@NoArgsConstructor
@AllArgsConstructor
public class RenameServerResponse {
    
    @XmlElement(namespace = "http://supnum.com/servers", required = true)
    private ServerDto server;

    public ServerDto getServer() {
        return server;
    }

    public void setServer(ServerDto server) {
        this.server = server;
    }
}

