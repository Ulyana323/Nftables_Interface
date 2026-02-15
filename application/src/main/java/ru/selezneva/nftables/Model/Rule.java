package ru.selezneva.nftables.Model;

import lombok.Data;
import lombok.Setter;
import ru.selezneva.nftables.Controller.Operations.enums.ChainName;
import ru.selezneva.nftables.Controller.Operations.enums.ParametersVerdict;

import java.util.List;

@Data
@Setter
public class Rule {
    private  String num;
    private  String target;
    private  String prot;
    private  String opt;
    private  String source;
    private  String destination;
    private  String optional;
  //  private final ChainName chain;
 //   private final List<Criteria> criteriaList;
  //  private final ParametersVerdict target;

//    private Rule(Builder b, String prot, String opt, String source, String destination, String optional)
//    {
//        this.num=b.num;
//        this.chain=b.chain;
//        this.criteriaList=b.criteriaList;
//        this.target=b.target;
//        this.prot = prot;
//        this.opt = opt;
//        this.source = source;
//        this.destination = destination;
//        this.optional = optional;
//    }
    public Rule(String num, String target, String prot, String opt, String source, String destination, String optional)
    {
        this.num = num;
        this.target = target;
        this.prot = prot;
        this.opt = opt;
        this.source = source;
        this.destination = destination;
        this.optional = optional;
    }
    public Rule(){

    }

//    public static Builder builder() {
//        return new Builder();
//    }
//
//    public static class Builder {
//        private int num;
//        private ChainName chain;
//        private List<Criteria> criteriaList;
//        private ParametersVerdict target;
//
//        Builder number(int num) {
//            this.num = num;
//            return this;
//        }
//
//        Builder chain(ChainName chainName) {
//            this.chain = chainName;
//            return this;
//        }
//
//        Builder addCriteria(Criteria criteria) {
//            criteriaList.add(criteria);
//            return this;
//        }
//
//        Builder target(ParametersVerdict target) {
//            this.target = target;
//            return this;
//        }
//
//        Rule build() {
//            return new Rule(this);
//        }
//
//    }
}

