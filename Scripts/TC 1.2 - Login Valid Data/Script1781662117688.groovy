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

// TC 1.2 - Login with Valid Data (Eraspace)
// Expected: Login success, redirect homepage, tampil menu, nama akun, point

// ===== GANTI DENGAN AKUN TEST KAMU =====
String validEmail    = 'your_email@gmail.com'
String validPassword = 'your_password'
// ========================================

// Start aplikasi Eraspace
Mobile.startExistingApplication('com.erafone.android')
Mobile.delay(3)

// Step 1: Input email valid
Mobile.setText(
	findTestObject('Object Repository/Eraspace/Login/txt_Email'),
	validEmail, 10)

// Step 2: Input password valid
Mobile.setText(
	findTestObject('Object Repository/Eraspace/Login/txt_Password'),
	validPassword, 10)

// Step 3: Klik tombol Login
Mobile.tap(
	findTestObject('Object Repository/Eraspace/Login/btn_Login'), 10)

Mobile.delay(3)

// Verifikasi 1: Redirect ke homepage
Mobile.verifyElementVisible(
	findTestObject('Object Repository/Eraspace/Homepage/lbl_Home'), 15)

// Verifikasi 2: Nama akun muncul
Mobile.verifyElementVisible(
	findTestObject('Object Repository/Eraspace/Homepage/lbl_AccountName'), 10)

// Verifikasi 3: List point muncul
Mobile.verifyElementVisible(
	findTestObject('Object Repository/Eraspace/Homepage/lbl_Points'), 10)

// Screenshot bukti
Mobile.takeScreenshot('TC1_2_ValidLogin.png')

Mobile.closeApplication()