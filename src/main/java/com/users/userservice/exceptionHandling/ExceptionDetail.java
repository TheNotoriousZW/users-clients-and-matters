package com.users.userservice.exceptionHandling;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@AllArgsConstructor
@Setter
@Getter
public class ExceptionDetail {

    private String title;
    private String description;
    private String status;
    private String code;

}
