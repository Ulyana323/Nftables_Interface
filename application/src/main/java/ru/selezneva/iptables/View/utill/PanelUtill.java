package ru.selezneva.iptables.View.utill;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JToggleButton;


import java.util.List;
import java.util.Objects;

/**
 * Утилитный класс для считывания информации с компонентов панелей.
 */
public final class PanelUtill {
    private PanelUtill() {

    }

    /**
     * Подписать компоненты на события переключения чекбокса.
     *
     * @param parent чекбокс
     * @param children компоненты
     */
    public static void initCheckBoxListener(final JCheckBox parent, final List<? extends JComponent> children) {
        for (JComponent j : children) {
            j.setEnabled(parent.isSelected());
        }
        parent.addItemListener(e -> {
            for (JComponent j : children) {
                j.setEnabled(parent.isSelected());
            }
        });
    }

    /**
     * Получить значения вердикта с кнопок.
     *
     * @param childs кнопки.
     * @return название вердикта или вердикт по умолчанию
     */
    public static String getTargetFromRadioButtons(final List<JRadioButton> childs) {
        for (JRadioButton j : childs) {
            if (j.isSelected()) {
                return j.getText().toUpperCase();
            }
        }
        return " -j ACCEPT";
    }

    /**
     * Получить значения состояний.
     *
     * @param parent  чекбокс условия используется ли сам параметр состояния
     * @param buttons кнопки со значениями состояний
     * @return значение параметра состояния или "не установлен", если флаг не установлен
     */
    public static String getStatesFromToggleButtons(final JCheckBox parent, final JToggleButton... buttons) {
        StringBuilder str = new StringBuilder();
        if (parent.isSelected()) {
            for (JToggleButton button : buttons) {
                if (button.isSelected()) {
                    str.append(button.getText()).append(",");
                }
            }
            return str.substring(0, str.length() - 1);
        }
        return "не установлено";
    }

    /**
     * Подписать компоненты на реагирование отображением при изменении состояния кнопки.
     *
     * @param parent кнопка
     * @param childs компоненты
     */
    public static void initRadioButtonlistener(final JRadioButton parent, final List<? extends JComponent> childs) {
        for (JComponent j : childs) {
            j.setEnabled(parent.isSelected());
        }
        parent.addItemListener(e -> {
            for (JComponent j : childs) {
                j.setEnabled(parent.isSelected());
            }
        });
    }

    /**
     * Получить значение параметра c текстового поля, в зависимости от состояния чекбокса.
     *
     * @param checkBox  флаг
     * @param component поле со значением
     * @return или "не установлен", если флаг не установлен
     */
    public static String getSelectedCriteriaFieldValue(final JCheckBox checkBox, final JTextField component) {
        if (checkBox.isSelected()) {
            return component.getText();
        }
        return "не установлен";
    }

    /**
     * Получить диапазон портов со спиннеров.
     *
     * @param checkBox флаг использования параметра правила
     * @param start    спиннер с начальным портом диапазона
     * @param end      спиннер с конечным портом диапазона
     * @return отформатированный диапазон портов или "не установлен", если флаг не установлен
     */
    public static String getSelectedCriteriaRangePort(final JCheckBox checkBox, final JSpinner start, final JSpinner end) {
        StringBuilder range = new StringBuilder();
        if (checkBox.isSelected()) {
            range.append(start.getValue().toString()).append(":").append(end.getValue().toString());
            return range.toString();
        } else {
            return "не установлен";
        }
    }

    /**
     * Получить значения порта со спиннера.
     *
     * @param checkBox флаг использования значения.
     * @param port     порт.
     * @return значение параметра или "не установлен", если флаг не установлен
     */
    public static String getSelectedCriteriaNumberFromSpinner(final JCheckBox checkBox, final JSpinner port) {
        if (checkBox.isSelected()) {
            return port.getValue().toString();
        } else {
            return "не установлен";
        }
    }

    /**
     * Получить значение любого параметра с комбокса.
     *
     * @param checkBox  флаг используется ли параметр
     * @param component компонент с введенным пользователем параметром
     * @return начение параметра или "не установлен", если флаг не установлен
     */
    public static Object getSelectedCriteriaComboBoxValue(final JCheckBox checkBox, final JComboBox<String> component) {
        if (checkBox.isSelected()) {
            return Objects.requireNonNull(component.getSelectedItem()).toString();
        }
        return "не установлен";
    }

    /**
     * Получить значения для параметра TCP флагов.
     *
     * @param parent флаг
     * @param flags  набор предлагаемый флагов
     * @return значение параметра или "не установлен", если флаг не установлен
     */
    public static String getSelectedTCPFlagsFromListCheckBox(final JCheckBox parent, final List<JCheckBox> flags) {
        StringBuilder result = new StringBuilder();
        if (parent.isSelected()) {
            for (JCheckBox flag : flags) {
                if (flag.isSelected()) {
                    result.append(flag.getText().toUpperCase()).append(",");
                }
            }
            return result.substring(0, result.length() - 1);
        } else {
            return "не установлены";
        }
    }

}
