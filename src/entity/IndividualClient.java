package entity;

import java.time.LocalDate;

public class IndividualClient extends Client {

    private String firstName;
    private String lastName;
    private String passportData;
    private LocalDate dateOfBirth;

    public IndividualClient(String firstName, String lastName, String passportData, LocalDate dateOfBirth) {
        super();
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportData = passportData;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPassportData() {
        return passportData;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPassportData(String passportData) {
        this.passportData = passportData;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }


    @Override
    public String getInfo() {
        return String.format("Индвидуальный клиент %s %s.\n Паспортные данные: %s. \n Дата рождения %s.",
                firstName, lastName, passportData, dateOfBirth);
    }
}
