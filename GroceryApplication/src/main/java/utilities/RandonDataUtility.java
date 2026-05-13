package utilities;

import com.github.javafaker.Faker;

public class RandonDataUtility {
	Faker fakeobj=new Faker();
	public String randomUsername() {
		return fakeobj.name().username();
	}
	public String randomPassword() {
		return fakeobj.internet().password();
	}
	public String randomFullname() {
		return fakeobj.name().fullName();
		
	}
	public String randomEmail() {
		return fakeobj.internet().emailAddress();
	}
	public String randomMobileNumber() {
		return fakeobj.phoneNumber().cellPhone();
	}

}
