/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import forms.ClientForm;
import forms.QuestionForm;
import java.net.URI;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import util.Question;

/**
 *
 * @author Windows HD
 */
public class GameClient extends WebSocketClient {

    private int playerId;
    private ClientForm form;

    public GameClient(String serverUri) throws Exception {
        super(new URI(serverUri));
    }

    public void setForm(ClientForm form) {
        this.form = form;
    }

    @Override
    public void onOpen(ServerHandshake sh) {
        System.out.println("Connected to server");
    }

    @Override
    public void onMessage(String message) {
        if (message.startsWith("WELCOME:")) {
            playerId = Integer.parseInt(message.split(":")[1]);
            if (form != null) {
                System.out.println("id playera je " + playerId);
                form.setPlayerId(playerId);
            }
        } else if (message.startsWith("TURN:")) {
            int turnId = Integer.parseInt(message.split(":")[1]);
            System.out.println("turnId " + turnId);
            if (form != null) {
                form.setActivePlayer(turnId == playerId);
            }
        } else if (message.startsWith("QUESTION:")) {
            String[] parts = message.split(":");
            String questionText = parts[1];
            String[] answers = {parts[2], parts[3], parts[4], parts[5]};
            int correctIndex = Integer.parseInt(parts[6]);
            Question q = new Question(questionText, answers, correctIndex);
            new QuestionForm(form, true, q, this).setVisible(true);
            boolean isCorrect = false;
            send("ANSWERED:" + isCorrect);
        } else if (message.startsWith("MOVE")) {
            String[] parts = message.split(":");
            playerId = Integer.parseInt(parts[1]);
            int x = Integer.parseInt(parts[2]);
            int y = Integer.parseInt(parts[3]);
            form.movePlayer(playerId, x, y);

        } else if (message.startsWith("GAME_OVER")) {
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(form, "You were kicked out! Game Over."));
            SwingUtilities.invokeLater(() -> this.close());
            SwingUtilities.invokeLater(() -> form.dispose());
        } else if (message.startsWith("KICK")) {
            int pId = Integer.parseInt(message.split(":")[1]);
        } else if (message.startsWith("WIN:")) {
            int winnerId = Integer.parseInt(message.split(":")[1]);
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(form, "Player #" + winnerId + " wins!"));
        }
    }

    @Override
    public void onClose(int i, String string, boolean bln) {
        System.out.println("Connection closed: " + string);
    }

    @Override
    public void onError(Exception excptn) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getPlayerId() {
        return playerId;
    }

    public void sendAnswer(boolean b) {
        send("ANSWER:" + b);
    }

    public void sendPlay() {
        send("PLAY:");
    }

    public static void main(String[] args) throws Exception {
        GameClient client = new GameClient("ws://localhost:8080");
        client.connectBlocking();

        ClientForm form = new ClientForm(client);
        client.setForm(form);
        form.setVisible(true);
    }
}
