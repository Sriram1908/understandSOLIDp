package com.Student.Exam;

import java.util.*;
import java.util.List;
import java.util.Map;

public class badCode {

    static Map<String,Integer> students = new HashMap<>();
    static int studentIdCount = 1;
    static int examId = 101;

    static Map<String, Integer> exams = new HashMap<>();
    static Map<Integer, List<Integer>> studentInExams = new HashMap<>();

    static Map<String, Integer> teachers = new HashMap<>();

    static int teacherId = 1;
    static Map<Integer, List<Integer>> teacherInexams = new HashMap<>();

    static Map<String, Integer> answers = new HashMap<>();

    public static void main(String[] args)
    {
        registerStudent("ram");
        registerStudent("kanth");

    }
    static void appendExamAnswer(String name, String answer)
    {
        int sId = students.get(name);
        answers.put(answer, sId)
    }
    static void registerTeacher(String name){
        teachers.put(name, teacherId++);
    }
    static void registerStudent(String name){
        students.put(name, studentIdCount++);
        System.out.println(
                "Student registered successfully. ID: " + studentIdCount
        );
    }
    static void registerTeacherExam(String name){
        int tId = teachers.get(name);
        int eId = exams.get(name);

        teacherInexams.putIfAbsent(tId, new ArrayList<>());
        teacherInexams.get(tId).add(eId);
    }

    static void createExam(String name){
        exams.put(name, examId++); //exam id is unique
    }
    static void registerStudentExam(String name){
        int id = students.get(name); //gives the student Id
        int currExamId = exams.get(name); //gives the examId

        studentInExams.putIfAbsent(id, new ArrayList<>());
        studentInExams.get(id).add(currExamId);
    }

}
