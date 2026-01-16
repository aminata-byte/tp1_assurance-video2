package enumeration;

public enum AssuranceEnum {
    habitat("entity.Assurance Habitation"),
    auto("entity.Assurance auto"),
    vie("entity.Assurance vie");

    //========fonction=========================
    public String label;
    private AssuranceEnum(String label){
        this.label=label;
    }
}
