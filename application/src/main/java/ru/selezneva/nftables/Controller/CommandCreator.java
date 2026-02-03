package ru.selezneva.nftables.Controller;

import ru.selezneva.nftables.Model.Criteria;

import java.util.EnumMap;

public interface CommandCreator {

     String buildNewRule(Criteria...criteria);

}
