public enum AssuranceEnum {
    habitat("Assurance Habitation"),
    auto("Assurance auto"),
    vie("Assurance vie");

    //========fonction=========================
    public String label;
    private AssuranceEnum(String label){
        this.label=label;
    }
}
