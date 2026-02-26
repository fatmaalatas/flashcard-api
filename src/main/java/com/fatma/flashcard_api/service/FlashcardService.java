package com.fatma.flashcard_api.service;//business logic katmanı

import com.fatma.flashcard_api.entity.Flashcard;
import com.fatma.flashcard_api.repository.FlashcardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlashcardService {

    // Adım 3'te oluşturduğumuz Repository'yi buraya çağırıyoruz.
    private final FlashcardRepository flashcardRepository;

    // Dependency Injection (Bağımlılık Enjeksiyonu)
    public FlashcardService(FlashcardRepository flashcardRepository) {
        this.flashcardRepository = flashcardRepository;
    }

    // 1. Yeni Kelime Ekleme Metodu
    public Flashcard addFlashcard(Flashcard flashcard) {
        // İleride buraya "Eğer bu kelime zaten varsa hata ver" gibi kurallar ekleyeceğiz.
        // Şimdilik doğrudan Repository'ye "bunu kaydet" diyoruz.
        return flashcardRepository.save(flashcard);
    }

    // 2. Tüm Kelimeleri Listeleme Metodu
    public List<Flashcard> getAllFlashcards() {
        return flashcardRepository.findAll();
    }

    // 3. ID'ye Göre Kelime Silme Metodu
    public void deleteFlashcard(Long id) {
        // Repository'deki hazır silme yeteneğini kullanıyoruz
        flashcardRepository.deleteById(id);
    }
    // 4. ID'ye Göre Kelime Güncelleme Metodu
    public Flashcard updateFlashcard(Long id, Flashcard newFlashcardDetails) {
        // Önce veri tabanında bu ID'ye sahip kelimeyi buluyoruz.
        // Eğer bulamazsa hata fırlatıyor (orElseThrow).
        Flashcard existingFlashcard = flashcardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kelime bulunamadı!"));

        // Yeni gelen bilgileri, eski kelimenin üzerine yazıyoruz (Lombok'un Set metodları sayesinde)
        existingFlashcard.setEnglishWord(newFlashcardDetails.getEnglishWord());
        existingFlashcard.setTurkishMeaning(newFlashcardDetails.getTurkishMeaning());
        existingFlashcard.setExampleSentence(newFlashcardDetails.getExampleSentence());

        // Güncellenmiş haliyle veri tabanına tekrar kaydediyoruz
        return flashcardRepository.save(existingFlashcard);
    }

        // 5. İngilizce Kelimeye Göre Özel Arama Metodu
        public Flashcard getFlashcardByWord(String word) {
            // Depodaki (Repository) az önce yazdığımız yeteneği çağırıyoruz
            return flashcardRepository.findByEnglishWord(word);
        }
    }
