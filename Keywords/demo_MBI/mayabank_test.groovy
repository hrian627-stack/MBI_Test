package demo_MBI

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.exception.WebElementNotFoundException
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
// Tambahkan import ini untuk random alphabetic
import org.apache.commons.lang.RandomStringUtils

class mayabank_test {

    @Keyword
    def refreshBrowser() {
        KeywordUtil.logInfo("Refreshing")
        WebDriver webDriver = DriverFactory.getWebDriver()
        webDriver.navigate().refresh()
        KeywordUtil.markPassed("Refresh successfully")
    }

    @Keyword
    def verifyTest() {
       
        boolean isPresent = WebUI.verifyElementText(findTestObject('Object Repository/Page_OrangeHRM/h6_Admin'), 'Admin')
        return isPresent
    }

    @Keyword
    def randomName(String prefix) {
        // Menghasilkan 8 karakter huruf acak
        String randomString = RandomStringUtils.randomAlphabetic(5).toLowerCase()
        return prefix + " " + randomString
    }

    @Keyword
    def clickElement(TestObject to) {
        try {
            WebElement element = WebUI.findWebElement(to)
            KeywordUtil.logInfo("Clicking element")
            element.click()
            KeywordUtil.markPassed("Element has been clicked")
        } catch (WebElementNotFoundException e) {
            KeywordUtil.markFailed("Element not found")
        } catch (Exception e) {
            KeywordUtil.markFailed("Fail to click on element: " + e.getMessage())
        }
    }

    @Keyword
    def List<WebElement> getHtmlTableRows(TestObject table, String outerTagName) {
        WebElement mailList = WebUI.findWebElement(table)
        List<WebElement> selectedRows = mailList.findElements(By.xpath("./" + outerTagName + "/tr"))
        return selectedRows
    }
}