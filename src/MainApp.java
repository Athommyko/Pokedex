import javax.swing.*;
import java.awt.*;

public class MainApp extends JFrame {

    public MainApp() {
        setTitle("Pokedex");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 2, 10, 10));

        // Instanciando os Pokémons
        Pokemon pikachu = new Pokemon("Pikachu", "Um Pokémon elétrico temperamental.", "Elétrico", "/imagens/pikachu.jpg");
        Pokemon bulbasaur = new Pokemon("Bulbasaur", "Um Pokémon planta/veneno muito destemido.", "Planta e Veneno", "/imagens/bulbasaur.jpg");
        Pokemon charmander = new Pokemon("Charmander", "Um Pokémon de fogo bastante imponente.", "Fogo", "/imagens/charmander.jpg");
        Pokemon squirtle = new Pokemon("Squirtle", "Um Pokémon aquático que lança água com muita potência.", "Água", "/imagens/squirtle.jpg");
        Pokemon koffing = new Pokemon("Koffing", "Um Pokémon mutcho loko.", "Veneno",  "/imagens/koffing.png");
        Pokemon jigglypuff = new Pokemon("Jigglypuff", "Um Pokémon borderline.", "Nomarl e Fada", "/imagens/jigglypuff.png");
        Pokemon mewtwo = new Pokemon("Mewtwo", "O único Pokémon criado artificialmente por Humanos", "Psiquico", "/imagens/mewtwo.png");
        Pokemon ponyta = new Pokemon("Ponyta", "Poney com crina e cauda flamejante", "Fogo" , "/imagens/ponyta.png");

        // Criando botões
        add(createButton(pikachu));
        add(createButton(bulbasaur));
        add(createButton(charmander));
        add(createButton(squirtle));
        add(createButton(koffing));
        add(createButton(jigglypuff));
        add(createButton(mewtwo));
        add(createButton(ponyta));
    }

    private JButton createButton(Pokemon pokemon) {
        JButton button = new JButton(pokemon.getNome());
        button.addActionListener(e -> new Pokedex(pokemon));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}