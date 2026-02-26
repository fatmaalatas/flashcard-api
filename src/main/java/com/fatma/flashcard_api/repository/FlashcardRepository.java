package com.fatma.flashcard_api.repository;//veri erişim katmanı

import com.fatma.flashcard_api.entity.Flashcard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//springe , bu benim tablom sen bunun temel veri tabanı işlemlerini hallet deriz
//spring arka planda bu interface i okuyarak gerekli sql kodlarını otomatik doldurur


@Repository//bu dosya veritabanıyla konuşacak
public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {


//Bu satır Spring Boot'a tam olarak şunu söylüyor:
// "Benim Flashcard adında bir tablom var ve kimlik numarası
// Long tipinde. Lütfen JpaRepository içindeki bütün o hazır veri tabanı
// işlemlerini bu tablo için kullanıma hazır hale getir."

    // Spring Boot bu isme bakıp SQL sorgusunu kendi üretecek!
    Flashcard findByEnglishWord(String englishWord);

}