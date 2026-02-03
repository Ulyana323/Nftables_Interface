package ru.selezneva.nftables.View.Dialog;

import ru.selezneva.nftables.Controller.Operations.enums.ParametersCommon;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersSpecial;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersTransportProtocol;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.CommonCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.SpecialCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.TransportCriteriaParameter;
import ru.selezneva.nftables.Model.criteria.criteriaWithParameter.VerdictCriteriaParameter;
import ru.selezneva.nftables.Controller.RuleCreateController;

import javax.swing.*;
import java.awt.*;


public class ConfirmNewRuleDialog extends BaseDialog {

    RuleCreateController controller = RuleCreateController.get();

    private final CommonCriteriaParameter commonCriteriaParameter;
    private final TransportCriteriaParameter transportCriteriaParameter;
    private final SpecialCriteriaParameter specialCriteriaParameter;
    private final VerdictCriteriaParameter verdictCriteriaParameter;

    public boolean next = false;

    private final JButton yes = new JButton("Подтвердить создание");
    private final JButton no = new JButton("Назад");


    public ConfirmNewRuleDialog(JFrame owner, CommonCriteriaParameter commonCriteriaParameter, TransportCriteriaParameter transportCriteriaParameter, SpecialCriteriaParameter specialCriteriaParameter, VerdictCriteriaParameter verdictCriteriaParameter) {
        super("окно подтверждения нового правила", owner);
        this.commonCriteriaParameter = commonCriteriaParameter;
        this.transportCriteriaParameter = transportCriteriaParameter;
        this.specialCriteriaParameter = specialCriteriaParameter;
        this.verdictCriteriaParameter = verdictCriteriaParameter;

        initLayot();
        initListeners();
        setSize(new Dimension(1300, 590));
        setVisible(true);
        setResizable(false);
        pack();
    }



    private void initListeners() {
        no.addActionListener(e->{
            this.dispose();
            next=false;
        });
        yes.addActionListener(e->{
            next=true;
            setVisible(false);
           //controller.addRule();
        });
    }

    private void initLayot(){
        JPanel main = new JPanel();

        main.setLayout(new GridBagLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(no);
        buttonPanel.add(yes);


        main.add(CommonCriteriaResults(),new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 10));

        main.add(TransportCriteriaResults(),new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 10));

        main.add(SpecialCriteriaResults(),new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 10));

        main.add(VerdictCriteriaResults(),new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.BASELINE, GridBagConstraints.HORIZONTAL, new Insets(3, 5, 3, 5), 0, 10));

        main.add(buttonPanel,new GridBagConstraints(0, 2, 2, 1, 1.0, 0.0,
                GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 5, 3, 5), 0, 10));

        this.getContentPane().add(main);
    }

    private JPanel CommonCriteriaResults(){
        JPanel panel= new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.add(new JLabel("Таблица: "+commonCriteriaParameter.getParameterValue(ParametersCommon.TABLE)),new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Цепочка: "+commonCriteriaParameter.getParameterValue(ParametersCommon.CHAIN)),new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("IP отправилтеля: "+commonCriteriaParameter.getParameterValue(ParametersCommon.SOURCE_IP)),new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("IP получателя: "+commonCriteriaParameter.getParameterValue(ParametersCommon.DEST_IP)),new GridBagConstraints(0, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("C интерфейса: "+commonCriteriaParameter.getParameterValue(ParametersCommon.OUT_INTERFACE)),new GridBagConstraints(0, 4, 1, 1
                , 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("На интерфейс: "+commonCriteriaParameter.getParameterValue(ParametersCommon.IN_INTERFACE)),new GridBagConstraints(0, 5, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Фрагменты: "+commonCriteriaParameter.getParameterValue(ParametersCommon.FRAGMENT)),new GridBagConstraints(0, 6, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),"Общие критерии"));

        return panel;
   }

    private JPanel TransportCriteriaResults(){
        JPanel panel= new JPanel();
        panel.setLayout(new GridBagLayout());
//        panel.add(new JLabel("Протоколы: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.T)),new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
//                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Порт источника TCP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_SOURCE_PORT)),new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Порт назначения TCP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_DEST_PORT)),new GridBagConstraints(1, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Порт источника UDP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_SOURCE_PORT)),new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Порт назначения UDP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_DEST_PORT)),new GridBagConstraints(1, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Диапазон портов источника TCP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_MULTUPORT_SP)),new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Диапазон портов назначения TCP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_MULTUPORT_DP)),new GridBagConstraints(1, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Диапазон портов источника UDP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_MULTUPORT_SP)),new GridBagConstraints(0, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Диапазон портов назначения UDP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.UDP_MULTUPORT_DP)),new GridBagConstraints(1, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Флаги TCP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.TCP_FLAGS)),new GridBagConstraints(0, 4, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Тип ICMP: "+transportCriteriaParameter.getParameterValue(ParametersTransportProtocol.ICMP_TYPE)),new GridBagConstraints(0, 5, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),"Критерии транспортных протоколов"));

        return panel;
    }
    private JPanel SpecialCriteriaResults(){
        JPanel panel= new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.add(new JLabel("MAC источника: "+specialCriteriaParameter.getParameterValue(ParametersSpecial.MAC_SOURCE)),new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Состояние соединения: "+specialCriteriaParameter.getParameterValue(ParametersSpecial.STATE)),new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("TTL: "+specialCriteriaParameter.getParameterValue(ParametersSpecial.TTL)),new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),"Дополнительные критерии"));

        return panel;
    }

    private JPanel VerdictCriteriaResults(){
        JPanel panel= new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.add(new JLabel("Действие: "+verdictCriteriaParameter.getParameterValue(ParametersVerdict.TARGET)),new GridBagConstraints(0, 0, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Переход к цепочке: "+verdictCriteriaParameter.getParameterValue(ParametersVerdict.JUMP_TO_CHAIN)),new GridBagConstraints(0, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Префикс лога: "+verdictCriteriaParameter.getParameterValue(ParametersVerdict.LOG_PREFIX)),new GridBagConstraints(0, 2, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.add(new JLabel("Уровень логирования: "+verdictCriteriaParameter.getParameterValue(ParametersVerdict.LOG_LEVEL)),new GridBagConstraints(0, 3, 1, 1, 1.0, 0.0,
                GridBagConstraints.LINE_START, GridBagConstraints.HORIZONTAL, new Insets(3, 1, 3, 1), 0, 10));

        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createRaisedBevelBorder(),"Вердикт"));

        return panel;
    }

}
