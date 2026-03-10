package ru.selezneva.nftables.View.Panel.AuthPanel;

import ru.selezneva.nftables.Controller.Operations.auth.Authorization;
import ru.selezneva.nftables.Controller.Operations.auth.AuthorizeOperation;
import ru.selezneva.nftables.View.Design.DesignComponentsFactory;
import ru.selezneva.nftables.View.Design.enums.ButtonTypes;
import ru.selezneva.nftables.View.Design.enums.Colors;
import ru.selezneva.nftables.View.Design.enums.Fonts;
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
    private JPasswordField passwordField = new JPasswordField(17);
    private JButton exitButton = DesignComponentsFactory.createDesignedButton("выйти".toUpperCase(), ButtonTypes.EXIT);
    private JButton enterButton = DesignComponentsFactory.createDesignedButton("войти".toUpperCase(), ButtonTypes.ENTER);

    public AuthorizationPanel() {
        initUI();
        initListeners();
    }

    private void initUI() {

        setBackground(Colors.DIALOG_BACKGROUND.getColor());

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(40, 40, 40, 40));
        mainPanel.setBackground(Colors.DIALOG_BACKGROUND.getColor());

        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBorder(BorderFactory.createLoweredBevelBorder());
        mainContainer.setBackground(Colors.FIELD_FOR_INPUT.getColor());


        JPanel formPanel = createFormPanel();

        JPanel headerPanel = createHeaderPanel();

        mainContainer.add(headerPanel, BorderLayout.NORTH);
        mainContainer.add(formPanel, BorderLayout.CENTER);

        mainPanel.add(mainContainer,BorderLayout.CENTER);

        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        headerPanel.setBorder(new EmptyBorder(20, 10, 30, 10));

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
        formPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        formPanel.setBorder(new EmptyBorder(0, 10, 20, 10));


        JPanel passwordPanel = new JPanel(new GridBagLayout());
        passwordPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        passwordLabel.setForeground(new Color(52, 73, 94));

        passwordPanel.add(passwordLabel, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 0, 0));

        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        passwordField.setBackground(Color.LIGHT_GRAY);
        passwordField.setBorder(BorderFactory.createLoweredBevelBorder());
        passwordField.setEchoChar('•');

        passwordPanel.add(passwordField, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(3, 1, 3, 1), 130, 0));


        JPanel buttonPanel = createButtonPanel();

        formPanel.add(passwordPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(buttonPanel);

        return formPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        buttonPanel.setBorder(new EmptyBorder(10, 0, 0, 0));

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
                Authorization authorization = new AuthorizeOperation();
                authorization.doAuth(root);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println("Авторизация c паролем: " + StringUtill.parseFromPasswordTextField(passwordField.getPassword()));
        });
    }
}
