// Experiment 14: AWT program to handle mouse and key events
import java.awt.*;
import java.awt.event.*;

class AWTMouseKeyEvents extends Frame implements MouseListener, KeyListener {
    private static final long serialVersionUID = 1L;
    Label message;

    AWTMouseKeyEvents() {
        message = new Label("Click the window or press a key");
        add(message, BorderLayout.SOUTH);
        addMouseListener(this);
        addKeyListener(this);
        setSize(400, 250);
        setTitle("Mouse and Key Events");
        setFocusable(true);
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        message.setText("Mouse clicked at: " + e.getX() + ", " + e.getY());
    }
    public void mousePressed(MouseEvent e) { }
    public void mouseReleased(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) {
        message.setText("Mouse entered");
    }
    public void mouseExited(MouseEvent e) {
        message.setText("Mouse exited");
    }

    public void keyPressed(KeyEvent e) {
        message.setText("Key pressed: " + e.getKeyChar());
    }
    public void keyReleased(KeyEvent e) { }
    public void keyTyped(KeyEvent e) {
        message.setText("Key typed: " + e.getKeyChar());
    }

    public static void main(String[] args) {
        AWTMouseKeyEvents frame = new AWTMouseKeyEvents();
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
        java.awt.EventQueue.invokeLater(() -> frame.requestFocusInWindow());
    }
}
