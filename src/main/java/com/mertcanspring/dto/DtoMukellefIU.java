package com.mertcanspring.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoMukellefIU {

    @JsonProperty("tckn")
    @NotNull(message = "TCKN alanı null olamaz.")
    @NotEmpty(message = "TCKN alanı boş geçilemez.")
    @Size(min = 11, max = 11, message = "TCKN alanı 11 haneli olmalıdır.")
    private String tckn;

    @JsonProperty("first_name")
    @NotEmpty(message = "First name alanı boş bırakılamaz.")
    @NotNull(message = "First name alanı null olamaz.")
    @Size(min = 3, max = 25)
    private String firstName;

    @JsonProperty("last_name")
    @NotEmpty(message = "Last name alanı boş bırakılamaz.")
    @NotNull(message = "Last name alanı null olamaz.")
    @Size(min = 3, max = 25)
    private String lastName;

    @JsonProperty("date_of_birth")
    private Date dateOfBirth;

    @JsonProperty("place_of_birth")
    private String placeOfBirth;

    @JsonProperty("gender")
    @NotEmpty(message = "Gender alanı boş bırakılamaz.")
    @NotNull(message = "Gender alanı null olamaz.")
    @Size(min = 5, max = 6)
    private String gender;

    @JsonProperty("status")
    private String status;


}
