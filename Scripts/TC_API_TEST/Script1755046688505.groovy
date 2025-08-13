import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper
import internal.GlobalVariable as GlobalVariable

// STEP 1 - GET List Users
def listResponse = WS.sendRequest(findTestObject('GET_List_Users'))
WS.verifyResponseStatusCode(listResponse, 200)
println("GET List Users Response: " + listResponse.getResponseText())

// STEP 2 - GET Single User
def singleResponse = WS.sendRequest(findTestObject('GET Single User'))
WS.verifyResponseStatusCode(singleResponse, 200)
println("GET Single User Response: " + singleResponse.getResponseText())

// Simpan email ke Global Variable di sini, setelah response didapat
def jsonSlurper = new JsonSlurper()
def singleJson = jsonSlurper.parseText(singleResponse.getResponseBodyContent())
GlobalVariable.userEmail = singleJson.data.email
println("User email saved to Global Variable: " + GlobalVariable.userEmail)


// STEP 3 - PUT Update (pakai email dari Global Variable)
def putBody = """
{
  "name": "morpheus",
  "job": "${GlobalVariable.userEmail}"
}
"""

def updateResponse = WS.sendRequest(findTestObject('PUT Update', [('body') : putBody]))
WS.verifyResponseStatusCode(updateResponse, 200)
println("PUT Update Response: " + updateResponse.getResponseText())


// STEP 4 - POST Register Successful
def registerBody = """
{
  "email": "eve.holt@reqres.in",
  "password": "pistol"
}
"""

def registerResponse = WS.sendRequest(findTestObject('POST Register Successful', [('body') : registerBody]))
WS.verifyResponseStatusCode(registerResponse, 200)
println("POST Register Successful Response: " + registerResponse.getResponseText())