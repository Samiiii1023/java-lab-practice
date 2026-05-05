package api.assignment;

import java.util.*;

public class ContactManager {
	
	//required fields
	
	private HashMap<String, String> contacts;
	
	//constructor
	
	public ContactManager() {
		contacts = new HashMap<>();
	}
	
	//add contact
	
	public boolean add(String name, String phone) {

		if(name == null || phone == null) return false;
		
		if(contacts.containsKey(name)) {
			return false; //already exits
		}
		
		contacts.put(name, phone);
		return true;
	}
	
	//find contacts
	
	public String find(String name) {
		return contacts.get(name); //return null if not found
	}
	
	//delete contact
	
	public boolean delete(String name) {
		if(contacts.containsKey(name)) {
			contacts.remove(name);
			return true;
		}
		return false;
	}
	
	public ArrayList<String> show(){
		
		ArrayList<String> result = new ArrayList<>();
		
		ArrayList<String> names = new ArrayList<>(contacts.keySet());
		Collections.sort(names);
		
		for(String name : names) {
			result.add(name + " " + contacts.get(name));
		}
		
		return result;
		}
	}


