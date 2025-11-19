package com.td.server_management_td.soap.mapper;

import com.td.server_management_td.model.Server;
import com.td.server_management_td.model.ServerStatus;
import com.td.server_management_td.soap.dto.ServerDto;
import com.td.server_management_td.soap.dto.ServerStatusDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ServerMapper {

    public ServerDto toDto(Server server) {
        if (server == null) {
            return null;
        }
        ServerDto dto = new ServerDto();
        dto.setId(server.getId());
        dto.setName(server.getName());
        dto.setIpAddress(server.getIpAddress());
        dto.setStatus(toStatusDto(server.getStatus()));
        return dto;
    }

    public Server toEntity(ServerDto dto) {
        if (dto == null) {
            return null;
        }
        Server server = new Server();
        server.setId(dto.getId());
        server.setName(dto.getName());
        server.setIpAddress(dto.getIpAddress());
        if (dto.getStatus() != null) {
            server.setStatus(toStatus(dto.getStatus()));
        }
        return server;
    }

    public List<ServerDto> toDtoList(List<Server> servers) {
        if (servers == null) {
            return null;
        }
        return servers.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ServerStatusDto toStatusDto(ServerStatus status) {
        if (status == null) {
            return null;
        }
        return ServerStatusDto.valueOf(status.name());
    }

    public ServerStatus toStatus(ServerStatusDto statusDto) {
        if (statusDto == null) {
            return null;
        }
        return ServerStatus.valueOf(statusDto.name());
    }
}

