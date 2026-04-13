import javax.swing.*;
import java.awt.*;
import java.util.*;

public class GUI extends JFrame {

    private JTextField cityField;
    private JTextArea edgeArea, resultArea;
    private JComboBox<String> sourceBox, destBox;

    private Map<String, Integer> cityToIndex = new HashMap<>();
    private Map<Integer, String> indexToCity = new HashMap<>();

    private Graph graph;

    public GUI() {

        setTitle("Smart Route Finder - Dijkstra");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // HEADER
        JLabel title = new JLabel("SMART ROUTE FINDER", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setOpaque(true);
        title.setBackground(new Color(25, 118, 210));
        title.setForeground(Color.WHITE);
        add(title, BorderLayout.NORTH);

        // LEFT PANEL
        JPanel left = new JPanel(new GridLayout(6, 1, 5, 5));
        left.setBorder(BorderFactory.createTitledBorder("Input"));

        cityField = new JTextField();
        JButton loadBtn = new JButton("Load Cities");

        edgeArea = new JTextArea(5, 20);

        left.add(new JLabel("Cities (comma separated):"));
        left.add(cityField);
        left.add(loadBtn);
        left.add(new JLabel("Edges (src dest weight):"));
        left.add(new JScrollPane(edgeArea));

        // RIGHT PANEL
        JPanel right = new JPanel(new GridLayout(6, 1, 5, 5));
        right.setBorder(BorderFactory.createTitledBorder("Route"));

        sourceBox = new JComboBox<>();
        destBox = new JComboBox<>();
        JButton runBtn = new JButton("Find Shortest Path");

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        right.add(new JLabel("Source"));
        right.add(sourceBox);
        right.add(new JLabel("Destination"));
        right.add(destBox);
        right.add(runBtn);
        right.add(new JScrollPane(resultArea));

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.CENTER);

        // ACTIONS
        loadBtn.addActionListener(e -> loadCities());
        runBtn.addActionListener(e -> runAlgo());
    }

    private void loadCities() {

        cityToIndex.clear();
        indexToCity.clear();

        sourceBox.removeAllItems();
        destBox.removeAllItems();

        String[] cities = cityField.getText().split(",");

        int i = 0;
        for (String c : cities) {
            String city = c.trim();
            if (city.isEmpty()) continue;

            cityToIndex.put(city, i);
            indexToCity.put(i, city);

            sourceBox.addItem(city);
            destBox.addItem(city);

            i++;
        }

        graph = new Graph(cityToIndex.size());

        JOptionPane.showMessageDialog(this, "Cities Loaded!");
    }

    private void runAlgo() {

        if (graph == null) {
            resultArea.setText("Load cities first!");
            return;
        }

        String[] lines = edgeArea.getText().split("\n");

        for (String line : lines) {
            String[] p = line.trim().split(" ");
            if (p.length != 3) continue;

            String a = p[0], b = p[1];
            int w = Integer.parseInt(p[2]);

            if (!cityToIndex.containsKey(a) || !cityToIndex.containsKey(b))
                continue;

            graph.addEdge(cityToIndex.get(a), cityToIndex.get(b), w);
        }

        String sCity = (String) sourceBox.getSelectedItem();
        String dCity = (String) destBox.getSelectedItem();

        int s = cityToIndex.get(sCity);
        int d = cityToIndex.get(dCity);

        String result = Dijkstra.shortestPath(graph, s, d, indexToCity);

        resultArea.setText(result);
    }

    public static void main(String[] args) {
        new GUI().setVisible(true);
    }
}