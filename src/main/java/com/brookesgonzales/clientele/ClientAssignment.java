package com.brookesgonzales.clientele;

public class ClientAssignment {

    private final Client client;
    private final SalesAssociate associate;

    public ClientAssignment(Client client, SalesAssociate associate){
        this.client = client;
        this.associate = associate;
    }

    public Client getClient() {
        return client;
    }

    public SalesAssociate getAssociate() {
        return associate;
    }
}
