/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import util.Position;
import util.Question;

/**
 *
 * @author Windows HD
 */
public class GameServer extends WebSocketServer {
    private int brojOstalihIgraca = 4;
    private static final int MAX_PLAYERS = 4;
    private final List<WebSocket> players = new ArrayList<>();
    private final Map<WebSocket, Integer> playerIds = new HashMap<>();
    List<Position> positions = List.of(
            new Position(1, 150, 35, 1),
            new Position(1, 220, 35, 2),
            new Position(1, 285, 35, 3),
            new Position(1, 350, 35, 4),
            new Position(1, 420, 35, 5),
            new Position(1, 510, 40, 6),
            new Position(1, 540, 140, 7),
            new Position(1, 540, 200, 8),
            new Position(1, 540, 260, 9),
            new Position(1, 540, 320, 10),
            new Position(1, 540, 400, 11),
            new Position(1, 510, 490, 12),
            new Position(1, 420, 530, 13),
            new Position(1, 345, 530, 14),
            new Position(1, 285, 530, 15),
            new Position(1, 225, 530, 16),
            new Position(1, 150, 530, 17),
            new Position(1, 60, 490, 18),
            new Position(1, 35, 410, 19),
            new Position(1, 35, 330, 20),
            new Position(1, 35, 270, 21),
            new Position(1, 35, 210, 22),
            new Position(1, 35, 140, 23),
            new Position(1, 60, 40, 24),
            new Position(1, 60, 40, 0),
            new Position(2, 540, 140, 1),
            new Position(2, 540, 200, 2),
            new Position(2, 540, 260, 3),
            new Position(2, 540, 320, 4),
            new Position(2, 540, 400, 5),
            new Position(2, 510, 490, 6),
            new Position(2, 420, 530, 7),
            new Position(2, 345, 530, 8),
            new Position(2, 285, 530, 9),
            new Position(2, 225, 530, 10),
            new Position(2, 150, 530, 11),
            new Position(2, 60, 490, 12),
            new Position(2, 35, 410, 13),
            new Position(2, 35, 330, 14),
            new Position(2, 35, 270, 15),
            new Position(2, 35, 210, 16),
            new Position(2, 35, 140, 17),
            new Position(2, 60, 40, 18),
            new Position(2, 150, 35, 19),
            new Position(2, 220, 35, 20),
            new Position(2, 285, 35, 21),
            new Position(2, 350, 35, 22),
            new Position(2, 420, 35, 23),
            new Position(2, 510, 40, 24),
            new Position(2, 510, 40, 0),
            new Position(3, 420, 530, 1),
            new Position(3, 345, 530, 2),
            new Position(3, 285, 530, 3),
            new Position(3, 225, 530, 4),
            new Position(3, 150, 530, 5),
            new Position(3, 60, 490, 6),
            new Position(3, 35, 410, 7),
            new Position(3, 35, 330, 8),
            new Position(3, 35, 270, 9),
            new Position(3, 35, 210, 10),
            new Position(3, 35, 140, 11),
            new Position(3, 60, 40, 12),
            new Position(3, 150, 35, 13),
            new Position(3, 220, 35, 14),
            new Position(3, 285, 35, 15),
            new Position(3, 350, 35, 16),
            new Position(3, 420, 35, 17),
            new Position(3, 510, 40, 18),
            new Position(3, 540, 140, 19),
            new Position(3, 540, 200, 20),
            new Position(3, 540, 260, 21),
            new Position(3, 540, 320, 22),
            new Position(3, 540, 400, 23),
            new Position(3, 510, 490, 24),
            new Position(3, 510, 490, 0),
            new Position(4, 35, 410, 1),
            new Position(4, 35, 330, 2),
            new Position(4, 35, 270, 3),
            new Position(4, 35, 210, 4),
            new Position(4, 35, 140, 5),
            new Position(4, 60, 40, 6),
            new Position(4, 150, 35, 7),
            new Position(4, 220, 35, 8),
            new Position(4, 285, 35, 9),
            new Position(4, 350, 35, 10),
            new Position(4, 420, 35, 11),
            new Position(4, 510, 40, 12),
            new Position(4, 540, 140, 13),
            new Position(4, 540, 200, 14),
            new Position(4, 540, 260, 15),
            new Position(4, 540, 320, 16),
            new Position(4, 540, 400, 17),
            new Position(4, 510, 490, 18),
            new Position(4, 420, 530, 19),
            new Position(4, 345, 530, 20),
            new Position(4, 285, 530, 21),
            new Position(4, 225, 530, 22),
            new Position(4, 150, 530, 23),
            new Position(4, 60, 490, 24),
            new Position(4, 60, 490, 0)
    );
    private final Set<Integer> kickedPlayers = new HashSet<>();
    private int currentPlayer = 1;
    private int questionNumber = 0;

    private final Map<Integer, Integer> playerCorrectAnswers = new HashMap<>();
    
    private final Map<Integer, Position> currentPositions = new HashMap<>();


    private final List<Question> questions = Arrays.asList(
            new Question("Capital of France?", new String[]{"Paris", "Rome", "Berlin", "Madrid"}, 0),
            new Question("2 + 2 = ?", new String[]{"3", "4", "5", "6"}, 1),
            new Question("Largest planet?", new String[]{"Earth", "Mars", "Jupiter", "Venus"}, 2),
            new Question("Color of the sun?", new String[]{"Blue", "Red", "Yellow", "Green"}, 2),
            new Question("Java is a ?", new String[]{"Drink", "Programming Language", "Animal", "Car"}, 1),
            new Question("Which is mammal?", new String[]{"Shark", "Whale", "Tuna", "Octopus"}, 1),
            new Question("Highest mountain in the world?", new String[]{"K2", "Everest", "Kangchenjunga", "Lhotse"}, 1),
            new Question("Which element has the chemical symbol O?", new String[]{"Oxygen", "Gold", "Silver", "Iron"}, 0),
            new Question("Who wrote 'Romeo and Juliet'?", new String[]{"Shakespeare", "Hemingway", "Tolkien", "Dickens"}, 0),
            new Question("What is the boiling point of water (°C)?", new String[]{"90", "80", "100", "120"}, 2),
            new Question("Which country has the maple leaf on its flag?", new String[]{"USA", "Canada", "UK", "Australia"}, 1),
            new Question("Speed of light is approximately?", new String[]{"300,000 km/s", "150,000 km/s", "450,000 km/s", "600,000 km/s"}, 0),
            new Question("Which planet is known as the Red Planet?", new String[]{"Venus", "Mars", "Mercury", "Saturn"}, 1),
            new Question("Who painted the Mona Lisa?", new String[]{"Van Gogh", "Picasso", "Leonardo da Vinci", "Michelangelo"}, 2),
            new Question("Which gas do plants absorb?", new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"}, 2),
            new Question("What is 9 * 9?", new String[]{"81", "72", "99", "91"}, 0),
            new Question("Smallest prime number?", new String[]{"0", "1", "2", "3"}, 2),
            new Question("Which ocean is the largest?", new String[]{"Atlantic", "Pacific", "Indian", "Arctic"}, 1),
            new Question("How many continents are there?", new String[]{"5", "6", "7", "8"}, 2),
            new Question("What is the chemical symbol for gold?", new String[]{"Ag", "Au", "Pb", "Pt"}, 1),
            new Question("Which language has the most native speakers?", new String[]{"English", "Mandarin", "Spanish", "Hindi"}, 1),
            new Question("How many days are in a leap year?", new String[]{"365", "366", "364", "367"}, 1),
            new Question("Who discovered gravity?", new String[]{"Newton", "Einstein", "Tesla", "Galileo"}, 0),
            new Question("Fastest land animal?", new String[]{"Lion", "Cheetah", "Horse", "Eagle"}, 1),
            new Question("Which organ pumps blood?", new String[]{"Lungs", "Kidneys", "Heart", "Liver"}, 2),
            new Question("H2O is the chemical formula of?", new String[]{"Salt", "Oxygen", "Water", "Hydrogen"}, 2),
            new Question("How many planets are in the Solar System?", new String[]{"7", "8", "9", "10"}, 1),
            new Question("Which country hosted the 2016 Olympics?", new String[]{"China", "Brazil", "UK", "Russia"}, 1),
            new Question("Which instrument has keys, pedals and strings?", new String[]{"Guitar", "Violin", "Piano", "Drums"}, 2),
            new Question("First man to walk on the moon?", new String[]{"Armstrong", "Gagarin", "Aldrin", "Collins"}, 0),
            new Question("What is 5 squared?", new String[]{"10", "20", "25", "15"}, 2),
            new Question("Which blood type is universal donor?", new String[]{"A", "B", "AB", "O negative"}, 3),
            new Question("Which desert is the largest in the world?", new String[]{"Sahara", "Gobi", "Antarctic Desert", "Kalahari"}, 2),
            new Question("What is the square root of 144?", new String[]{"10", "11", "12", "13"}, 2),
            new Question("Which is the smallest planet in our solar system?", new String[]{"Mercury", "Mars", "Venus", "Pluto"}, 0),
            new Question("How many sides does a hexagon have?", new String[]{"5", "6", "7", "8"}, 1),
            new Question("Which continent is the Sahara Desert in?", new String[]{"Asia", "Africa", "Australia", "South America"}, 1),
            new Question("Who is known as the Father of Computers?", new String[]{"Charles Babbage", "Alan Turing", "Bill Gates", "Steve Jobs"}, 0),
            new Question("What is the capital of Japan?", new String[]{"Beijing", "Seoul", "Tokyo", "Kyoto"}, 2),
            new Question("Which gas do humans exhale?", new String[]{"Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"}, 1),
            new Question("How many players in a football (soccer) team?", new String[]{"9", "10", "11", "12"}, 2),
            new Question("What is the freezing point of water in Celsius?", new String[]{"-1", "0", "1", "2"}, 1),
            new Question("Which is the longest river in the world?", new String[]{"Amazon", "Nile", "Yangtze", "Mississippi"}, 0),
            new Question("What is the largest mammal?", new String[]{"Elephant", "Blue Whale", "Giraffe", "Hippo"}, 1),
            new Question("Which galaxy is Earth in?", new String[]{"Andromeda", "Milky Way", "Whirlpool", "Sombrero"}, 1),
            new Question("How many colors are in a rainbow?", new String[]{"5", "6", "7", "8"}, 2),
            new Question("Which country is famous for kangaroos?", new String[]{"New Zealand", "Australia", "South Africa", "India"}, 1),
            new Question("What is the capital of Italy?", new String[]{"Rome", "Paris", "Milan", "Venice"}, 0),
            new Question("What is 15 divided by 3?", new String[]{"3", "4", "5", "6"}, 2),
            new Question("Which is the hardest natural substance?", new String[]{"Gold", "Iron", "Diamond", "Steel"}, 2),
            new Question("How many bones are in the adult human body?", new String[]{"206", "208", "210", "212"}, 0),
            new Question("Who developed the theory of relativity?", new String[]{"Newton", "Einstein", "Bohr", "Curie"}, 1),
            new Question("Which is the tallest animal?", new String[]{"Elephant", "Giraffe", "Horse", "Camel"}, 1),
            new Question("Which country is known as the Land of the Rising Sun?", new String[]{"China", "Japan", "Thailand", "Vietnam"}, 1),
            new Question("How many degrees in a circle?", new String[]{"180", "270", "360", "400"}, 2),
            new Question("What is the national sport of Japan?", new String[]{"Karate", "Sumo", "Judo", "Kendo"}, 1),
            new Question("Which element has symbol Na?", new String[]{"Nitrogen", "Sodium", "Neon", "Nickel"}, 1),
            new Question("Which animal lays eggs?", new String[]{"Dog", "Cat", "Duck", "Whale"}, 2),
            new Question("What is the fastest bird?", new String[]{"Eagle", "Hawk", "Falcon", "Ostrich"}, 2),
            new Question("What is the capital of Germany?", new String[]{"Munich", "Berlin", "Frankfurt", "Hamburg"}, 1),
            new Question("Which instrument has 6 strings?", new String[]{"Violin", "Guitar", "Cello", "Harp"}, 1),
            new Question("Who discovered America?", new String[]{"Columbus", "Magellan", "Cook", "Vespucci"}, 0),
            new Question("How many hours are in a day?", new String[]{"12", "24", "36", "48"}, 1),
            new Question("What is the tallest mountain in Africa?", new String[]{"Everest", "Kilimanjaro", "Elbrus", "Denali"}, 1),
            new Question("What is the chemical symbol for Iron?", new String[]{"I", "In", "Ir", "Fe"}, 3),
            new Question("Which planet has rings?", new String[]{"Earth", "Mars", "Saturn", "Venus"}, 2)
    );

    public GameServer(int port) {
        super(new InetSocketAddress(port));
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        if (players.size() < MAX_PLAYERS) {
            players.add(conn);
            int id = players.size();
            playerIds.put(conn, id);
            playerCorrectAnswers.put(id, 0);
            currentPositions.put(id, getStartPosition(id));
            conn.send("WELCOME:" + id);
            broadcast("PLAYER_JOINED:" + id);
            System.out.println("PLAYER " + id + " CONNECTED");

            if (players.size() == MAX_PLAYERS) {
                broadcast("START");
                sendTurnMessage();
            }
        } else {
            conn.close(1000, "Game full");
        }
    }

    @Override
    public void onClose(WebSocket conn, int i, String string, boolean bln) {
        Integer id = playerIds.get(conn);
        if (id != null) {
            players.remove(conn);
            playerIds.remove(conn);
            kickedPlayers.add(id);
            broadcast("PLAYER_LEFT:" + id);
        }
    }

    int X;
    int Y;

    @Override
    public void onMessage(WebSocket conn, String message) {
        Integer playerId = playerIds.get(conn);
        if (playerId == null) {
            return;
        }

        if (message.startsWith("PLAY:")) {
            sendQuestion(playerId);
        }

        if (message.startsWith("ANSWER:")) {
            boolean correct = Boolean.valueOf(message.split(":")[1]);
            if (correct) {
                playerCorrectAnswers.put(playerId, playerCorrectAnswers.get(playerId) + 1);
            }

            questionNumber++;
            System.out.println("QN: " + questionNumber);
            if (questionNumber == 6) {
                int numberOfFieldsForward = playerCorrectAnswers.get(playerId);
                
                if (numberOfFieldsForward > 24) {
                    numberOfFieldsForward = 24;
                }
                for (Position po : positions) {
                    if (playerId == po.getPlayerId() && po.getFieldNumber() == numberOfFieldsForward) {
                        X = po.getX();
                        Y = po.getY();
                    }
                }
                Position p = new Position(playerId, X, Y, numberOfFieldsForward);
                System.out.println("sve pre move");
                movePlayer(playerId, p);
                System.out.println("sve posle move");
                nextPlayer();
                questionNumber = 0;
            } else {
                sendQuestion(playerId);
            }
        }
    }

    @Override
    public void onError(WebSocket ws, Exception excptn) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void onStart() {
        System.out.println("Game server started on port " + getPort());
    }

    private void sendQuestion(int playerId) {
        WebSocket playerConn = getConnById(playerId);
        if (playerConn != null) {
            Random rand = new Random();
            Question q = questions.get(rand.nextInt(questions.size()));
            StringBuilder sb = new StringBuilder("QUESTION:" + q.getQuestion());
            for (String a : q.getAnswers()) {
                sb.append(":").append(a);
            }
            sb.append(":").append(q.getCorrectIndex());
            playerConn.send(sb.toString());
        }
    }

    private void sendTurnMessage() {
        broadcast("TURN:" + currentPlayer);
        sendQuestion(currentPlayer);
    }

    private void movePlayer(Integer playerId, Position pos) {

        System.out.println("Player:" + playerId + " MOVE: " + pos.getFieldNumber());
        for (Map.Entry<Integer, Position> entry : currentPositions.entrySet()) {
        int otherId = entry.getKey();
        Position otherPos = entry.getValue();

        if (otherId != playerId) {
            
            if (otherPos.getX() == pos.getX() && otherPos.getY() == pos.getY()) {
                System.out.println("Player " + playerId + " eats Player " + otherId);
                playerCorrectAnswers.put(otherId, 0);
                Position startPos = getStartPosition(otherId);
                currentPositions.put(otherId, startPos);
                broadcast("MOVE:" + otherId + ":" + startPos.getX() + ":" + startPos.getY());
            }
        }
    }

        
        currentPositions.put(playerId, pos);
        broadcast("MOVE:" + playerId + ":" + pos.getX() + ":" + pos.getY());
        if (pos.getFieldNumber() == 24) {
            
            broadcast("WIN:" + playerId);
            WebSocket conn = getConnById((int) playerId);
            conn.send("GAME_OVER:");
            deletePlayer(conn,playerId);
            brojOstalihIgraca--;
            if(brojOstalihIgraca == 0){
                broadcast("GAME_FINISHED");
                System.out.println("All players finished. Shutting down server.");
                try {
                    stop();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                System.exit(0);
            }
        }
    }

    private void nextPlayer() {
        do {
            currentPlayer++;
            if (currentPlayer > MAX_PLAYERS) {
                currentPlayer = 1;
            }
        } while (kickedPlayers.contains(currentPlayer));

        sendTurnMessage();
    }

    private WebSocket getConnById(int id) {
        for (WebSocket ws : playerIds.keySet()) {
            if (playerIds.get(ws) == id) {
                return ws;
            }
        }
        return null;
    }

    private void deletePlayer(WebSocket conn, int playerId) {
        Integer id = playerIds.get(conn);
        if(!kickedPlayers.contains(players.indexOf(playerId))){
            kickedPlayers.add(id);
            players.remove(conn);
            playerIds.remove(conn);
        }        
    }
    private Position getStartPosition(int playerId) {
        switch (playerId) {
            case 1: return new Position(1, 60, 40, 0);
            case 2: return new Position(2, 510, 40, 0);
            case 3: return new Position(3, 510, 490, 0);
            case 4: return new Position(4, 60, 490, 0);
            default: return new Position(playerId, 0, 0, 0);
        }
    }

    public static void main(String[] args) {
        GameServer server = new GameServer(8080);
        server.start();
    }

    

}
