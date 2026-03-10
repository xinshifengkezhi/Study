package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.UUID;

public class ChatWindow extends JFrame {
    private final String windowId;
    private final ConversationManager manager;
    private JTextArea chatArea;
    private JTextField inputField;
    private JLabel statusLabel;

    public ChatWindow(String title) {
        this.windowId = UUID.randomUUID().toString();
        this.manager = ConversationManager.getInstance();

        initUI(title);
        loadHistory();
    }

    private void initUI(String title) {
        setTitle(title + " [" + windowId.substring(0, 8) + "]");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(500, 400);

        // 窗口关闭监听
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveAndClose();
            }
        });

        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout());

        // 聊天区域
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // 输入面板
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();

        inputField.addActionListener(e -> sendMessage());

        JButton sendButton = new JButton("发送");
        sendButton.addActionListener(e -> sendMessage());

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        // 状态栏
        statusLabel = new JLabel("就绪");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // 按钮面板
        JPanel buttonPanel = new JPanel();
        JButton clearButton = new JButton("清空");
        clearButton.addActionListener(e -> clearChat());

        JButton saveButton = new JButton("立即保存");
        saveButton.addActionListener(e -> {
            manager.saveConversation(windowId);
            statusLabel.setText("已保存 - " + java.time.LocalTime.now());
        });

        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);

        // 布局
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(inputPanel, BorderLayout.NORTH);
        southPanel.add(buttonPanel, BorderLayout.CENTER);
        southPanel.add(statusLabel, BorderLayout.SOUTH);

        mainPanel.add(southPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // 键盘快捷键
        setupKeyBindings();
    }

    private void sendMessage() {
        String text = inputField.getText().trim();
        if (!text.isEmpty()) {
            Message message = new Message(text, "用户", windowId);
            manager.addMessage(windowId, message);
            appendToChat(message.toString());
            inputField.setText("");
            statusLabel.setText("消息已发送");
        }
    }

    private void appendToChat(String text) {
        chatArea.append(text + "\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    private void clearChat() {
        int option = JOptionPane.showConfirmDialog(this,
                "确定要清空当前对话吗？", "确认",
                JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            chatArea.setText("");
            manager.getConversation(windowId).clear();
        }
    }

    private void loadHistory() {
        java.util.List<Message> history = manager.getConversation(windowId);
        if (!history.isEmpty()) {
            chatArea.append("=== 历史记录 ===\n");
            for (Message msg : history) {
                chatArea.append(msg.toString() + "\n");
            }
            chatArea.append("================\n\n");
        }
    }

    private void saveAndClose() {
        manager.saveConversation(windowId);
        dispose();

        // 如果所有窗口都关闭，关闭管理器
        if (Window.getWindows().length == 0) {
            manager.shutdown();
        }
    }

    private void setupKeyBindings() {
        InputMap inputMap = getRootPane().getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();

        // Ctrl+S 保存
        inputMap.put(KeyStroke.getKeyStroke("control S"), "save");
        actionMap.put("save", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                manager.saveConversation(windowId);
                statusLabel.setText("手动保存完成");
            }
        });

        // Ctrl+N 新窗口（在主程序中处理）
        inputMap.put(KeyStroke.getKeyStroke("control N"), "newWindow");
    }

    public String getWindowId() {
        return windowId;
    }
}