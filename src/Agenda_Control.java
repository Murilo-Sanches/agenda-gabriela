package src;

import src.Agenda_Model;

public class Agenda_Control {
    Agenda_Model objAgendaModel = new Agenda_Model();

    public void inserirAgenda(String texto) {
        objAgendaModel.setTexto(texto);
        System.out.println("Cheguei: " + objAgendaModel.getTexto());
    }

}
