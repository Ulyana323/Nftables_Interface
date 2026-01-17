package ru.selezneva.nftables.View.Panel.AuthPanel;

import ru.selezneva.nftables.Controller.Auth.AuthorizeService;
import ru.selezneva.nftables.Design.DesignComponentsFactory;
import ru.selezneva.nftables.Enums.Colors;
import ru.selezneva.nftables.Enums.Fonts;
import ru.selezneva.nftables.Model.Root;
import ru.selezneva.nftables.View.Panel.BasePanel;
import ru.selezneva.nftables.View.utill.StringUtill;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

public class AuthorizationPanel extends BasePanel {

    private JLabel titleLabel = new JLabel("АВТОРИЗАЦИЯ");
    private JLabel subtitleLabel = new JLabel("Введите пароль администратора");
    private JLabel passwordLabel = new JLabel("Пароль:");
    private JPasswordField passwordField = new JPasswordField(20);
    private JButton exitButton = new JButton("ВЫЙТИ");
  //  private JButton enterButton = new JButton("ВОЙТИ");
  private JButton enterButton = DesignComponentsFactory.createDesignedButton("войти");

    public AuthorizationPanel() {
        initUI();
        initListeners();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245));

        // Контейнер с отступами
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(new Color(245, 245, 245));
        mainContainer.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Панель формы
        JPanel formPanel = createFormPanel();

        // Заголовок
        JPanel headerPanel = createHeaderPanel();

        mainContainer.add(headerPanel, BorderLayout.NORTH);
        mainContainer.add(formPanel, BorderLayout.CENTER);

        add(mainContainer, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(245, 245, 245));
        headerPanel.setBorder(new EmptyBorder(0, 0, 30, 0));

        titleLabel.setFont(Fonts.H1_LABEL.getFont());
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(0, 0, 10, 0));

        subtitleLabel.setForeground(Color.GRAY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);

        return headerPanel;
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        JPanel passwordPanel = new JPanel(new GridBagLayout());
        passwordPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        passwordLabel.setForeground(new Color(52, 73, 94));
        passwordLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        passwordPanel.add(passwordLabel, gbc);

        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        passwordField.setBackground(new Color(250, 250, 250));
        passwordField.setEchoChar('•');

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        gbc.ipadx = 150;
        passwordPanel.add(passwordField, gbc);

        JPanel buttonPanel = createButtonPanel();

        formPanel.add(passwordPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(buttonPanel);

        return formPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(10, 0, 0, 0));

        exitButton.setForeground(new Color(178, 34, 34));
        exitButton.setBackground(Color.WHITE);
        exitButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(178, 34, 34), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        exitButton.setFocusPainted(false);
        exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

//        enterButton.setForeground(Color.WHITE);
//        enterButton.setBackground(Colors.ACCEPT_BUTTON_NOT_PRESSED.getColor());
//        enterButton.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
//        enterButton.setFocusPainted(false);
//        enterButton.setCursor(new Cursor(Cursor.HAND_CURSOR));


        buttonPanel.add(exitButton);
        buttonPanel.add(enterButton);

        return buttonPanel;
    }

    public void initListeners() {
        exitButton.addActionListener(e -> System.exit(0));
        enterButton.addActionListener(e -> {
            Root root = Root.get();
            root.setPassword(StringUtill.parseFromPasswordTextField(passwordField.getPassword()));
            try {
                AuthorizeService.Auth(root);
            } catch (IOException | InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println("Авторизация c паролем: " + StringUtill.parseFromPasswordTextField(passwordField.getPassword()));
        });
        exitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exitButton.setBackground(Colors.EXTI_BUTTON_PRESSED.getColor());
                exitButton.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                exitButton.setBackground(Color.WHITE);
                exitButton.setForeground(Colors.EXTI_BUTTON_NOT_PRESSED.getColor());
            }
        });
//        enterButton.addMouseListener(new java.awt.event.MouseAdapter() {
//            public void mouseEntered(java.awt.event.MouseEvent evt) {
//                enterButton.setBackground(Colors.ACCEPT_BUTTON_PRESSED.getColor());
//            }
//
//            public void mouseExited(java.awt.event.MouseEvent evt) {
//                enterButton.setBackground(Colors.ACCEPT_BUTTON_NOT_PRESSED.getColor());
//            }
//        });
//        enterButton.getModel().addChangeListener(e -> {
//            if (enterButton.getModel().isPressed()) {
//                enterButton.setBackground(new Color(39, 174, 96));
//            }
//        });
    }
}
