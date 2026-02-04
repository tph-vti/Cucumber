package pages.demoqa;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/* =======================
   SELECTORS
   ======================= */
class PracticeFormsSelector {

    static final By txtFirstName = By.id("firstName");
    static final By txtLastName = By.id("lastName");
    static final By txtEmail = By.id("userEmail");
    static final By txtPhoneNumber = By.id("userNumber");

    static final By dateDateOfBirth = By.id("dateOfBirthInput");
    static final By txtSubjects = By.id("subjectsInput");
    static final By txtAreaCurrentAddress = By.id("currentAddress");

    static final By ddlSelectState = By.id("state");
    static final By ddlSelectCity = By.id("city");
    static final By btnSubmit = By.id("submit");

    static final By ddlMonth =
            By.cssSelector("select.react-datepicker__month-select");

    static final By ddlYear =
            By.cssSelector("select.react-datepicker__year-select");

    static By genderLabel(String gender) {
        return By.xpath("//label[normalize-space()='" + gender + "']");
    }

    static By genderRadio(String gender) {
        return By.xpath("//input[@name='gender' and @value='" + gender + "']");
    }

    static By hobbyLabel(String hobby) {
        return By.xpath("//label[normalize-space()='" + hobby + "']");
    }

    static By day(String day) {
        return By.xpath(
                "//div[contains(@class,'react-datepicker__day') " +
                        "and not(contains(@class,'react-datepicker__day--outside-month')) " +
                        "and text()='" + day + "']"
        );
    }

    static By cityOption(String city) {
        return By.xpath("//div[contains(@id,'react-select') and text()='" + city + "']");
    }
}

/* =======================
   PAGE OBJECT
   ======================= */
public class PracticeFormsPage extends BasePage {

    /* ---------- BASIC ACTIONS ---------- */

    public void selectGender(String gender) {
        logger.info("Selecting gender: {}", gender);
        clickElement(PracticeFormsSelector.genderLabel(gender));
    }

    public boolean isGenderSelected(String gender) {
        return isElementDisplayed(PracticeFormsSelector.genderRadio(gender));
    }

    public void selectHobbies(List<String> hobbies) {
        logger.info("Selecting hobbies: {}", hobbies);
        scrollIntoView(PracticeFormsSelector.btnSubmit);
        for (String hobby : hobbies) {
            clickElement(PracticeFormsSelector.hobbyLabel(hobby));
        }
    }

    public void selectSubjects(List<String> subjects) {
        logger.info("Selecting subjects: {}", subjects);
        for (String subject : subjects) {
            enterText(PracticeFormsSelector.txtSubjects, subject);
            enterTextWithoutWait(PracticeFormsSelector.txtSubjects, "\n");
        }
    }

    public void selectState(String state) {
        logger.info("Selecting state: {}", state);
        clickElement(PracticeFormsSelector.ddlSelectState);
        clickElement(By.xpath("//div[contains(@id,'react-select') and text()='" + state + "']"));
    }

    public void selectCity(String city) {
        logger.info("Selecting city: {}", city);
        clickElement(PracticeFormsSelector.ddlSelectCity);
        clickElement(PracticeFormsSelector.cityOption(city));
    }

    /* ---------- DATE PICKER ---------- */

    private void selectDateOfBirth(String date) {

        logger.info("Selecting date of birth: {}", date);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
        LocalDate localDate = LocalDate.parse(date, formatter);

        int day = localDate.getDayOfMonth();
        int month = localDate.getMonthValue();
        int year = localDate.getYear();

        clickElement(PracticeFormsSelector.dateDateOfBirth);

        new Select(getElement(PracticeFormsSelector.ddlYear))
                .selectByVisibleText(String.valueOf(year));

        new Select(getElement(PracticeFormsSelector.ddlMonth))
                .selectByIndex(month - 1);

        clickElement(PracticeFormsSelector.day(String.valueOf(day)));
    }


    /* ---------- MAIN BUSINESS FLOW ---------- */

    public void enterPracticeForm(
            String firstName,
            String lastName,
            String email,
            String gender,
            String phoneNumber,
            String dateOfBirth,
            List<String> subjects,
            List<String> hobbies,
            String currentAddress,
            String state,
            String city
    ) {

        logger.info("Entering Practice Form information");

        if (firstName != null && !firstName.isEmpty())
            enterText(PracticeFormsSelector.txtFirstName, firstName);

        if (lastName != null && !lastName.isEmpty())
            enterText(PracticeFormsSelector.txtLastName, lastName);

        if (email != null && !email.isEmpty())
            enterText(PracticeFormsSelector.txtEmail, email);

        if (gender != null && !gender.isEmpty())
            selectGender(gender);

        if (phoneNumber != null && !phoneNumber.isEmpty())
            enterText(PracticeFormsSelector.txtPhoneNumber, phoneNumber);

        if (dateOfBirth != null && !dateOfBirth.isEmpty())
            selectDateOfBirth(dateOfBirth);

        if (subjects != null && !subjects.isEmpty())
            selectSubjects(subjects);

        if (hobbies != null && !hobbies.isEmpty())
            selectHobbies(hobbies);

        if (currentAddress != null && !currentAddress.isEmpty())
            enterText(PracticeFormsSelector.txtAreaCurrentAddress, currentAddress);

        if (state != null && !state.isEmpty())
            selectState(state);

        if (city != null && !city.isEmpty())
            selectCity(city);
    }
}
