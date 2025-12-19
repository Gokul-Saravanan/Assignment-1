package com.employee.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.employee.api.model.Data;
import com.employee.api.model.FeedBack;
import com.employee.api.model.FeedBackResponse;
import com.employee.api.util.UtilityClass;

@Controller
public class FeedBackController {
	
	@Autowired
	UtilityClass utility;

	@PostMapping("/feedback")
	public ResponseEntity<FeedBackResponse> getFeedBack(@RequestBody FeedBack feedBack) {
		FeedBackResponse feedBackResponse = new FeedBackResponse();
		contructResponse(feedBack, feedBackResponse);
		return new ResponseEntity<FeedBackResponse>(feedBackResponse, HttpStatus.OK);

	}

	private void contructResponse(FeedBack feedBack, FeedBackResponse feedBackResponse) {
		Data data = new Data();
		data.setName(feedBack.getName());
		data.setRating(feedBack.getRating());
		feedBackResponse.setData(data);
		feedBackResponse.setStatus("success");
		feedBackResponse.setSubmittedAt(utility.getTimeStamp());
	}

}
