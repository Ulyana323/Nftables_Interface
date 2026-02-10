package ru.selezneva.nftables.Model;

import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Controller.Operations.enums.TableName;

import javax.swing.table.DefaultTableModel;
import java.util.Vector;

public class ChainListModel extends DefaultTableModel {

    Vector<Chain> chains = new Vector<Chain>();

    Vector<String> columnNames = new Vector<>();

    Vector<Vector<String>> dataVector = new Vector<>();

    public ChainListModel() {
        super();
        initChains();
        super.setDataVector(dataVector,columnNames);
    }

    private void initChains() {
        columnNames.add("Имя");
        columnNames.add("Таблица");
        columnNames.add("Политика");
        columnNames.add("Правил");

        for (IptableNode chain : MainController.get().getFilterChains()) {
            Chain c = (Chain) chain;
            chains.add(c);
        }
//        for (IptableNode chain : MainController.get().getNatChains()) {
//            Chain c = (Chain) chain;
//            chains.add(c);
//        }
//        for (IptableNode chain : MainController.get().getMangleChains()) {
//            Chain c = (Chain) chain;
//            chains.add(c);
//        }
        for (Chain chain : chains) {
            Vector<String> v = new Vector<>();
            v.add(chain.getChainName());
            v.add(chain.getTableName().name());
            v.add(chain.getPolitics().name());
            v.add(String.valueOf(chain.getRuleList().size()));
            dataVector.add(v);
        }
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}
