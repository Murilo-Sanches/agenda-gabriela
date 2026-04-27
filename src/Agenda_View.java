package src;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import src.Agenda_Control;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Agenda_View extends JFrame implements ActionListener {
    private static final long serialVersionUI = 1L;
    JLabel jl_texto;
    JTextField jt_texto;
    JButton jb_inserir;

    Agenda_Control objAgendaControl = new Agenda_Control();

    public Agenda_View() {
        setTitle("Renova");
        setBounds(100, 100, 430, 300);

        jl_texto = new JLabel("Renova");
        jl_texto.setBounds(20, 20, 100, 20);
        jt_texto = new JTextField("Olá!");
        jt_texto.setBounds(130, 20, 100, 20);
        jb_inserir = new JButton("Inserir");
        jb_inserir.setBounds(20, 80, 100, 20);

        getContentPane().setLayout(null);
        getContentPane().add(jl_texto);
        getContentPane().add(jt_texto);
        getContentPane().add(jb_inserir);

        jb_inserir.addActionListener(this);

    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jb_inserir) {
            objAgendaControl.inserirAgenda(jt_texto.getText());
        }
    }
}
