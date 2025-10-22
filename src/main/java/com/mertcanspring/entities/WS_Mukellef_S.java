package com.mertcanspring.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

@Entity
@Table(name = "WS_Mukellef_S", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WS_Mukellef_S {


    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY) //veritabanını düzenleyene kadar metot iptal.
    @Column(name = "id")
    @JsonProperty("id")
    private int id;

    @Column(name = "tckn")
    @JsonProperty("tckn")
    private String tckn;

    @Column(name = "first_name")
    @JsonProperty("first_name")
    private String firstName;

    @Column(name = "last_name")
    @JsonProperty("last_name")
    private String lastName;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "date_of_birth")
    @JsonProperty("date_of_birth")
    private Date dateOfBirth;

    @Column(name = "place_of_birth")
    @JsonProperty("place_of_birth")
    private String placeOfBirth;

    @Column(name = "gender")
    @JsonProperty("gender")
    private String gender;

    @Column(name = "status")
    @JsonProperty("status")
    private String status;
}
