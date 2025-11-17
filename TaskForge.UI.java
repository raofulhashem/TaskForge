import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TaskForgeUI extends javax.swing.JFrame {

    ArrayList<Task> tasks = new ArrayList<>();

    public TaskForgeUI() {
        initComponents();
    }

    // ----------------------- OOP CLASSES -----------------------

    class Task {
        private String title;
        private String description;
        private boolean completed;

        public Task(String title, String description) {
            this.title = title;
            this.description = description;
            this.completed = false;
        }

        public void complete() {
            this.completed = true;
        }

        public String toString() {
            return "Title: " + title +
                    "\nDescription: " + description +
                    "\nStatus: " + (completed ? "Completed" : "Pending") + "\n";
        }
    }

    // ----------------------- GUI CODE --------------------------

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        txtDesc = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnShow = new javax.swing.JButton();
        btnComplete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("TaskForge – Personal Productivity Manager");
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16));

        jLabel2.setText("Task Title:");
        jLabel3.setText("Description:");

        btnAdd.setText("Add Task");
        btnAdd.addActionListener(evt -> addTask());

        btnShow.setText("Show Tasks");
        btnShow.addActionListener(evt -> showTasks());

        btnComplete.setText("Complete Task");
        btnComplete.addActionListener(evt -> completeTask());

        txtArea.setColumns(20);
        txtArea.setRows(5);
        jScrollPane1.setViewportView(txtArea);

        // ---- Layout Code ----
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane1)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addComponent(jLabel3)
                                                        .addComponent(jLabel2))
                                                .addGap(18, 18, 18)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(txtTitle)
                                                        .addComponent(txtDesc, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(btnShow, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(btnComplete, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jLabel1)
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnAdd))
                                .addGap(15, 15, 15)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(txtDesc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnShow))
                                .addGap(15, 15, 15)
                                .addComponent(btnComplete)
                                .addGap(20, 20, 20)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>

    // ----------------------- BUTTON FUNCTIONS -----------------------

    private void addTask() {
        String title = txtTitle.getText();
        String desc = txtDesc.getText();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a title!");
            return;
        }

        tasks.add(new Task(title, desc));
        JOptionPane.showMessageDialog(this, "Task Added Successfully!");
        txtTitle.setText("");
        txtDesc.setText("");
    }

    private void showTasks() {
        txtArea.setText("");

        if (tasks.isEmpty()) {
            txtArea.setText("No tasks found.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            txtArea.append("Task #" + i + "\n");
            txtArea.append(tasks.get(i).toString());
            txtArea.append("----------------------\n");
        }
    }

    private void completeTask() {
        String input = JOptionPane.showInputDialog("Enter task number:");

        try {
            int index = Integer.parseInt(input);
            tasks.get(index).complete();
            JOptionPane.showMessageDialog(this, "Task marked as completed!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid task number!");
        }
    }

    // ----------------------- MAIN FUNCTION -----------------------
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TaskForgeUI().setVisible(true));
    }

    // Variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnShow;
    private javax.swing.JButton btnComplete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtArea;
    private javax.swing.JTextField txtDesc;
    private javax.swing.JTextField txtTitle;
}
