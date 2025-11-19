package com.td.server_management_td.soap.endpoint;

import com.td.server_management_td.model.Server;
import com.td.server_management_td.model.ServerStatus;
import com.td.server_management_td.service.ServerService;
import com.td.server_management_td.soap.dto.*;
import com.td.server_management_td.soap.mapper.ServerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.soap.SoapFaultException;

import java.util.List;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.com/servers";

    private final ServerService serverService;
    private final ServerMapper serverMapper;

    @Autowired
    public ServerEndpoint(ServerService serverService, ServerMapper serverMapper) {
        this.serverService = serverService;
        this.serverMapper = serverMapper;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ListServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest request) {
        try {
            List<Server> servers = serverService.listServers();
            ListServersResponse response = new ListServersResponse();
            response.setServers(serverMapper.toDtoList(servers));
            return response;
        } catch (Exception e) {
            throw createSoapFault("Error listing servers: " + e.getMessage());
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        try {
            Server server = new Server();
            server.setName(request.getName());
            server.setIpAddress(request.getIpAddress());
            
            Server created = serverService.createServer(server);
            CreateServerResponse response = new CreateServerResponse();
            response.setServer(serverMapper.toDto(created));
            return response;
        } catch (RuntimeException e) {
            throw createSoapFault("Error creating server: " + e.getMessage());
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RenameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        try {
            Server updated = serverService.renameServer(request.getId(), request.getNewName());
            RenameServerResponse response = new RenameServerResponse();
            response.setServer(serverMapper.toDto(updated));
            return response;
        } catch (RuntimeException e) {
            throw createSoapFault("Error renaming server: " + e.getMessage());
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getServerStatus(@RequestPayload GetServerStatusRequest request) {
        try {
            ServerStatus status = serverService.getServerStatus(request.getId());
            GetServerStatusResponse response = new GetServerStatusResponse();
            response.setStatus(serverMapper.toStatusDto(status));
            return response;
        } catch (RuntimeException e) {
            throw createSoapFault("Error getting server status: " + e.getMessage());
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StartServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        try {
            Server updated = serverService.startServer(request.getId());
            StartServerResponse response = new StartServerResponse();
            response.setServer(serverMapper.toDto(updated));
            return response;
        } catch (RuntimeException e) {
            throw createSoapFault("Error starting server: " + e.getMessage());
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        try {
            Server updated = serverService.stopServer(request.getId());
            StopServerResponse response = new StopServerResponse();
            response.setServer(serverMapper.toDto(updated));
            return response;
        } catch (RuntimeException e) {
            throw createSoapFault("Error stopping server: " + e.getMessage());
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        try {
            serverService.deleteServer(request.getId());
            return new DeleteServerResponse();
        } catch (IllegalStateException e) {
            throw createSoapFault("Cannot delete server: " + e.getMessage());
        } catch (RuntimeException e) {
            throw createSoapFault("Error deleting server: " + e.getMessage());
        }
    }

    private SoapFaultException createSoapFault(String message) {
        return new SoapFaultException(message);
    }
}

