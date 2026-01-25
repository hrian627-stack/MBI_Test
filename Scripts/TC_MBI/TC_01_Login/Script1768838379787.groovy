import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import groovy.json.StringEscapeUtils as StringEscapeUtils
import internal.GlobalVariable as GlobalVariable
import net.bytebuddy.asm.Advice.Return as Return
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

not_run: WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.Global_URL)

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_OrangeHRM/img'), 5)

WebUI.verifyElementText(findTestObject('Object Repository/Page_OrangeHRM/Login_text'), 'Login')

WebUI.verifyElementText(findTestObject('Object Repository/Page_OrangeHRM/label_Username'), 'Username')

WebUI.setText(findTestObject('Object Repository/Page_OrangeHRM/input_Username'), username)

WebUI.verifyElementText(findTestObject('Object Repository/Page_OrangeHRM/label_Password'), 'Password')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_OrangeHRM/input_Password'), password)

WebUI.click(findTestObject('Object Repository/Page_OrangeHRM/button_Login'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_OrangeHRM/h6_Dashboard'), 5)

WebUI.verifyElementText(findTestObject('Object Repository/Page_OrangeHRM/Dashboard'), 'Dashboard')

WebUI.waitForElementVisible(findTestObject('Page_OrangeHRM/orange_img'), 5)

WebUI.verifyElementVisible(findTestObject('Object Repository/Page_OrangeHRM/Time at work_Tab'))

String test = password

return test

not_run: WebUI.closeBrowser()

