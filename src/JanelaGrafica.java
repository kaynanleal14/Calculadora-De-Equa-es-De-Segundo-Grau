import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Color; 

public class JanelaGrafica extends JFrame
{
    JLabel textoAx, textoBx, textoCx, textoResultado;
    JTextField Ax, Bx, Cx, resultado;
    JButton botaoCalcular;
   
    JanelaGrafica(String titulo)
    {
        this.setSize(800, 600);
        this.setTitle("Calculadora de Equação de 2º Grau");
        this.setResizable(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
       
        this.getContentPane().setLayout(null);
        this.getContentPane().setBackground(Color.DARK_GRAY);
       
        botaoCalcular = new JButton("Calcular ");
        botaoCalcular.setSize(100,40);
        botaoCalcular.setLocation(600, 300);
        botaoCalcular.setBackground(Color.LIGHT_GRAY);
        this.add(botaoCalcular);
        botaoCalcular.addActionListener(e->
                {
                try{
                    int ax = Integer.parseInt(Ax.getText().trim());
                    int bx = Integer.parseInt(Bx.getText().trim());
                    int cx= Integer.parseInt(Cx.getText().trim());
                    EquacaoSegundoGrau equacao = new EquacaoSegundoGrau(ax, bx, cx);
                    resultado.setText(equacao.resultado());
                }catch(NumberFormatException erro){            //tratamento de erro para caso o usuario digite algo que não seja um número inteiro, aqui poderiamos usar o tipo Exception, que é o tipo de erro generico
                    resultado.setText("Erro: DIGITE APENAS NÚMEROS INTEIROS");
                }
                }
        );
        Ax = new JTextField();
        Ax.setSize(100,40);
        Ax.setLocation(150,100);
        Ax.setEditable(true);
        Ax.setBackground(Color.LIGHT_GRAY);
        this.add(Ax);
       
        textoAx = new JLabel("Valor de A");
        textoAx.setSize(100,40);
        textoAx.setLocation(50,100);
        textoAx.setForeground(Color.WHITE);
        this.add(textoAx);

        Bx = new JTextField();
        Bx.setSize(100,40);
        Bx.setLocation(150,150);
        Bx.setEditable(true);
        Bx.setBackground(Color.LIGHT_GRAY);
        this.add(Bx);

        textoBx = new JLabel("Valor de B");
        textoBx.setSize(100,40);
        textoBx.setLocation(50,150);
        textoBx.setForeground(Color.WHITE);
        this.add(textoBx);

        Cx = new JTextField();
        Cx.setSize(100,40);
        Cx.setLocation(150,200);
        Cx.setEditable(true);
        Cx.setBackground(Color.LIGHT_GRAY);
        this.add(Cx);

        textoCx = new JLabel("Valor de C");
        textoCx.setSize(100,40);    
        textoCx.setLocation(50,200);
        textoCx.setForeground(Color.WHITE);
        this.add(textoCx);

        resultado = new JTextField();
        resultado.setSize(500,40);
        resultado.setLocation(150,250);
        resultado.setEditable(false);
        resultado.setBackground(Color.LIGHT_GRAY);
        this.add(resultado);


        textoResultado = new JLabel("Resultado");
        textoResultado.setSize(100,40);
        textoResultado.setLocation(50,250);
        textoResultado.setForeground(Color.WHITE);
        this.add(textoResultado);

       
       
       
        this.setVisible(true);
    }
}