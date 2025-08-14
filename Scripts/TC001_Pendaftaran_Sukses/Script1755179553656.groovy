import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

/**
 * Test Case: Pendaftaran Sukses dengan Data Valid
 * Test Script ID: MIFX-REG-TC001
 * Deskripsi: Verifikasi pendaftaran Akun Demo menggunakan semua data yang valid dan email yang baru.
 */
// Pre-Condition: Buka halaman pendaftaran
WebUI.navigateToUrl('https://mifx.com/open-live-account')

WebUI.click(findTestObject('Object Repository/Page_Buka Akun Live MIFX/hyperlink_buka_akun_disini'))

// Step 1: Buka halaman pendaftaran Akun Demo (sudah dilakukan di pre-condition)
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Buka Akun Live MIFX/h1_BukaAkunDemo'), 10)

// Step 2-7: Isi semua field yang diperlukan
WebUI.setText(findTestObject('Object Repository/Page_Buka Akun Live MIFX/input_Nama_name'), 'Nama Pengguna Valid')

WebUI.setText(findTestObject('Object Repository/Page_Buka Akun Live MIFX/input_Email_email'), 'emailbaru@example.com' // Ganti dengan email baru yang valid
    )

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Buka Akun Live MIFX/input_Password_new-password'), 'Test@1234')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Buka Akun Live MIFX/input_Ketik Ulang Password_rePass'), 'Test@1234')

WebUI.selectOptionByValue(findTestObject('Object Repository/Page_Buka Akun Live MIFX/select_Platform Trading_meta_version'), 
    'MetaTrader 4', true)

WebUI.setText(findTestObject('Object Repository/Page_Buka Akun Live MIFX/input_No. Handphone_phone'), '081234567890' // Ganti dengan nomor HP yang valid dan belum terdaftar
    )

// Beri jeda 30 detik agar tester bisa mengisi CAPTCHA secara manual
WebUI.comment('Menunggu intervensi manual untuk mengisi CAPTCHA...')

WebUI.delay(30)

// Step 9: Centang checkbox Syarat dan Ketentuan
WebUI.check(findTestObject('Object Repository/Page_Buka Akun Live MIFX/span_Kebijakan Privasi_checkmarkCheckbox'))

// Step 10: Klik tombol "Buka Akun MIFX"
WebUI.click(findTestObject('Object Repository/Page_Buka Akun Live MIFX/button_BukaAkunMIFX'))

// Step 11: Verifikasi OTP (Tergantung pada alur, mungkin memerlukan intervensi manual atau API khusus untuk testing)
WebUI.click(findTestObject('Object Repository/Page_Buka Akun Live MIFX/button_VerifikasiOTP_WA'))

// WebUI.setText(findTestObject('Object Repository/Page_MIFX/input_OTP'), 'KODE_OTP_DARI_WA') // Input OTP
// WebUI.click(findTestObject('Object Repository/Page_MIFX/button_Selesai'))
// Expected Result & Post-Condition: Verifikasi pengalihan ke halaman dashboard
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Buka Akun Live MIFX/element_Dashboard'), 20)

WebUI.closeBrowser()

