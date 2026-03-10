package org.example;// MainApplication.java

import javax.swing.*;

public class MainApp {
    private static int windowCount = 0;

    public static void main(String[] args) {
        // 使用SwingUtilities确保线程安全
        SwingUtilities.invokeLater(() -> {
            // 设置外观
            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // 创建主控制窗口
            createControlWindow();

            // 默认创建一个聊天窗口
            createChatWindow();
        });
    }

    private static void createControlWindow() {
        JFrame controlFrame = new JFrame("聊天控制中心");
        controlFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        controlFrame.setSize(300, 200);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JButton newWindowBtn = new JButton("新建聊天窗口");
        newWindowBtn.addActionListener(e -> createChatWindow());

        JButton exitAllBtn = new JButton("退出所有窗口");
        exitAllBtn.addActionListener(e -> {
            ConversationManager.getInstance().shutdown();
            System.exit(0);
        });

        JLabel infoLabel = new JLabel("数据保存位置: " +
                 "D:/gongcheng/chatBox/src/main/resources/local-chat");

        panel.add(newWindowBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(exitAllBtn);
        panel.add(Box.createVerticalStrut(20));
        panel.add(infoLabel);

        controlFrame.add(panel);
        controlFrame.setLocation(100, 100);
        controlFrame.setVisible(true);
    }

    private static void createChatWindow() {
        windowCount++;
        ChatWindow window = new ChatWindow("聊天窗口 " + windowCount);
        window.setLocation(200 + windowCount * 30, 100 + windowCount * 30);
        window.setVisible(true);
    }
}