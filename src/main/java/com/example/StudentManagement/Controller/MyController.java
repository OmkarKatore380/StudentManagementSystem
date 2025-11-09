package com.example.StudentManagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.StudentManagement.Entities.Students;
import com.example.StudentManagement.Services.StdServices;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MyController {
@Autowired
private StdServices stdServices;
@GetMapping("/studentsList")
public String getStdList(Model model) {
    model.addAttribute("students", stdServices.getAllStudents());
    return "students";
}

@GetMapping("/students/new")
public String createStudentForm(Model model){
    model.addAttribute("std", new Students());
    return "create_student";
}
@PostMapping("studentForm")
public String submitStudentForm(@ModelAttribute("std") Students std,Model model) {
    boolean status=stdServices.saveStudents(std);
    if(status){
        model.addAttribute("success", "Student add successfully");
    }else{
        model.addAttribute("error", "Student not added ");
    }
return "redirect:/studentsList";
}
@GetMapping("/student/edit/{id}")
public String updateStuden(@PathVariable Long id, Model model){/**his tells Spring to take the {id} from the URL (like /studentForm/5)
and assign it to the variable id.Type Long → means the ID is a long number */
    model.addAttribute("std", stdServices.getStudentById(id));
    return "edit_student";
}
@PostMapping("/studentForm/{id}")
public String updateStudentForm(@PathVariable Long id,Model model,@ModelAttribute("std")Students std) {
    //get student from database by id
    Students exiStudents=stdServices.getStudentById(id);
exiStudents.setId(id);
    exiStudents.setName(std.getName());
    exiStudents.setRollNo(std.getRollNo());
    exiStudents.setEmail(std.getEmail());
    //save updated student object
    stdServices.updateStudent(exiStudents);
return "redirect:/studentsList";
}

@GetMapping("/student/{id}")
public String deleteStudent(@PathVariable Long id) {
    stdServices.deleteStudentByID(id);
    return "redirect:/studentsList";
}

}
/**You clicked Edit on Rahul’s record (ID = 4).
Now Rahul’s old details are showing in the form because of this line in GET:

model.addAttribute("std", stdServices.getStudentById(id));


So the form has this filled:

Name: Rahul Rahane
RollNo: 103
Email: rahul@gmail.com

🧠 What happens when you type new details and click Submit

Let’s say you change it to:

Name: Rahul Patil
RollNo: 108
Email: rahulpatil@gmail.com


and click Submit.
Now, watch carefully 👇

1️⃣ The form sends data to the backend

Form code:

<form th:action="@{/studentForm/{id}(id=${std.id})}" 
      th:object="${std}" method="post">


This means →
It sends all form data (name, rollNo, email) to this URL:

/studentForm/4


and the updated data travels with it.

So, inside Spring, we now receive:

id = 4
std = [name="Rahul Patil", rollNo=108, email="rahulpatil@gmail.com"]

2️⃣ Spring calls your POST method
@PostMapping("/studentForm/{id}")
public String updateStudentForm(@PathVariable Long id, 
                                @ModelAttribute("std") Students std) {


@PathVariable Long id → takes id = 4 from the URL

@ModelAttribute("std") → takes new data from your form (Rahul Patil, etc.)

So now:

id = 4
std.getName() = "Rahul Patil"
std.getRollNo() = 108
std.getEmail() = "rahulpatil@gmail.com"

3️⃣ Fetch the existing record from DB
Students exiStudents = stdServices.getStudentById(id);


This finds Rahul’s old record from the database:

exiStudents = [id=4, name="Rahul Rahane", rollNo=103, email="rahul@gmail.com"]

4️⃣ Replace old values with new ones
exiStudents.setId(id);
exiStudents.setName(std.getName());
exiStudents.setRollNo(std.getRollNo());
exiStudents.setEmail(std.getEmail());


Now you are updating Rahul’s old record with new data:

Before	After
name = Rahul Rahane	Rahul Patil
rollNo = 103	108
email = rahul@gmail.com
	rahulpatil@gmail.com

So now:

exiStudents = [id=4, name="Rahul Patil", rollNo=108, email="rahulpatil@gmail.com"]

5️⃣ Save it to the database
stdServices.updateStudent(exiStudents);


This sends updated data to the repository → database updates the same row (ID = 4) with the new values. */
