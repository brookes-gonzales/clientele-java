package com.brookesgonzales.clientele;

import java.util.ArrayList;

public class ClienteleManager {

    private ArrayList<SalesAssociate> associates = new ArrayList<>();
    private ArrayList<Client> clients = new ArrayList<>();
    private ArrayList<ClientAssignment> clientAssignments = new ArrayList<>();

    public void addClient(Client client){
        clients.add(client);
    }

    public void addSalesAssociate(SalesAssociate associate){
        associates.add(associate);
    }

    public ArrayList<Client> findClientsByLastName(String name){
        ArrayList<Client> foundClients = new ArrayList<>();
        for(Client client : clients){
            if(client.getLastName().equals(name)){
                foundClients.add(client);
            }
        }

        return foundClients;
    }

    public ArrayList<Client> findClientsByFirstName(String name){
        ArrayList<Client> foundClients = new ArrayList<>();
        for(Client client : clients){
            if(client.getFirstName().equals(name)){
                foundClients.add(client);
            }
        }

        return foundClients;
    }

    public ArrayList<Client> findClientsByEmployeeNumber(int employeeNumber){
        ArrayList<Client> foundClients = new ArrayList<>();
        for(ClientAssignment assignment : clientAssignments){
            if(assignment.getAssociate().getEmployeeNumber() == employeeNumber){
                foundClients.add(assignment.getClient());
            }
        }
        return foundClients;
    }

    public ArrayList<Client> findClientsByEmail(String email){
        ArrayList<Client> foundClients = new ArrayList<>();
        for(Client client : clients){
            if(client.getEmail().equals(email)){
                foundClients.add(client);
            }
        }
        return foundClients;
    }

    public ArrayList<Client> findClientsByPhoneNumber(String phoneNumber){
        ArrayList<Client> foundClients = new ArrayList<>();
        for(Client client : clients){
            if(client.getPhoneNumber().equals(phoneNumber)){
                foundClients.add(client);
            }
        }
        return foundClients;
    }

    public void addClientToBook(Client client, SalesAssociate associate){
        for(ClientAssignment assignment: clientAssignments){
            if(assignment.getClient() == client && assignment.getAssociate() == associate){
                return;
            }
        }
        ClientAssignment assignment = new ClientAssignment(client, associate);
        clientAssignments.add(assignment);
    }
}
