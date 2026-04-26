import requests 
response = requests.get("http://app1:5000/")
print("Response from APP1:",response.text)