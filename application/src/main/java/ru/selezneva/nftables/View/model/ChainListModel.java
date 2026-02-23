package ru.selezneva.nftables.View.model;

import ru.selezneva.nftables.Controller.MainController;
import ru.selezneva.nftables.Model.Chain;
import ru.selezneva.nftables.Model.IptableNode;

import javax.swing.table.DefaultTableModel;
import java.io.IOException;
import java.util.Vector;
import java.util.concurrent.ExecutionException;

public class ChainListModel extends DefaultTableModel {

    Vector<Chain> chains = new Vector<>();

    Vector<String> columnNames = new Vector<>();

    Vector<Vector<String>> dataVector = new Vector<>();


    @Override
    public void removeRow(int row) {
        super.removeRow(row);
    }

    public ChainListModel() {
        super();
        initChains();
        super.setDataVector(dataVector, columnNames);
    }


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
            System.out.println("initChains in ChainListModel");
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}
