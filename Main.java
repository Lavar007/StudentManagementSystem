/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mbekw
 */
public class Main {
    public static void main(String[] args) {

        Student undergrad = new UndergraduateStudent.Builder("U123", "Samkelo")
                .email("samkelo@university.ac.za")
                .department("IT")
                .creditHours(5)
                .scholarshipAmount(2000)
                .build();

        Student graduate = new GraduateStudent.Builder("G456", "Thandi")
                .email("thandi@university.ac.za")
                .department("Computer Science")
                .researchAssistant(true)
                .stipend(5000)
                .build();

        undergrad.displayStudentDetails();
        graduate.displayStudentDetails();
    }
}


