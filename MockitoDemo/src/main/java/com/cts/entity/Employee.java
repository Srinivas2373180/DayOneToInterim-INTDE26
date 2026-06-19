package com.cts.entity;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Employee 
{

    private Long id;
    private String name;
    private String email;
    private Double salary;

}
