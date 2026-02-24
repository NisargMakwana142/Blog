package com.example.Blog.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Blog.ServiceImpl.AuthServiceImpl;
import com.example.Blog.Util.Apiresponse;
import com.example.Blog.dto.LoginRequest;
import com.example.Blog.dto.RegisterRequest;



@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthServiceImpl authServiceImpl;
	@Autowired
	private Apiresponse<?> apiresponse;
	
	@PostMapping("/login")
    public ResponseEntity<Apiresponse<?>> login(@RequestBody LoginRequest request) {
        try {
            String message = authServiceImpl.login(
                    request.getEmail(),
                    request.getPassword()
            );
            
            LoginRequest loginRequest = new LoginRequest();
             loginRequest.setEmail(request.getEmail());
             loginRequest.setPassword(request.getPassword());

            return ResponseEntity.ok(
                    new Apiresponse()<>(true, message, loginRequest)
            );

        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new Apiresponse<?>(false, e.getMessage(), null));
        }
    }
 @PostMapping("/register")
 public ResponseEntity<Apiresponse<?>> register(@RequestBody RegisterRequest request) {
     try {
    	 
    	 RegisterRequest registerRequest = new RegisterRequest();
    	 registerRequest.setEmail(request.getEmail());
    	 registerRequest.setPassword(request.getPassword());
    	 registerRequest.setFirstName(request.getFirstName());
    	 registerRequest.setLastName(request.getLastName());
    	 
    	 
    	 
         authServiceImpl.register(request);
         return ResponseEntity.ok(
                 new Apiresponse()<?>(true, "User Registered Successfully", registerRequest)
         );
     } catch (RuntimeException e) {
         return ResponseEntity
                 .status(HttpStatus.BAD_REQUEST)
                 .body(new Apiresponse<?>(false, e.getMessage(), null));
     }
 }

}
