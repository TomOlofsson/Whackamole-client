import javax.swing.*;
import java.awt.*;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class GameClientGUI extends JFrame {

    private Socket socket;
    private DataOutputStream out;

    public GameClientGUI() {
        setTitle("Digi-Whack Client");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            socket = new Socket("localhost", 5000);
            out = new DataOutputStream(socket.getOutputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }

        JButton playButton = new JButton("Play");
        JButton leaderboardButton = new JButton("Leaderboard");

        playButton.addActionListener(e -> sendCommand(1));
        leaderboardButton.addActionListener(e -> sendCommand(2));

        setLayout(new GridLayout(2, 1));
        add(playButton);
        add(leaderboardButton);
    }

    private void sendCommand(int command) {
        try {
            out.writeInt(command);
            out.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameClientGUI gui = new GameClientGUI();
            gui.setVisible(true);
        });
    }
}