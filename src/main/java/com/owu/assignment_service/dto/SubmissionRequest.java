package com.owu.assignment_service.dto;
public record SubmissionRequest(Long assignmentId,String studentEmail,String fileUrl,String fileName,String fileSize){}
