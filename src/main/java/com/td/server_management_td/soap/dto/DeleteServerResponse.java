package com.td.server_management_td.soap.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Data;
import lombok.NoArgsConstructor;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", namespace = "http://supnum.com/servers", propOrder = {})
@XmlRootElement(name = "DeleteServerResponse", namespace = "http://supnum.com/servers")
@Data
@NoArgsConstructor
public class DeleteServerResponse {
}

