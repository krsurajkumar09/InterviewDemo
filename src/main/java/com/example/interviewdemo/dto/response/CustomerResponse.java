package com.example.interviewdemo.dto.response;//package com.example.interviewdemo.dto.response;
//
//
//import lombok.Builder;
//import lombok.Data;
//
//@Builder
//@Data
//public class CustomerResponse {
//        private Long id;
//        private String firstname;
//        private String lastname;
//        private String email;
//    }
//}



import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}

