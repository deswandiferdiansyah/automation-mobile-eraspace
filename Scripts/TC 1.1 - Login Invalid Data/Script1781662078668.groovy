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

import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling

// TC 1.1 - Login with Invalid Data (Eraspace)
// Expected: Login gagal, pesan error ditampilkan

// Start aplikasi Eraspace
Mobile.startExistingApplication('com.erafone.android')
Mobile.delay(3)

// Step 1: Input email tidak valid
Mobile.setText(
	findTestObject('Object Repository/Eraspace/Login/txt_Email'),
	'invalid_user_12345@test.com', 10)

// Step 2: Input password tidak valid
Mobile.setText(
	findTestObject('Object Repository/Eraspace/Login/txt_Password'),
	'wrongpassword123', 10)

// Step 3: Klik tombol Login
Mobile.tap(
	findTestObject('Object Repository/Eraspace/Login/btn_Login'), 10)

Mobile.delay(2)

// Verifikasi 1: Pesan error muncul
Mobile.verifyElementVisible(
	findTestObject('Object Repository/Eraspace/Login/msg_Error'),
	10, FailureHandling.CONTINUE_ON_FAILURE)

// Verifikasi 2: Masih di halaman login
Mobile.verifyElementVisible(
	findTestObject('Object Repository/Eraspace/Login/btn_Login'), 10)

// Screenshot bukti
Mobile.takeScreenshot('TC1_1_InvalidLogin.png')

Mobile.closeApplication()