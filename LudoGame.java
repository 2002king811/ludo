import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class LudoGame extends JFrame {

    static final int CELL = 40;
    GamePanel panel;

    JButton rollButton;
    JButton restartButton;

    JLabel diceLabel;
    JLabel turnLabel;

    Random random = new Random();

    int dice = 0;
    int turn = 0;


    Player[] players = new Player[4];



    @SuppressWarnings("OverridableMethodCallInConstructor")
    public LudoGame(){

        setTitle("Java Ludo Game");

        setSize(700,760);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLayout(new BorderLayout());


        createPlayers();


        panel = new GamePanel();


        add(
                panel,
                BorderLayout.CENTER
        );


        JPanel bottom = new JPanel();


        rollButton =
                new JButton("ROLL DICE");


        restartButton =
                new JButton("RESTART");


        diceLabel =
                new JLabel("Dice: 0");


        turnLabel =
                new JLabel("Turn: RED");



        bottom.add(turnLabel);
        bottom.add(diceLabel);
        bottom.add(rollButton);
        bottom.add(restartButton);



        add(
                bottom,
                BorderLayout.SOUTH
        );



        rollButton.addActionListener(
                e -> roll1()
        );


        restartButton.addActionListener(
                e -> restart()
        );



        setLocationRelativeTo(null);

        setVisible(true);

    }
    void createPlayers(){

        players[0] =
                new Player(
                        "RED",
                        Color.RED
                );


        players[1] =
                new Player(
                        "GREEN",
                        Color.GREEN
                );


        players[2] =
                new Player(
                        "BLUE",
                        Color.BLUE
                );


        players[3] =
                new Player(
                        "YELLOW",
                        Color.YELLOW
                );

    }
    void roll1(){

        dice =
                random.nextInt(6)+1;


        diceLabel.setText(
                "Dice: "+dice
        );


        players[turn].move();


        turn++;


        if(turn==4)
            turn=0;



        turnLabel.setText(
                "Turn: "+
                players[turn].name
        );


        panel.repaint();

    }
    void restart(){

        for(Player p:players)
            p.reset();


        turn=0;

        dice=0;


        diceLabel.setText(
                "Dice: 0"
        );


        turnLabel.setText(
                "Turn: RED"
        );


        panel.repaint();

    }
    class Token {

        int pos=-1;

        Token(Color c){
        }

    }
    class Player {

        String name;

        Color color;

        ArrayList<Token> tokens =
                new ArrayList<>();


        Player(
                String n,
                Color c
        ){

            name=n;

            color=c;


            for(int i=0;i<4;i++)

                tokens.add(
                        new Token(c)
                );

        }
        void move(){

            for(Token t:tokens){

                if(t.pos<51){


                    if(t.pos==-1){

                        if(dice==6)

                            t.pos=0;

                    }
                    else{

                        t.pos+=dice;


                        if(t.pos>51)

                            t.pos=51;

                    }


                    break;

                }

            }

        }
        void reset(){

            for(Token t:tokens)

                t.pos=-1;

        }

    }
        class GamePanel extends JPanel {


        int[][] path = {

                {6,0},{6,1},{6,2},{6,3},{6,4},
                {5,4},{4,4},{3,4},{2,4},
                {2,5},{2,6},{3,6},{4,6},
                {5,6},{6,6},{6,7},
                {6,8},{5,8},{4,8},
                {3,8},{2,8},{2,9},
                {2,10},{3,10},{4,10},
                {5,10},{6,10},{6,11},
                {6,12},{7,12},{8,12},
                {8,11},{8,10},{9,10},
                {10,10},{11,10},{12,10},
                {12,9},{12,8},{11,8},
                {10,8},{9,8},{8,8},
                {8,7},{8,6},{9,6},
                {10,6},{11,6},{12,6},
                {12,5},{12,4},{11,4}

        };
        @SuppressWarnings("override")
        protected void paintComponent(Graphics g){

            super.paintComponent(g);


            drawBoard(g);


            drawTokens(g);

        }
        void drawBoard(Graphics g){


            g.setColor(Color.WHITE);

            g.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );



            for(int row=0; row<15; row++){


                for(int col=0; col<15; col++){


                    int x=50+col*CELL;

                    int y=20+row*CELL;



                    Color c=Color.WHITE;



                    // Player homes

                    if(row<6 && col<6)

                        c=new Color(255,180,180);



                    if(row<6 && col>8)

                        c=new Color(180,255,180);



                    if(row>8 && col<6)

                        c=new Color(180,180,255);



                    if(row>8 && col>8)

                        c=new Color(255,255,160);




                    // Center

                    if(row>=6 &&
                       row<=8 &&
                       col>=6 &&
                       col<=8)

                        c=Color.ORANGE;




                    g.setColor(c);


                    g.fillRect(
                            x,
                            y,
                            CELL,
                            CELL
                    );



                    g.setColor(Color.BLACK);


                    g.drawRect(
                            x,
                            y,
                            CELL,
                            CELL
                    );


                }

            }



            // Home circles

            drawHome(
                    g,
                    90,
                    60,
                    Color.RED
            );


            drawHome(
                    g,
                    410,
                    60,
                    Color.GREEN
            );


            drawHome(
                    g,
                    90,
                    380,
                    Color.BLUE
            );


            drawHome(
                    g,
                    410,
                    380,
                    Color.YELLOW
            );



        }
        void drawHome(
                Graphics g,
                int x,
                int y,
                Color c
        ){


            g.setColor(Color.WHITE);


            g.fillRoundRect(
                    x,
                    y,
                    120,
                    120,
                    20,
                    20
            );



            g.setColor(c);



            g.fillOval(
                    x+20,
                    y+20,
                    30,
                    30
            );


            g.fillOval(
                    x+70,
                    y+20,
                    30,
                    30
            );


            g.fillOval(
                    x+20,
                    y+70,
                    30,
                    30
            );


            g.fillOval(
                    x+70,
                    y+70,
                    30,
                    30
            );

        }

        void drawTokens(Graphics g){


            for(Player p:players){


                for(Token t:p.tokens){


                    drawToken(
                            g,
                            p,
                            t
                    );

                }

            }

        }

        void drawToken(
                Graphics g,
                Player p,
                Token t
        ){


            int x;
            int y;



            if(t.pos==-1){


                if(p.color==Color.RED){

                    x=120;
                    y=100;

                }

                else if(p.color==Color.GREEN){

                    x=440;
                    y=100;

                }

                else if(p.color==Color.BLUE){

                    x=120;
                    y=420;

                }

                else{

                    x=440;
                    y=420;

                }



            }

            else if(t.pos>=51){


                x=330;
                y=340;


            }

            else{


                int row =
                        path[t.pos][0];


                int col =
                        path[t.pos][1];



                x=50+col*CELL;

                y=20+row*CELL;

            }

            g.setColor(
                    p.color
            );


            g.fillOval(
                    x,
                    y,
                    25,
                    25
            );


            g.setColor(Color.BLACK);


            g.drawOval(
                    x,
                    y,
                    25,
                    25
            );


        }


    }
    // Safe positions on the Ludo track
    // Capture opponent tokens

    public static void main(String[] args){


        SwingUtilities.invokeLater(
                () -> extracted()
        );


    }
    private static void extracted() {
        new LudoGame();
    }

}

