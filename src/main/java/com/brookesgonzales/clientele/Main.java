package com.brookesgonzales.clientele;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args){

        ClienteleManager clienteleManager = new ClienteleManager();
        SalesAssociate maxine = new SalesAssociate("Maxine", "Gonzales", 1234567, true);
        SalesAssociate charlie = new SalesAssociate("Charlie", "Smith", 123456799, true);
        Client brookes = new Client("Brookes", "Gonzales", "2102102102", "brookesgonzales@email.com");
        Client gabriela = new Client("Gabriela", "Alfonso", "2102102103", "gabrielaalfonso@email.com");
        Client blythe = new Client("Blythe", "Gonzales", "2102102104", "blythegonzales@email.com");
        Client lulu = new Client("Lulu", "Telles", "2102102105", "lulutelles@email.com");
        Client jessica = new Client("Jessica", "Arredondo", "2102102106", "jessicaarredondo@email.com");


        clienteleManager.addSalesAssociate(maxine);
        clienteleManager.addSalesAssociate(charlie);
        clienteleManager.addClient(brookes);
        clienteleManager.addClient(gabriela);
        clienteleManager.addClient(blythe);
        clienteleManager.addClient(lulu);
        clienteleManager.addClient(jessica);

        clienteleManager.addClientToBook(jessica, maxine);
        clienteleManager.addClientToBook(lulu, maxine);
        clienteleManager.addClientToBook(blythe, maxine);
        clienteleManager.addClientToBook(gabriela, maxine);
        clienteleManager.addClientToBook(brookes, maxine);
        clienteleManager.addClientToBook(jessica, charlie);
        clienteleManager.addClientToBook(lulu, charlie);

        ArrayList<Client> matchingClients = new ArrayList<>();
        matchingClients = clienteleManager.findClientsByLastName("Gonzales");
        for(Client client : matchingClients){
            System.out.println(client);
        }

//        System.out.println(clienteleManager.findClientByLastName("Alfonso"));
//        System.out.println(clienteleManager.findClientByLastName("Gonzales"));
//        System.out.println(clienteleManager.findClientByLastName("Gonzalez"));
    }
}
