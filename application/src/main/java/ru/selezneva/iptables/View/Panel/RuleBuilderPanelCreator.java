package ru.selezneva.iptables.View.Panel;

import java.io.IOException;
import java.text.ParseException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.View.Panel.RuleBuildPanels.CommonCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.SpecialCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.TransportCriteriaPanel;
import ru.selezneva.iptables.View.Panel.RuleBuildPanels.VerdictCriteriaPanel;
import ru.selezneva.iptables.View.Panel.enums.PanelType;

/**
 * Создает панели для окна создания правила
 */
public class RuleBuilderPanelCreator extends PanelCreator {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    /**
     * Создать панель
     *
     * @param panelType тип
     * @return панель
     * @throws ParseException ошибка при парсинге цепочек или интерфейсов
     */
    @Override
    public BasePanel createPanel(final PanelType panelType) throws ParseException {
        BasePanel panel = null;
        switch (panelType) {
            case COMMON_BUILDER: {
                try {
                    panel = new CommonCriteriaPanel();
                } catch (IOException e) {
                  logger.error(e.getMessage());
                }
                break;
            }
            case TRANSPORT_BUILDER:
                panel = new TransportCriteriaPanel();
                break;
            case VERDICT_BUILDER:
                try {
                    panel = new VerdictCriteriaPanel();
                } catch (IOException e) {
                    logger.error(e.getMessage());
                }
                break;
            case SPECIAL_BUILDER: {
                panel = new SpecialCriteriaPanel();
                break;
            }
            default: {
                break;
            }
        }
        return panel;
    }

    private static class Holder {
        static final RuleBuilderPanelCreator I = new RuleBuilderPanelCreator();
    }

    /**
     * Получить экземпляр
     * @return RuleBuilderPanelCreator
     */
    public static RuleBuilderPanelCreator get() {
        return RuleBuilderPanelCreator.Holder.I;
    }
}
