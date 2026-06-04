package com.pucollege.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "weekly_marks")
public class WeeklyMark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String examName;

    private Integer maxMarks;

    private Integer obtainedMarks;

    private String examDate;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    public WeeklyMark() {
    }

	public String getExamDate() {
		return examDate;
	}

	public void setExamDate(String examDate) {
		this.examDate = examDate;
	}

	public String getExamName() {
		return examName;
	}

	public void setExamName(String examName) {
		this.examName = examName;
	}

	public Integer getMaxMarks() {
		return maxMarks;
	}

	public void setMaxMarks(Integer maxMarks) {
		this.maxMarks = maxMarks;
	}

	public Integer getObtainedMarks() {
		return obtainedMarks;
	}

	public void setObtainedMarks(Integer obtainedMarks) {
		this.obtainedMarks = obtainedMarks;
	}

	public Long getId() {
	    return id;
	}

	public void setId(Long id) {
	    this.id = id;
	}

	public Student getStudent() {
	    return student;
	}

	public void setStudent(Student student) {
	    this.student = student;
	}

	public Subject getSubject() {
	    return subject;
	}

	public void setSubject(Subject subject) {
	    this.subject = subject;
	}

	public Teacher getTeacher() {
	    return teacher;
	}

	public void setTeacher(Teacher teacher) {
	    this.teacher = teacher;
	}
    // Generate getters and setters
}