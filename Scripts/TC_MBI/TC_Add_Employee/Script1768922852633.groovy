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
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('TC_MBI/TC_Login'), [('username') : 'Admin', ('password') : 'hUKwJTbofgPU9eVlw/CnDQ=='], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/span_PIM'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/div_Employee Information'), 5)

WebUI.click(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/button_Add'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/div_Add EmployeeAccepts'), 10)

WebUI.setText(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/input_firstName'), firstName)

WebUI.setText(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/input_middleName'), middleName)

WebUI.setText(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/input_lastName'), lastName)

WebUI.click(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/button_Save'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/h6_Personal Details'), 'Personal Details')

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/div_Personal DetailsContact Detail'), 
    5)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_PIM/Page_OrangeHRM/div_Personal DetailsEmployee Full Name'), 
    5)

WebUI.closeBrowser()

