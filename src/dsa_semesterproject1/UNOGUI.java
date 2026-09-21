package dsa_semesterproject1;

import javax.swing.UIManager;
import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.ImageIcon;
import java.awt.Image;

public class UNOGUI extends javax.swing.JFrame {
Game g;
  static int p;
    
    public UNOGUI(Game data) {  
        
        initComponents();
        setResizable(false);
        this.g=data;
        Drawcard.setFocusable(false);
        Card1.setFocusable(false);
        Card2.setFocusable(false);
        Card3.setFocusable(false);
        Card4.setFocusable(false);
        Card5.setFocusable(false);
        Card6.setFocusable(false);
        Card7.setFocusable(false);
        Card8.setFocusable(false);
        Card9.setFocusable(false);
        Card10.setFocusable(false);
        Card11.setFocusable(false);
        Card12.setFocusable(false);
        StartGame.setFocusable(false);
        Back.setFocusable(false);
        
        Card1.addActionListener(e -> CardLogicPass(0));
        Card2.addActionListener(e -> CardLogicPass(1));
        Card3.addActionListener(e -> CardLogicPass(2));
        Card4.addActionListener(e -> CardLogicPass(3));
        Card5.addActionListener(e -> CardLogicPass(4));
        Card6.addActionListener(e -> CardLogicPass(5));
        Card7.addActionListener(e -> CardLogicPass(6));
        Card8.addActionListener(e -> CardLogicPass(7));
        Card9.addActionListener(e -> CardLogicPass(8));
        Card10.addActionListener(e -> CardLogicPass(9));
        Card11.addActionListener(e -> CardLogicPass(10));
        Card12.addActionListener(e -> CardLogicPass(11));
        
    }
    
    
    int games=0;
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Drawcard = new javax.swing.JButton();
        plnamedisplay = new javax.swing.JLabel();
        Card1 = new javax.swing.JButton();
        Card2 = new javax.swing.JButton();
        Card3 = new javax.swing.JButton();
        Card4 = new javax.swing.JButton();
        Card5 = new javax.swing.JButton();
        Card6 = new javax.swing.JButton();
        Card8 = new javax.swing.JButton();
        Card7 = new javax.swing.JButton();
        Card9 = new javax.swing.JButton();
        Card10 = new javax.swing.JButton();
        Card11 = new javax.swing.JButton();
        Card12 = new javax.swing.JButton();
        TopCARD = new javax.swing.JButton();
        StartGame = new javax.swing.JButton();
        Back = new javax.swing.JButton();
        Reset = new javax.swing.JButton();
        Warn = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel14.setBackground(new java.awt.Color(0, 0, 0));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 5));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("UNO");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel1)
                .addContainerGap(50, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setText("Deck :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setText("Top Card");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel4.setText("Current Turn : ");

        Drawcard.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        Drawcard.setText("Draw Card");
        Drawcard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        Drawcard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DrawcardActionPerformed(evt);
            }
        });

        plnamedisplay.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        plnamedisplay.setText("hhhhhhhhh");

        Card1.setBackground(new java.awt.Color(255, 255, 255));
        Card1.setBorder(null);
        Card1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Card1ActionPerformed(evt);
            }
        });

        Card2.setBackground(new java.awt.Color(255, 255, 255));
        Card2.setBorder(null);

        Card3.setBackground(new java.awt.Color(255, 255, 255));
        Card3.setBorder(null);

        Card4.setBackground(new java.awt.Color(255, 255, 255));
        Card4.setBorder(null);

        Card5.setBackground(new java.awt.Color(255, 255, 255));
        Card5.setBorder(null);

        Card6.setBackground(new java.awt.Color(255, 255, 255));
        Card6.setBorder(null);

        Card8.setBackground(new java.awt.Color(255, 255, 255));
        Card8.setBorder(null);

        Card7.setBackground(new java.awt.Color(255, 255, 255));
        Card7.setBorder(null);

        Card9.setBackground(new java.awt.Color(255, 255, 255));
        Card9.setBorder(null);

        Card10.setBackground(new java.awt.Color(255, 255, 255));
        Card10.setBorder(null);

        Card11.setBackground(new java.awt.Color(255, 255, 255));
        Card11.setBorder(null);

        Card12.setBackground(new java.awt.Color(255, 255, 255));
        Card12.setBorder(null);

        TopCARD.setBackground(new java.awt.Color(255, 255, 255));
        TopCARD.setBorder(null);
        TopCARD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TopCARDActionPerformed(evt);
            }
        });

        StartGame.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        StartGame.setText("Start");
        StartGame.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        StartGame.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                StartGameActionPerformed(evt);
            }
        });

        Back.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        Back.setText("Main Menu");
        Back.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        Reset.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        Reset.setText("Reset");
        Reset.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        Reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ResetActionPerformed(evt);
            }
        });

        Warn.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(102, 102, 102)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(TopCARD, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(444, 444, 444)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(plnamedisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addGap(45, 45, 45)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(Back, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(StartGame, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(18, 18, 18)
                                    .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(401, 401, 401)
                                    .addComponent(Warn, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Drawcard, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addGap(30, 30, 30)
                            .addComponent(Card1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card3, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card4, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card5, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card6, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card8, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card9, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card10, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card11, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(Card12, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(203, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(plnamedisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(127, 127, 127))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TopCARD, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(3, 3, 3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(StartGame, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Back, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Warn, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(Drawcard, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(89, 89, 89)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Card1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card4, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card5, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card6, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card8, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card7, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card9, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card10, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card11, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Card12, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void updateHand(Player player) {

    javax.swing.JButton[] buttons = {
        Card1, Card2, Card3, Card4, Card5, Card6,
        Card7, Card8, Card9, Card10, Card11, Card12
    };

    for (int i = 0; i < buttons.length; i++) {
        buttons[i].setIcon(null);
    }

    for (int i = 0; i < player.hand.size() && i < buttons.length; i++) {
        buttons[i].setIcon(CardImage.getCardIcon(player.hand.get(i)));
    }

    jPanel1.revalidate();
    jPanel1.repaint();
    
}

private void updateTurn() {
    plnamedisplay.setText(g.currentPlayer().getName());
    Warn.setText("");
}
    private void DrawcardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DrawcardActionPerformed
    Player current = g.currentPlayer();
     haswon(g.currentPlayer());
         
     
    if (current.hand.size() >= 12) {
        g.nextTurn();
        updateTurn();
        updateHand(g.currentPlayer());
        Warn.setText("Hand Full !");
        return;
    }

    g.drawCard();

    updateHand(current);

    g.nextTurn();

    updateTurn();
    updateHand(g.currentPlayer());  
    }//GEN-LAST:event_DrawcardActionPerformed

    private void TopCARDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TopCARDActionPerformed
       
    }//GEN-LAST:event_TopCARDActionPerformed

    private void StartGameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StartGameActionPerformed
       
if (games != 0)
        return;

    if (g == null) {
        System.out.println("Game object is null.");
        return;
    }

    if (g.players.isEmpty()) {
        System.out.println("No players found.");
        return;
    }

    games = 1;

    g.Startgame();

    TopCARD.setIcon(CardImage.getCardIcon(g.topCard));

    updateHand(g.currentPlayer());
    updateTurn();

        
        
    }//GEN-LAST:event_StartGameActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
       MainPage mp = new MainPage();
       this.dispose();
       mp.setVisible(true);
       
       
    }//GEN-LAST:event_BackActionPerformed
  
   private boolean haswon(Player player) {

    if (player.remainingcards()) {
        Warn.setText(player.getName() + " Has Won!");
        g.resetGame();
        return true;
    }

    return false;
}
    
    private void ResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetActionPerformed
    games = 0;

    g.resetGame();
    Warn.setText("");
    TopCARD.setIcon(null);
    Card1.setIcon(null);
    Card2.setIcon(null);
    Card3.setIcon(null);
    Card4.setIcon(null);
    Card5.setIcon(null);
    Card6.setIcon(null);
    Card7.setIcon(null);
    Card8.setIcon(null);
    Card9.setIcon(null);
    Card10.setIcon(null);
    Card11.setIcon(null);
    Card12.setIcon(null);

          
    }//GEN-LAST:event_ResetActionPerformed

    private void Card1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Card1ActionPerformed
      
    }//GEN-LAST:event_Card1ActionPerformed

private void CardLogicPass(int index) {

    if (g == null || g.currentPlayer() == null)
        return;

    Player oldPlayer = g.currentPlayer();

    if (g.playCard(index)) {

        updateHand(oldPlayer);

        TopCARD.setIcon(CardImage.getCardIcon(g.topCard));

        if (haswon(oldPlayer)) {
            return;
        }

        updateTurn();
        updateHand(g.currentPlayer());

    } else {

        Warn.setText("Invalid Move!");

    }
}
    
    
    public static void main(String args[]) {
       
        try {
        UIManager.setLookAndFeel(new FlatDarkLaf());
    } 
        catch (Exception e) {
        e.printStackTrace();
    }

    java.awt.EventQueue.invokeLater(() -> {
       // new Categoryselect(pl).setVisible(true);
    });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JButton Card1;
    private javax.swing.JButton Card10;
    private javax.swing.JButton Card11;
    private javax.swing.JButton Card12;
    private javax.swing.JButton Card2;
    private javax.swing.JButton Card3;
    private javax.swing.JButton Card4;
    private javax.swing.JButton Card5;
    private javax.swing.JButton Card6;
    private javax.swing.JButton Card7;
    private javax.swing.JButton Card8;
    private javax.swing.JButton Card9;
    private javax.swing.JButton Drawcard;
    private javax.swing.JButton Reset;
    private javax.swing.JButton StartGame;
    private javax.swing.JButton TopCARD;
    private javax.swing.JLabel Warn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JLabel plnamedisplay;
    // End of variables declaration//GEN-END:variables
}



class CardImage {
    
    private static final String IMAGE_PATH = "src/UNOCARDS/";

    public static ImageIcon getCardIcon(Cards card) {
    String fileName = card.toString() + ".jpg";
    
    java.io.File imageFile = new java.io.File(IMAGE_PATH + fileName);
    if (imageFile.exists()) {
        ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());

        Image scaledImage = icon.getImage().getScaledInstance(87, 147, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }
    
    java.net.URL url = CardImage.class.getResource("/cards/" + fileName);
    if (url != null) {
        ImageIcon icon = new ImageIcon(url);
        Image scaledImage = icon.getImage().getScaledInstance(87, 147, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }
    
    System.err.println("Image not found: " + fileName);
    return null;
}
}