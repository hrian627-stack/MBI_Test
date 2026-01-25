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

WebUI.click(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/a_Admin'))

WebUI.click(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/li_Job'))

WebUI.click(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/a_Job Categories'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/div_Job Categories Add'), 
    0)

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/div_Job CategoryActionsCraft WorkersertrtLa_ddc927'), 
    0)

WebUI.click(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/button_Add'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/div_Add Job CategoryName  Required Cancel  Save'), 
    0)

String JobCat = CustomKeywords.'demo_MBI.mayabank_test.randomName'('Category')

WebUI.setText(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/input_Name_oxd-input oxd-input--focus'), 
    JobCat)

WebUI.click(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/button_Save'))

WebUI.delay(10)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Job_Categories/Page_OrangeHRM/div_Job Categories Add  (11) Records FoundJ_958ebd'), 
    10)

