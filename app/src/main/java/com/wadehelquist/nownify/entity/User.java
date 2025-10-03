package com.wadehelquist.nownify.entity;

import java.util.List;

public class User {
    // List of Lessons
    private List<Lesson> lessons;

    // Lesson title
    private String lessonTitle;

    // Constructor
    public User(List<Lesson> lessons) {
        this.lessons = lessons;
    }

    // Getters and setters

    public List<Lesson> getLessons() {
        return lessons;
    }

    public void setLessons(List<Lesson> lessons) {
        this.lessons = lessons;
    }

    public void addLesson(Lesson lesson) {
        lessons.add(lesson);
    }

    public void removeLesson(Lesson lesson) {
        lessons.remove(lesson);
    }

    public Lesson getLesson(int index) {
        return lessons.get(index);
    }

    public int getLessonSize() {
        return lessons.size();
    }

    public void updateLesson(int index, Lesson lesson) {
        lessons.set(index, lesson);
    }

    public String getLessonTitle() {
        return lessonTitle;
    }

    public void setLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }

    public void addLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }





}
