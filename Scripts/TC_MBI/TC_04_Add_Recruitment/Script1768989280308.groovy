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

WebUI.click(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/span_Recruitment'))

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/h6_Recruitment'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/h6_Recruitment'), 'Recruitment')

WebUI.waitForElementPresent(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/button_Add'), 0)

WebUI.click(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/button_Add'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/div_Add Candidate_Full Name_Vacancy'), 
    0)

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/input_Full Name_firstName'), firstName)

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/input_Full Name_middleName'), middleName)

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/input_Full Name_lastName'), lastName)

WebUI.click(findTestObject('Page_Add Recruitment/Page_AddRecruitment/div_Select_Dropdown'))

WebUI.waitForElementVisible(findTestObject('Page_Add Recruitment/Page_AddRecruitment/span_SeniorQALead'), 5)

WebUI.click(findTestObject('Page_Add Recruitment/Page_AddRecruitment/span_SeniorQALead'))

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/input_Email'), email)

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/input_Contact Number'), contact)

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/input_Keywords'), keywords)

WebUI.setText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/textarea_Notes'), notes)

WebUI.click(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/button_Save'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/div_Application StageName_firstName'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/h6_Application Stage'), 
    'Application Stage')

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/div_Candidate Profile'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/h6_Candidate Profile'), 
    'Candidate Profile')

WebUI.waitForElementVisible(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/div_Candidate History'), 
    0)

WebUI.verifyElementText(findTestObject('Object Repository/Page_Add Recruitment/Page_AddRecruitment/h6_Candidate History'), 
    'Candidate History')

