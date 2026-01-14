import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SimpleCPUScheduler extends JFrame {
    
    JTextField pidField, burstField;
    JTextArea outputArea;
    ArrayList<Process> processes = new ArrayList<>();
    
    class Process {
        String pid;
        int burst;
        int waiting = 0;
        int turnaround = 0;
        
        Process(String p, int b) {
            pid = p;
            burst = b;
        }
    }
    
    public SimpleCPUScheduler() {
        setTitle("CPU Scheduler");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Process ID:"));
        pidField = new JTextField(10);
        inputPanel.add(pidField);
        
        inputPanel.add(new JLabel("Burst Time:"));
        burstField = new JTextField(10);
        inputPanel.add(burstField);
        
        JButton addBtn = new JButton("Add Process");
        addBtn.addActionListener(e -> addProcess());
        inputPanel.add(addBtn);
        
        add(inputPanel, BorderLayout.NORTH);
        
        // Output area
        outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        
        // Button panel
        JPanel btnPanel = new JPanel();
        JButton fcfsBtn = new JButton("FCFS");
        fcfsBtn.addActionListener(e -> runFCFS());
        btnPanel.add(fcfsBtn);
        
        JButton sjfBtn = new JButton("SJF");
        sjfBtn.addActionListener(e -> runSJF());
        btnPanel.add(sjfBtn);
        
        JButton clearBtn = new JButton("Clear");
        clearBtn.addActionListener(e -> clear());
        btnPanel.add(clearBtn);
        
        add(btnPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    void addProcess() {
        try {
            String pid = pidField.getText().trim();
            int burst = Integer.parseInt(burstField.getText().trim());
            
            if (pid.isEmpty() || burst <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
                return;
            }
            
            processes.add(new Process(pid, burst));
            outputArea.append("Added: " + pid + " (Burst: " + burst + ")\n");
            
            pidField.setText("");
            burstField.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    void runFCFS() {
        if (processes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No processes!");
            return;
        }
        
        outputArea.append("\n=== FCFS Scheduling ===\n");
        int time = 0;
        double totalWT = 0, totalTAT = 0;
        
        for (Process p : processes) {
            p.waiting = time;
            p.turnaround = p.waiting + p.burst;
            time += p.burst;
            totalWT += p.waiting;
            totalTAT += p.turnaround;
            
            outputArea.append(String.format("%s | WT:%d | TAT:%d\n", 
                p.pid, p.waiting, p.turnaround));
        }
        
        outputArea.append(String.format("\nAvg WT: %.2f\n", totalWT / processes.size()));
        outputArea.append(String.format("Avg TAT: %.2f\n\n", totalTAT / processes.size()));
    }
    
    void runSJF() {
        if (processes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No processes!");
            return;
        }
        
        outputArea.append("\n=== SJF Scheduling ===\n");
        
        // Sort by burst time
        ArrayList<Process> sorted = new ArrayList<>(processes);
        sorted.sort((a, b) -> a.burst - b.burst);
        
        int time = 0;
        double totalWT = 0, totalTAT = 0;
        
        for (Process p : sorted) {
            p.waiting = time;
            p.turnaround = p.waiting + p.burst;
            time += p.burst;
            totalWT += p.waiting;
            totalTAT += p.turnaround;
            
            outputArea.append(String.format("%s | WT:%d | TAT:%d\n", 
                p.pid, p.waiting, p.turnaround));
        }
        
        outputArea.append(String.format("\nAvg WT: %.2f\n", totalWT / sorted.size()));
        outputArea.append(String.format("Avg TAT: %.2f\n\n", totalTAT / sorted.size()));
    }
    
    void clear() {
        processes.clear();
        outputArea.setText("");
    }
    
    public static void main(String[] args) {
        new SimpleCPUScheduler();
    }
}