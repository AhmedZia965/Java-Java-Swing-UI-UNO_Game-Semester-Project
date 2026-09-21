
package dsa_semesterproject1;

import static dsa_semesterproject1.ThemeManager.applyTheme;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Window;
import javax.swing.SwingUtilities;

 


public class Themes extends javax.swing.JFrame {
private MainPage main;
 
    public Themes() {
    initComponents();
    //this.main = mainPage;
    purplebutton.putClientProperty(
        "FlatLaf.style",
        "arc:999; hoverBackground:#CA5FF9; hoverForeground:#160025"
    );

    greenbutton.putClientProperty(
        "FlatLaf.style",
    "arc:999; hoverBackground:#0B6E4F; hoverForeground:#041712"
    );

    redbutton.putClientProperty(
        "FlatLaf.style",
        "arc:999; hoverBackground:#DC143C; hoverForeground:#1A060A"
    );

    cyanbutton.putClientProperty(
        "FlatLaf.style",
    "arc:999; hoverBackground:#38BDF8; hoverForeground:#0B1120"
    );

    blackbutton.putClientProperty(
        "FlatLaf.style",
        "arc:999; hoverBackground:#FFFFFF; hoverForeground:#000000"
    );
        setResizable(false);
        //initComponents();
        purplebutton.setFocusable(false);
        redbutton.setFocusable(false);
        blackbutton.setFocusable(false);
        cyanbutton.setFocusable(false);
        greenbutton.setFocusable(false);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        purplebutton = new javax.swing.JButton();
        cyanbutton = new javax.swing.JButton();
        greenbutton = new javax.swing.JButton();
        blackbutton = new javax.swing.JButton();
        redbutton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setPreferredSize(new java.awt.Dimension(635, 430));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel1.setText("Choose Theme ");

        purplebutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        purplebutton.setText("Purple");
        purplebutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                purplebuttonActionPerformed(evt);
            }
        });

        cyanbutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        cyanbutton.setText("Cyan");
        cyanbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cyanbuttonActionPerformed(evt);
            }
        });

        greenbutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        greenbutton.setText("Green");
        greenbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                greenbuttonActionPerformed(evt);
            }
        });

        blackbutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        blackbutton.setText("Black");
        blackbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                blackbuttonActionPerformed(evt);
            }
        });

        redbutton.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        redbutton.setText("Red");
        redbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                redbuttonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(redbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(252, 252, 252)
                        .addComponent(cyanbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(258, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(250, 250, 250))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(blackbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(144, 144, 144))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(greenbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(22, 22, 22))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(purplebutton, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(purplebutton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(redbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cyanbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(blackbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(greenbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void purplebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_purplebuttonActionPerformed
        applyTheme(new Color(202,95,249),new Color(2,0,37));
        MainPage mp=new MainPage();
        mp.setVisible(true);
        //main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_purplebuttonActionPerformed

    private void redbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_redbuttonActionPerformed
           applyTheme(
    new Color(220,20,60),   // #DC143C
    new Color(26,6,10)      // #1A060A
);
           MainPage mp=new MainPage();
        mp.setVisible(true);
        //main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_redbuttonActionPerformed

    private void cyanbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cyanbuttonActionPerformed
        applyTheme(new Color(56,189,248), new Color(11,17,32));
       MainPage mp=new MainPage();
        mp.setVisible(true);
        //main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_cyanbuttonActionPerformed

    private void blackbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_blackbuttonActionPerformed
        applyTheme(new Color(255,255,255),new Color(0,0,0));
       MainPage mp=new MainPage();
        mp.setVisible(true);
        //main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_blackbuttonActionPerformed

    private void greenbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_greenbuttonActionPerformed
        applyTheme(new Color(11,110,79), new Color(4,23,18));
       MainPage mp=new MainPage();
        mp.setVisible(true);
        //main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_greenbuttonActionPerformed

    

    public static void main(String args[]) {
       

    
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new Themes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton blackbutton;
    private javax.swing.JButton cyanbutton;
    private javax.swing.JButton greenbutton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JButton purplebutton;
    private javax.swing.JButton redbutton;
    // End of variables declaration//GEN-END:variables
}
