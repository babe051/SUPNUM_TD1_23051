package com.td.server_management_td.soap.dto;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "ServerStatus", namespace = "http://supnum.com/servers")
@XmlEnum
public enum ServerStatusDto {
    STOPPED,
    RUNNING;

    public String value() {
        return name();
    }

    public static ServerStatusDto fromValue(String v) {
        return valueOf(v);
    }
}

