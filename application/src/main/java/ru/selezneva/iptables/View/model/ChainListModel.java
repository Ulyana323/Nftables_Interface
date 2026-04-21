package ru.selezneva.iptables.View.model;

import java.io.IOException;

import javax.swing.table.DefaultTableModel;

import java.util.Vector;
import java.util.concurrent.ExecutionException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.selezneva.iptables.Controller.MainController;
import ru.selezneva.iptables.Model.Chain;
import ru.selezneva.iptables.Model.IptableNode;

/**
 * Модель таблицы со списком цепочек.
 */
public class ChainListModel extends DefaultTableModel {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final Vector<Chain> chains = new Vector<>();
    private final Vector<String> columnNames = new Vector<>();
    private final Vector<Vector<String>> dataVector = new Vector<>();

    /**
     * Конструктор.
     */
    public ChainListModel() {
        super();
        initChains();
        super.setDataVector(dataVector, columnNames);
    }

    /**
     * Удалить ряд.
     *
     * @param row the row index of the row to be removed
     */
    @Override
    public void removeRow(final int row) {
        super.removeRow(row);
    }

    /**
     * Иницииализация цепочек.
     */
    private void initChains() {
        columnNames.add("Имя");
        columnNames.add("Таблица");
        columnNames.add("Политика");
        columnNames.add("Правил");

        try {
            MainController.get().initTableChains();
            for (IptableNode chain : MainController.get().getFilterChains()) {
                Chain c = (Chain) chain;
                chains.add(c);
            }
            for (IptableNode chain : MainController.get().getNatChains()) {
                Chain c = (Chain) chain;
                chains.add(c);
            }
            for (IptableNode chain : MainController.get().getMangleChains()) {
                Chain c = (Chain) chain;
                chains.add(c);
            }
            for (Chain chain : chains) {
                Vector<String> v = new Vector<>();
                v.add(chain.getChainName());
                v.add(chain.getTableName().name());
                v.add(chain.getPolitics().name());
                v.add(String.valueOf(chain.getRuleList().size()));
                dataVector.add(v);
            }
        } catch (IOException e) {
            logger.info("initChains in ChainListModel");
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    /**
     * Редактируемы ли ячейки.
     *
     * @param row    the row whose value is to be queried
     * @param column the column whose value is to be queried
     * @return boolean
     */
    @Override
    public boolean isCellEditable(final int row, final int column) {
        return false;
    }
}
