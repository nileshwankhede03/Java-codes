public class Employee {
    int id; // instance field: each Employee has its own id
    static String company = "Acme"; // static field: shared by every Employee
}

/*

Aspect	                       Instance Field	                    Static Field
Belongs to	                   प्रत्येक Individual Object	            संपूर्ण Class
Copies in Memory	           प्रत्येक Object साठी स्वतंत्र Copy	          फक्त एक Shared Copy
Accessed Through	           Object Reference उदा. emp.id	         Class Name उदा. Employee.company

*/