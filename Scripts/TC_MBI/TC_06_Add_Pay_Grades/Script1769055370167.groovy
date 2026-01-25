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

WebUI.callTestCase(findTestCase('TC_MBI/TC_01_Login'), [('username') : 'Admin', ('password') : 'hUKwJTbofgPU9eVlw/CnDQ=='], 
    FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/span_Admin'))

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/i_Job_oxd-icon bi-chevron-down'))

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/a_Pay Grades'))

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/div_Pay Grades Add'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/div_Pay Grades Add'), 0)

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/button_Add'))

String Name = CustomKeywords.'demo_MBI.mayabank_test.randomName'('JeBe')

WebUI.setText(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/input_Name_oxd-input oxd-input--focus'), 
    Name)

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/button_Save'))

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/button_Add_1'))

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/i_-- Select --_oxd-icon bi-caret-up-fill ox_627fec'))

WebUI.waitForElementVisible(findTestObject('Page_Add_Pay_Grades/Page_OrangeHRM/div_BRL - Brazilian Real'), 5)

WebUI.click(findTestObject('Page_Add_Pay_Grades/Page_OrangeHRM/div_BRL - Brazilian Real'))

WebUI.setText(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/input_Minimum Salary_oxd-input oxd-input--focus'), 
    '10000000')

WebUI.setText(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/input_Maximum Salary_oxd-input oxd-input--active'), 
    '30000000')

WebUI.delay(5)

WebUI.click(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/button_Save_1'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Pay_Grades/Page_OrangeHRM/div_Currencies Add (1) Record FoundCurrency_2d39cb'), 
    5)

