package ru.selezneva.nftables.Model;

public interface IptableNode {
     String render();
     int countNodes();

     void addChild();
}
