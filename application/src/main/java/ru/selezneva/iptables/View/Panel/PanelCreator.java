package ru.selezneva.iptables.View.Panel;

import javax.swing.JPanel;
import java.text.ParseException;

import ru.selezneva.iptables.View.Panel.enums.PanelType;
/**
 * Создает панели
 */
public abstract class PanelCreator {
    /**
     * Создать панель
     * @param panelType тип
     * @return панель
     * @throws ParseException ошибка парсинга данных для панели
     */
    public abstract JPanel createPanel(PanelType panelType) throws ParseException;
}
