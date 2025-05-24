package entity;

public class CorporateClient extends Client {
    private String companyName;
    private String inn;
    private String legalAddress;

    public CorporateClient(String companyName, String inn, String legalAddress) {
        super();
        this.companyName = companyName;
        this.inn = inn;
        this.legalAddress = legalAddress;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getInn() {
        return inn;
    }

    public void setInn(String inn) {
        this.inn = inn;
    }

    public String getLegalAddress() {
        return legalAddress;
    }

    public void setLegalAddress(String legalAddress) {
        this.legalAddress = legalAddress;
    }


    @Override
    public String getInfo() {
        return String.format("Юридическое лицо: %s, \n. ИНН: %s, \n. Юридический адрес: %s.",
                companyName, inn, legalAddress);
    }
}
