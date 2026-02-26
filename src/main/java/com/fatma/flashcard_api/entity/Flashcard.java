package com.fatma.flashcard_api.entity;//bu paketin içinde veri tabanındaki tablomuzu temsil edecek sınıfı ekliyoruz

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity//git flash card tablosu oluştur der
//getter setterler , hazır kodlar için bu üçü:
@Data
@NoArgsConstructor
@AllArgsConstructor

//veri tabanı tablosunu temsil eden sınıfımız:
public class Flashcard {
    @Id//primary key id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//id otomatik arttırır elimizle girmemize gerek kalmaz
    private Long id;

    private String englishWord;

    private String turkishMeaning;

    private String exampleSentence;
}
