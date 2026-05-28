package edu.calpoly.csc.users;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;


public class CancelListener extends Frame implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        // Close window
        // https://docs.oracle.com/javase/tutorial/uiswing/events/actionlistener.html
        dispose();

    }
}
