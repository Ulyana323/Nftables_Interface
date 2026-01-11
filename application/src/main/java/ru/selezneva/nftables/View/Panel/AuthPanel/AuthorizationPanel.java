package ru.selezneva.nftables.View.Panel.AuthPanel;

import ru.selezneva.nftables.Controller.Auth.AuthorizeService;
import ru.selezneva.nftables.Model.Root;
import ru.selezneva.nftables.View.utill.StringUtill;
import ru.selezneva.nftables.View.Panel.BasePanel;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class AuthorizationPanel extends BasePanel {

    JLabel jLabel = new JLabel("Введите пароль для sudo");
  //  JTextField username = new JTextField(15);
    JPasswordField password = new JPasswordField(15);
    JButton exit = new JButton("выйти");
    JButton enter = new JButton("войти");
    public AuthorizationPanel() {
        setLayout(new BorderLayout());
        JPanel formPanel = new JPanel(new GridBagLayout());
        JPanel centerContainer = new JPanel(new GridBagLayout());

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(10, 10, 10, 10);
        formGbc.fill = GridBagConstraints.HORIZONTAL;

        // Заголовок
        jLabel.setFont(new Font("Arial", Font.BOLD, 14));
        jLabel.setHorizontalAlignment(SwingConstants.CENTER);
        formGbc.gridx = 0;
        formGbc.gridy = 0;
        formGbc.gridwidth = 2;
        formGbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(jLabel, formGbc);

        // Username
//        formGbc.gridx = 0;
//        formGbc.gridy = 1;
//        formGbc.gridwidth = 1;
//        formGbc.anchor = GridBagConstraints.LINE_END;
//        formPanel.add(new JLabel("Имя пользователя:"), formGbc);
//
//        formGbc.gridx = 1;
//        formGbc.gridy = 1;
//        formGbc.anchor = GridBagConstraints.LINE_START;
//        username.setPreferredSize(new Dimension(150, 25));
//        formPanel.add(username, formGbc);

        // Password
        formGbc.gridx = 0;
        formGbc.gridy = 2;
        formGbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(new JLabel("Пароль:"), formGbc);

        formGbc.gridx = 1;
        formGbc.gridy = 2;
        formGbc.anchor = GridBagConstraints.LINE_START;
        password.setPreferredSize(new Dimension(150, 25));
        formPanel.add(password, formGbc);

        // Кнопки
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.add(exit);
        buttonPanel.add(enter);

        formGbc.gridx = 0;
        formGbc.gridy = 3;
        formGbc.gridwidth = 2;
        formGbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, formGbc);

        // рамку для формы
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEtchedBorder()
        ));
//чтобы было видно рамку
        centerContainer.add(formPanel);
        add(centerContainer, BorderLayout.CENTER);
        initListeners();

    }
    public void initListeners(){
        exit.addActionListener(e -> System.exit(0));
        enter.addActionListener(e -> {
            Root root = Root.get();
            root.setPassword(StringUtill.parseFromPasswordTextField(password.getPassword()));
            try {
                AuthorizeService.Auth(root);
            } catch (IOException | InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println("Авторизация c паролем: " + StringUtill.parseFromPasswordTextField(password.getPassword()));
        });
    }
}
