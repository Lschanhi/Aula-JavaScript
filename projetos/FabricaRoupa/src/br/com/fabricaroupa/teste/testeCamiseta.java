package br.com.fabricaroupa.teste;

import javax.swing.JOptionPane;
import javax.swing.JColorChooser;
import java.awt.Color;

import br.com.fabricaroupa.model.*;

public class testeCamiseta {

    public static void main(String[] args) {

        Camiseta camiseta = new Camiseta();

        camiseta.setTipoTecido(JOptionPane.showInputDialog("Qual tecido da sua camiseta: "));

        // SELETOR DE COR RGB
        Color corSelecionada = JColorChooser.showDialog(null, "Escolha a cor da camiseta", Color.WHITE);
        camiseta.setCor(corSelecionada);

        camiseta.setTipoManga(JOptionPane.showInputDialog("Qual o tipo da manga: "));
        camiseta.setPeso(Double.parseDouble(JOptionPane.showInputDialog("Qual o peso da camiseta: ")));

        Color cor = camiseta.getCor();

        System.out.println("Sua camiseta tera o tecido: " + camiseta.getTipoTecido()
        		+ "\ncom a cor: " + nomeDaCor(cor)
                + " \ncom o codigo RGB: " + cor.getRed() + ", " + cor.getGreen() + ", " + cor.getBlue()
                + " \n a manga é: " + camiseta.getTipoManga()
                + " \ne o peso: " + camiseta.getPeso() + "Gr");
    }
    
    public static String nomeDaCor(Color cor) {

        int r = cor.getRed();
        int g = cor.getGreen();
        int b = cor.getBlue();

        if (r > 200 && g < 100 && b < 100) return "Vermelho";
        if (r < 100 && g > 200 && b < 100) return "Verde";
        if (r < 100 && g < 100 && b > 200) return "Azul";

        if (r > 200 && g > 200 && b < 100) return "Amarelo";
        if (r > 200 && g < 100 && b > 200) return "Magenta";
        if (r < 100 && g > 200 && b > 200) return "Ciano";

        if (r > 200 && g > 100 && g < 200 && b < 100) return "Laranja";
        if (r > 200 && g > 150 && b > 150) return "Rosa";

        if (r < 50 && g < 50 && b < 50) return "Preto";
        if (r > 200 && g > 200 && b > 200) return "Branco";

        if (r > 100 && g > 100 && b > 100) return "Cinza";

        if (r > 100 && g < 80 && b < 50) return "Marrom";

        if (r > 100 && b > 100 && g < 80) return "Roxo";

        return "Cor personalizada";
    }
}