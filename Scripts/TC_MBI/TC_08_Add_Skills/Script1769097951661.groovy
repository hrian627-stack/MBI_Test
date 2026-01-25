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

WebUI.click(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/a_Admin'))

WebUI.click(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/span_Qualifications'))

WebUI.click(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/li_Skills'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/div_Skills Add'), 0)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/div_(22) Records Found'), 0)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/div_NameDescriptionActionsaaaasddddContent _e306d0'), 
    0)

WebUI.click(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/button_Add'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/div_Add SkillNameDescription  Required Canc_71464d'), 
    0)

String Skills = CustomKeywords.'demo_MBI.mayabank_test.randomName'('Skill')

WebUI.setText(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/input_Name_oxd-input oxd-input--focus'), 
    Skills)

WebUI.setText(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/textarea_Description_oxd-textarea oxd-texta_fed1e5'), 
    'New Skill')

WebUI.click(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/button_Save'))

WebUI.delay(10)

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add_Skills/Page_OrangeHRM/div_Skills Add  (23) Records FoundNameDescr_6e49d7'), 
    10)

