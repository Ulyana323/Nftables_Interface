package ru.selezneva.iptables.View.Dialog;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import lombok.Getter;
import lombok.Setter;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.iptables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.iptables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.iptables.View.Design.DesignComponentsFactory;
import ru.selezneva.iptables.View.Design.enums.ButtonTypes;
import ru.selezneva.iptables.View.Design.enums.Colors;

/**
 * Диалог с выводом настроенных значений для подтверждения операции создания правила
 */
public class ConfirmNewRuleDialog extends BaseDialog {
    private boolean next = false;
    private final CommonCriteriaParameter commonCriteriaParameter;
    private final TransportCriteriaParameter transportCriteriaParameter;
    private final SpecialCriteriaParameter specialCriteriaParameter;
    private final VerdictCriteriaParameter verdictCriteriaParameter;

    private JPanel common;
    private JPanel transport;
    private JPanel special;
    private JPanel verdict;

    private final JButton yes = DesignComponentsFactory.createDesignedButton("Подтвердить", ButtonTypes.ENTER);
    private final JButton no = DesignComponentsFactory.createDesignedButton("Назад", ButtonTypes.EXIT);


    /**
     * Конструктор
     *
     * @param owner                      окно
     * @param commonCriteriaParameter    общие критерии
     * @param transportCriteriaParameter транспортные критерии
     * @param specialCriteriaParameter   специальные критерии
     * @param verdictCriteriaParameter   критерии действия
     */
    public ConfirmNewRuleDialog(final JFrame owner, final CommonCriteriaParameter commonCriteriaParameter,
                                final TransportCriteriaParameter transportCriteriaParameter,
                                final SpecialCriteriaParameter specialCriteriaParameter,
                                final VerdictCriteriaParameter verdictCriteriaParameter) {
        super("Oкно подтверждения нового правила", owner);
        this.commonCriteriaParameter = commonCriteriaParameter;
        this.transportCriteriaParameter = transportCriteriaParameter;
        this.specialCriteriaParameter = specialCriteriaParameter;
        this.verdictCriteriaParameter = verdictCriteriaParameter;

        initLayot();
        initListeners();
        setSize(new Dimension(1300, 600));
        setVisible(true);
        setResizable(false);
        pack();
    }

    /**
     * следующее
     * @return next
     */
    public boolean isNext()
    {
        return next;
    }

    private void initListeners() {
        no.addActionListener(e -> {
            this.dispose();
            next = false;
        });
        yes.addActionListener(e -> {
            next = true;
            setVisible(false);
        });

    }

    private void initLayot() {
        JPanel main = new JPanel();

        main.setLayout(new GridBagLayout());
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.add(no);
        buttonPanel.add(yes);

        JPanel left = new JPanel();
        JPanel right = new JPanel(new FlowLayout(FlowLayout.LEADING));

        left.add(commonCriteriaResults());
        left.add(specialCriteriaResults());

        right.add(transportCriteriaResults());
        right.add(verdictCriteriaResults());


        main.add(commonCriteriaResults(), new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 0));

        main.add(transportCriteriaResults(), new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 0, 5), 0, 32));

        main.add(specialCriteriaResults(), new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 0, 5), 0, 33));

        main.add(verdictCriteriaResults(), new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(0, 5, 3, 5), 0, 0));

        main.add(buttonPanel, new GridBagConstraints(0, 2, 3, 1, 1.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 5, 3, 5), 0, 0));


        this.getContentPane().add(main);
        main.setBackground(Colors.FIELD_FOR_INPUT.getColor());
    }

    private JPanel commonCriteriaResults() {
        common = new JPanel();
        common.setLayout(new GridBagLayout());
        common.setBackground(Colors.FIELD_FOR_INPUT.getColor());

        common.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),
                "<html><strong>Общие критерии</strong>"));
        common.add(new JLabel("Таблица: " + commonCriteriaParameter.getParameterValue(ParametersCommon.TABLE)),
                new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));

        common.add(new JLabel("Цепочка: " + commonCriteriaParameter.getParameterValue(ParametersCommon.CHAIN)),
                new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));

        common.add(new JLabel("IP отправителя: " + commonCriteriaParameter.getParameterValue(ParametersCommon.SOURCE_IP)),
                new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));

        common.add(new JLabel("IP получателя: " + commonCriteriaParameter.getParameterValue(ParametersCommon.DEST_IP)),
                new GridBagConstraints(0, 3, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));

        common.add(new JLabel("C интерфейса: " + commonCriteriaParameter.getParameterValue(ParametersCommon.OUT_INTERFACE)),
                new GridBagConstraints(0, 4, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));

        common.add(new JLabel("На интерфейс: " + commonCriteriaParameter.getParameterValue(ParametersCommon.IN_INTERFACE)),
                new GridBagConstraints(0, 5, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));

        common.add(new JLabel("Фрагменты: " + commonCriteriaParameter.getParameterValue(ParametersCommon.FRAGMENT)),
                new GridBagConstraints(0, 6, 1, 1, 1.0, 0.0,
                        GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));


        return common;
    }

    private JPanel transportCriteriaResults() {
        transport = new JPanel();
        transport.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        transport.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),
                "<html><strong>Критерии транспортных протоколов</strong>"));
        transport.setLayout(new GridBagLayout());

        transport.add(new JLabel("Порт источника TCP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_SOURCE_PORT)),
                new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Порт назначения TCP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_DEST_PORT)),
                new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Порт источника UDP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_SOURCE_PORT)),
                new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Порт назначения UDP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_DEST_PORT)),
                new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Диапазон портов источника TCP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_MULTUPORT_SP)),
                new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Диапазон портов назначения TCP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_MULTUPORT_DP)),
                new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Диапазон портов источника UDP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_MULTUPORT_SP)),
                new GridBagConstraints(0, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Диапазон портов назначения UDP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_MULTUPORT_DP)),
                new GridBagConstraints(1, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Флаги TCP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_FLAGS)),
                new GridBagConstraints(0, 4, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        transport.add(new JLabel("Тип ICMP: "
                + transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.ICMP_TYPE)),
                new GridBagConstraints(0, 5, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));


        return transport;
    }

    private JPanel specialCriteriaResults() {
        special = new JPanel();
        special.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        special.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),
                "<html><strong>Дополнительные критерии</strong>"));
        special.setLayout(new GridBagLayout());
        special.add(new JLabel("MAC источника: "
                        + specialCriteriaParameter.getParameterValue(ParametersSpecial.MAC_SOURCE)),
                new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        special.add(new JLabel("Состояние соединения: "
                        + specialCriteriaParameter.getParameterValue(ParametersSpecial.STATE)),
                new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));

        special.add(new JLabel("TTL: "
                        + specialCriteriaParameter.getParameterValue(ParametersSpecial.TTL)),
                new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                new Insets(3, 1, 3, 1), 0, 10));


        return special;
    }

    private JPanel verdictCriteriaResults() {
        verdict = new JPanel();
        verdict.setBackground(Colors.FIELD_FOR_INPUT.getColor());
        verdict.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedSoftBevelBorder(), "<html><strong>Вердикт</strong>"));
        verdict.setLayout(new GridBagLayout());

        verdict.add(new JLabel("Действие: "
                + verdictCriteriaParameter.getParameterValue(ParametersVerdict.TARGET)),
                new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        verdict.add(new JLabel("Переход к цепочке: "
                + verdictCriteriaParameter.getParameterValue(ParametersVerdict.JUMP_TO_CHAIN)),
                new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        verdict.add(new JLabel("Префикс лога: "
                + verdictCriteriaParameter.getParameterValue(ParametersVerdict.LOG_PREFIX)),
                new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        verdict.add(new JLabel("Уровень логирования: "
                + verdictCriteriaParameter.getParameterValue(ParametersVerdict.LOG_LEVEL)),
                new GridBagConstraints(0, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL,
                        new Insets(3, 1, 3, 1), 0, 10));


        return verdict;
    }

    private void addPanelBorderListener(final JPanel panel, final String title) {
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(final MouseEvent e) {
                super.mouseEntered(e);
                panel.setBorder((BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(), title)));
            }

            @Override
            public void mouseExited(final MouseEvent e) {
                super.mouseExited(e);
                panel.setBorder((BorderFactory.createTitledBorder(BorderFactory.createLoweredBevelBorder(), title)));
            }
        });
    }
}
