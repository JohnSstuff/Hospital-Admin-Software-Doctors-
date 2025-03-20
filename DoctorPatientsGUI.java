//gt314

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class DoctorPatientsGUI extends JFrame {
    private JPanel pTable;
    private DefaultTableModel tModel;
    private DBManger dbManager;
    private String doctorId;

    public DoctorPatientsGUI(String dbManager, String doctorId) {
     this.dbManager = dbManager;
     this.doctorId = doctorId;

     setTitle("View My Patients");
     setSize(800, 600);
     setLayout(new BorderLayout());
     setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

     JLabel pageLabel = new JLabel("My Patients", SwingConstants.CENTER);
     add(pageLabel, BorderLayout.NORTH);

     // Table headers
        String[] headers = {"Patient ID", "Full Name", "Date of Birth", "Medical History"};

        List<String[]> data = dbManager.getDoctorPatients(doctorId);
        String[][] tData = data.toArray(new String[0][]);

        tModel = new DefaultTableModel(tData, headers);
        pTable = new JPanel(tModel);
        JScrollPane scrollPane = new JScrollPane(pTable);
        add(scrollPane, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        JPanel backPanel = new JPanel();
        backPanel.add(backButton);
        add(backPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}