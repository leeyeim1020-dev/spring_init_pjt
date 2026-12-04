package contact;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class ContactRegisterService {

	 @Autowired
	 @Qualifier("usedDao")
//	@Resource
	private ContactDao contactDao;

	public ContactRegisterService() {
		System.out.println("Default constructor!!");
	}

	//@Autowired
	public ContactRegisterService(ContactDao contactDao) {
		System.out.println("contactDao: " + contactDao);
		this.contactDao = contactDao; 
		
	}
	

	public void register(ContactSet contactSet) {
		String name = contactSet.getName();
		if (verify(name)) {
			contactDao.insert(contactSet);

		} else {
			System.out.println("The name has alresdy registeted.");
		}
		contactDao.insert(contactSet);
	}

	public boolean verify(String name) {
		ContactSet contactSet = contactDao.select(name);
		return contactSet == null ? true : false;
	}

//	@Autowired
//	public void setContactDao(ContactDao contactDao) {
//		this.contactDao = contactDao;
//	}

}
