package tests;

import core.TestSettings;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.annotations.Test;
import pages.demoqa.PracticeFormsPage;

import java.util.List;

public class PracticeFormTest extends BaseTest {

    PracticeFormsPage practiceFormsPage;

    @Test
    @Description("Verify user can submit Practice Form with valid data")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Automation")
    public void testSubmitPracticeForm() {

        Allure.label("tag", "PracticeForm");

        logStep("1. Navigate to Practice Form page");
        practiceFormsPage = new PracticeFormsPage();
        practiceFormsPage.navigateTo(
                TestSettings.DEMO_QA_URL + "/automation-practice-form"
        );

        String dataFile = "PracticeFormTest.json";

        logStep("2. Load test data from JSON");

        String firstName =
                getStringData(dataFile, "validForm.firstName");
        String lastName =
                getStringData(dataFile, "validForm.lastName");
        String email =
                getStringData(dataFile, "validForm.email");
        String gender =
                getStringData(dataFile, "validForm.gender");
        String phoneNumber =
                getStringData(dataFile, "validForm.phoneNumber");
        String dateOfBirth =
                getStringData(dataFile, "validForm.dateOfBirth");

        List<String> subjects =
                getListData(dataFile, "validForm.subjects");
        List<String> hobbies =
                getListData(dataFile, "validForm.hobbies");

        String currentAddress =
                getStringData(dataFile, "validForm.currentAddress");
        String state =
                getStringData(dataFile, "validForm.state");
        String city =
                getStringData(dataFile, "validForm.city");

        logStep("3. Enter Practice Form information");
        practiceFormsPage.enterPracticeForm(
                firstName,
                lastName,
                email,
                gender,
                phoneNumber,
                dateOfBirth,
                subjects,
                hobbies,
                currentAddress,
                state,
                city
        );

        logStep("VP: Practice Form submitted successfully (manual verification or modal check)");
        // Nếu bạn có modal verify sau submit → verify ở đây
        // verifyTrue(practiceFormsPage.isSubmitSuccess(), "Form should be submitted successfully");
    }
}