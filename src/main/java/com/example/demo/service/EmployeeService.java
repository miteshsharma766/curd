package com.example.demo.service;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.type.descriptor.java.CharacterArrayJavaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee saveEmployee(Employee emp) {
    	System.err.println("------mmmmmmmm-----------");
        return repository.save(emp);
    }

    @SuppressWarnings("null")
	public boolean getAllEmployees() {
    	
    	boolean erroe=false;
    	int conductorMoney=0;
//    	Scanner sc = new Scanner(System.in) ;
//    	int count =0;
//    	System.out.println("Enter the String");
//    	 String input = "aabbcddeff";
//    	 
//    	 String intp = "hello";
//    	 String inpt2="programming";
//    	 String temp="aeiou";
//    	 int count1 =0;
//    	 StringBuilder otp= new StringBuilder();
//    	 for(int i=intp.length()-1;i>=0;i--) {
//    		 otp.append(intp.charAt(i));
//    	 }
//    	 
//    	 System.out.println("otp---------"+otp);
//    	 
//    	 for(int i=0 ;i <temp.length();i++) {
//    		 for(int j=0;j<inpt2.length();j++) {
//    			 if(temp.charAt(i)==inpt2.charAt(j)) {
//    				 count++;
//    			 }
//    		 }
//    	 }
//    	 System.err.println("count ------"+count);
//    	 
//    	 for(int i=0 ; i<input.length();i++) {
//    		 for(int j=0; j<input.length();j++) {
//    			 if(input.charAt(i)==input.charAt(j)) {
//        			 count++; 
//        		 }
//    		 }
//    		 if(count==1) {
//    			 System.out.println("result--"+input.charAt(i));
//    			 break;
//    		 }
//    		 count=0;
//    		
//    	 }
//    	 
//    	 String str = "Java";
//         int counts = 0;
//
//         try {
//             for(int i = 0; ; i++) {
//                 str.charAt(i);   // character access
//                 counts++;
//             }
//         } catch (Exception e) {
//            e.printStackTrace();
//         }
//
//         System.out.println("Total characters: " + counts);
//     
//    	 LinkedList<Integer> list= new LinkedList<>();
//    	 list.add(10);
//    	 list.add(20);
//    	 list.addFirst(5);
//    	 list.addLast(30);
//    	 list.remove(1);
//    	 System.out.println(list);
//         System.out.println(list);
         
         
         int[] arr = {5,10,5, 30, 30};
         
         for(int i=0;i <arr.length -1 ;i++) {
        	 if(arr[i] ==arr[0] && arr[i] ==5) {
        		 conductorMoney =conductorMoney +arr[0];
        		 System.out.println("conductorMoney-222-------"+conductorMoney);
        		 erroe= true;
        	 }else if(arr[i] %5==0){
        		 if(arr[i] <conductorMoney ) {
        			 System.out.println("arr[i]--------"+arr[i]);
        			 conductorMoney =conductorMoney+arr[i];
        			 System.out.println("conductorMoney1111--------"+conductorMoney);
        			 erroe= true;
        		 }
        		 else if(arr[i] > conductorMoney) {
        			 System.out.println("44444444");
        			 return false;
        		 }
        	 }
         }
         
         return erroe;
//    	 System.out.println(input);
//        return repository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Employee updateEmployee(Long id, Employee emp) {
        Employee existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(emp.getName());
            existing.setDepartment(emp.getDepartment());
            existing.setSalary(emp.getSalary());
            return repository.save(existing);
        }
        return null;
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}