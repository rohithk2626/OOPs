// Experiment 15: AWT program using adapter classes
import java.awt.*;
import java.awt.event.*;

class AWTAdapterClasses extends Frame {
    private static final long serialVersionUID = 1L;
    Label message;

    AWTAdapterClasses() {
        message = new Label("Click, move the mouse, or press a key");
        add(message, BorderLayout.SOUTH);

        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                message.setText("Mouse clicked");
            }
        });

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                message.setText("Key pressed: " + e.getKeyChar());
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setTitle("Adapter Classes");
        setSize(400, 250);
        setFocusable(true);
        setVisible(true);
        java.awt.EventQueue.invokeLater(() -> requestFocusInWindow());
    }

    public static void main(String[] args) {
        new AWTAdapterClasses();
    }
}
