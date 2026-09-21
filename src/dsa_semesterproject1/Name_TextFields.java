
package dsa_semesterproject1;

import java.awt.Color;
import javax.swing.*;

public class Name_TextFields extends javax.swing.JFrame {
 private Game data=new Game(); 
public  static  String player1name=null;
public  static  String player2name=null;
public  static  String player3name=null;
public  static  String player4name=null;
    
    int playersnum;
    public Name_TextFields(int players) {
        initComponents();
        setResizable(false);
        fieldinitialize();
        setfieldsnum(players);
        playersnum=players;
        SwingUtilities.invokeLater(() -> {
        jPanel1.requestFocusInWindow();
    });
    }
    
    void fieldinitialize(){
        
        pl1field.setText("Enter Player 1 Name");
        pl2field.setText("Enter Player 2 Name");
        pl3field.setText("Enter Player 3 Name");
        pl4field.setText("Enter Player 4 Name");
        back.setFocusable(false);
        next.setFocusable(false);
    
    }
    
    void setfieldsnum(int numofplayers){
        if(numofplayers==2){
            pl3.setVisible(false);
            pl3field.setVisible(false);
            pl4.setVisible(false);
            pl4field.setVisible(false);
        }
        else if (numofplayers ==3){
            pl4.setVisible(false);
            pl4field.setVisible(false);
        }
    }
    
    boolean proceedflagcheck(){
        if(playersnum==2){
            
            int flag3=1;
            if(pl1field.getText().equals("") || pl1field.getText().equals("Enter Player 1 Name")){
                pl1field.setBackground(Color.red);               
                flag3=0;
            }
            if(pl2field.getText().equals("") || pl2field.getText().equals("Enter Player 2 Name")){
                pl2field.setBackground(Color.red); 
                flag3=0;
            }
            
            
            if(flag3==1){
                return true;
            }
            
        }
        
        else if(playersnum==3){
            
            int flag4=1;
            if(pl1field.getText().equals("") || pl1field.getText().equals("Enter Player 1 Name")){
                pl1field.setBackground(Color.red); 
                flag4=0;
            }
            if(pl2field.getText().equals("") || pl2field.getText().equals("Enter Player 2 Name")){
                pl2field.setBackground(Color.red); 
                flag4=0;
            }
            if(pl3field.getText().equals("") || pl3field.getText().equals("Enter Player 3 Name")){
                pl3field.setBackground(Color.red); 
                flag4=0;
            }
            
            
            if(flag4==1){
                return true;
            }
            
        }
        else if(playersnum==4){
            
            int flag5=1;
            if(pl1field.getText().equals("") || pl1field.getText().equals("Enter Player 1 Name")){
                pl1field.setBackground(Color.red); 
                flag5=0;
            }
            if(pl2field.getText().equals("") || pl2field.getText().equals("Enter Player 2 Name")){
                pl2field.setBackground(Color.red); 
                flag5=0;
            }
            if(pl3field.getText().equals("") || pl3field.getText().equals("Enter Player 3 Name")){
                pl3field.setBackground(Color.red); 
                flag5=0;
            }
            if(pl4field.getText().equals("") || pl4field.getText().equals("Enter Player 4 Name")){
                pl4field.setBackground(Color.red); 
                flag5=0;
            }                       
            if(flag5==1){
               return true; 
            }
            
            
        }
        return false;
    }
    
   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        pl1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        pl1field = new javax.swing.JTextField();
        pl2 = new javax.swing.JLabel();
        pl2field = new javax.swing.JTextField();
        pl3 = new javax.swing.JLabel();
        pl3field = new javax.swing.JTextField();
        pl4 = new javax.swing.JLabel();
        pl4field = new javax.swing.JTextField();
        back = new javax.swing.JButton();
        next = new javax.swing.JButton();

        jButton2.setText("jButton2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pl1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        pl1.setText("PLayer 1 ");

        jSeparator1.setBackground(new java.awt.Color(60, 63, 64));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel4.setText("Enter  Player  Names");

        pl1field.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        pl1field.setText("jTextField1");
        pl1field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                pl1fieldFocusLost(evt);
            }
        });
        pl1field.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pl1fieldMouseClicked(evt);
            }
        });

        pl2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        pl2.setText("PLayer 2");

        pl2field.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        pl2field.setText("jTextField1");
        pl2field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                pl2fieldFocusLost(evt);
            }
        });
        pl2field.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pl2fieldMouseClicked(evt);
            }
        });

        pl3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        pl3.setText("PLayer 3");

        pl3field.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        pl3field.setText("jTextField1");
        pl3field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                pl3fieldFocusLost(evt);
            }
        });
        pl3field.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pl3fieldMouseClicked(evt);
            }
        });

        pl4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        pl4.setText("PLayer 4");

        pl4field.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        pl4field.setText("jTextField1");
        pl4field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                pl4fieldFocusLost(evt);
            }
        });
        pl4field.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pl4fieldMouseClicked(evt);
            }
        });

        back.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });

        next.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        next.setText("Proceed");
        next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(298, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(340, 340, 340))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pl4, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pl3, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pl2, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pl1, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(102, 102, 102)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pl4field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pl3field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pl2field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pl1field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(269, 269, 269))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(next)
                        .addGap(18, 18, 18))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pl1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pl1field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pl2field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pl2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pl3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pl3field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pl4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pl4field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 126, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(next, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(87, 87, 87))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pl1fieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pl1fieldMouseClicked
        //pl1field.setBackground(new java.awt.Color(202, 95, 249));
        if(pl1field.getText().equals("Enter Player 1 Name")){
            pl1field.setText("");
        }
        
    }//GEN-LAST:event_pl1fieldMouseClicked

    private void pl2fieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pl2fieldMouseClicked
       // pl2field.setBackground(new java.awt.Color(202, 95, 249));
        if(pl2field.getText().equals("Enter Player 2 Name")){
            pl2field.setText("");
        }
    }//GEN-LAST:event_pl2fieldMouseClicked

    private void pl3fieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pl3fieldMouseClicked
       // pl3field.setBackground(new java.awt.Color(202, 95, 249));
        if(pl3field.getText().equals("Enter Player 3 Name")){
            pl3field.setText("");
        }
    }//GEN-LAST:event_pl3fieldMouseClicked

    private void pl4fieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pl4fieldMouseClicked
        //pl4field.setBackground(new java.awt.Color(202, 95, 249));
        if(pl4field.getText().equals("Enter Player 4 Name")){
            pl4field.setText("");
        }
    }//GEN-LAST:event_pl4fieldMouseClicked

    private void pl1fieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pl1fieldFocusLost
       
        if(pl1field.getText().equals("")){
            pl1field.setText("Enter Player 1 Name");
        }
    }//GEN-LAST:event_pl1fieldFocusLost

    private void pl2fieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pl2fieldFocusLost
       
        if(pl2field.getText().equals("")){
            pl2field.setText("Enter Player 2 Name");
        }
    }//GEN-LAST:event_pl2fieldFocusLost

    private void pl3fieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pl3fieldFocusLost
        if(pl3field.getText().equals("")){
            pl3field.setText("Enter Player 3 Name");
        }
    }//GEN-LAST:event_pl3fieldFocusLost

    private void pl4fieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pl4fieldFocusLost
        if(pl4field.getText().equals("")){
            pl4field.setText("Enter Player 4 Name");
        }
    }//GEN-LAST:event_pl4fieldFocusLost

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
       LoadingScreen backframe =new LoadingScreen();
       backframe.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_backActionPerformed

    private void nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextActionPerformed
           
        if(proceedflagcheck()){
            
            player1name=pl1field.getText();
            player2name=pl2field.getText();
            player3name=pl3field.getText();
            player4name=pl4field.getText();
            data.createPlayers(playersnum, player1name, player2name, player3name, player4name);
             
             UNOGUI pge = new UNOGUI(data);
               pge.setVisible(true); 
                    this.setVisible(false);
    }
           
           
    }//GEN-LAST:event_nextActionPerformed
   
  
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
               
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JButton next;
    private javax.swing.JLabel pl1;
    private javax.swing.JTextField pl1field;
    private javax.swing.JLabel pl2;
    private javax.swing.JTextField pl2field;
    private javax.swing.JLabel pl3;
    private javax.swing.JTextField pl3field;
    private javax.swing.JLabel pl4;
    private javax.swing.JTextField pl4field;
    // End of variables declaration//GEN-END:variables
}
