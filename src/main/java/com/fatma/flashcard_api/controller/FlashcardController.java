package com.fatma.flashcard_api.controller;

import com.fatma.flashcard_api.entity.Flashcard;
import com.fatma.flashcard_api.service.FlashcardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flashcards")
public class FlashcardController {

    // Adım 4'te yazdığımız Service (Beyin) katmanını buraya çağırıyoruz.
    private final FlashcardService flashcardService;

    // Dependency Injection (Bağımlılık Enjeksiyonu)
    public FlashcardController(FlashcardService flashcardService) {
        this.flashcardService = flashcardService;
    }

    // 1. Dışarıdan gelen veriyle yeni kelime kaydetme (POST İsteği)
    @PostMapping
    public Flashcard addFlashcard(@RequestBody Flashcard flashcard) {
        return flashcardService.addFlashcard(flashcard);
    }

    // 2. Veri tabanındaki tüm kelimeleri dışarıya gönderme (GET İsteği)
    @GetMapping
    public List<Flashcard> getAllFlashcards() {
        return flashcardService.getAllFlashcards();
    }

    // 3. Dışarıdan gelen ID'ye göre kelime silme (DELETE İsteği)
    @DeleteMapping("/{id}")
    public void deleteFlashcard(@PathVariable Long id) {
        flashcardService.deleteFlashcard(id);
    }
    // 4. Dışarıdan gelen ID ve yeni veriyle kelime güncelleme (PUT İsteği)
    @PutMapping("/{id}")
    public Flashcard updateFlashcard(@PathVariable Long id, @RequestBody Flashcard flashcard) {
        return flashcardService.updateFlashcard(id, flashcard);
    }
    // 5. Kelimeye göre arama yapma (GET İsteği)
    @GetMapping("/search/{word}")
    public Flashcard searchByWord(@PathVariable String word) {
        // Adresten (URL) gelen {word} değişkenini alıp Service katmanına yolluyoruz
        return flashcardService.getFlashcardByWord(word);
    }

}