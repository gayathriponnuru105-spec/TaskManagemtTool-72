package com.TaskManagementTool_b72.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.TaskManagementTool_b72.Entity.Attachment;
import com.TaskManagementTool_b72.Repository.AttachmentRepository;

@Service
public class AttachmentService {
	
	@Autowired
	private AttachmentRepository attachmentRepo;
	
	@Autowired
	private Cloudinary cloudinary;
	
	public Attachment upload(Long issueId,MultipartFile file,String uploadBy) {
		validateFile(file);
		
		try {
			
			Map<String,Object>uploadOption= new HashMap<>();
			
			uploadOption.put("resource_type", "auto");
			
			Map uploadResult= cloudinary.uploader().upload(file.getBytes(),uploadOption);
			Attachment att = new Attachment();
			att.setIssueId(issueId);
			att.setFileName(file.getOriginalFilename());
			att.setFileContentType(file.getContentType());
            att.setSizeBytes(file.getSize());
            att.setCloudinaryId(uploadResult.get("cloudinary_id").toString());
            att.setStoragePath(uploadResult.get("cloudinary_id").toString());
            att.setUploadedBy(uploadBy);
            
            return attachmentRepo.save(att);
			
		}catch(Exception e) {
			throw new RuntimeException("/file upload failed");
		}
		
	}
public List<Attachment>getfileByIssueId(Long issueId){
	
	return attachmentRepo.findByIssue(issueId);
	}
private void validateFile(MultipartFile file) {
	
	if(file.isEmpty()) {
		throw new RuntimeException("file can not empty");
	}
	long Max=5*1024*1024;
	if(file.getSize()>Max) {
		throw new RuntimeException("Max file size is 5 mb");
	}
	List<String>allowed=Arrays.asList("image/png","image/jpg","application/pdf","text/plain","text/doc");
 if(allowed.contains(file.getContentType()));
 throw new RuntimeException("Invalid file format");
}
}
