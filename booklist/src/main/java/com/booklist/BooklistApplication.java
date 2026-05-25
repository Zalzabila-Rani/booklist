package com.booklist;

import com.booklist.entity.Book;
import com.booklist.entity.BookStatus;
import com.booklist.entity.User;
import com.booklist.repository.BookRepository;
import com.booklist.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BooklistApplication {

    public static void main(String[] args) {
        SpringApplication.run(BooklistApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, BookRepository bookRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                // Buat User 1
                User user1 = new User("zalza", passwordEncoder.encode("zalza123"), "ROLE_PEMBACA");
                userRepository.save(user1);

                // Buat User 2
                User user2 = new User("caca", passwordEncoder.encode("caca123"), "ROLE_PEMBACA");
                userRepository.save(user2);

                // Buat Data Buku untuk User 1
                Book book1 = new Book("Atomic Habits", "James Clear", "Self-Help", 
                    "Buku tentang bagaimana membangun kebiasaan baik dan menghilangkan kebiasaan buruk.", 
                    "https://covers.openlibrary.org/b/id/10521270-L.jpg", BookStatus.COMPLETED, user1);
                bookRepository.save(book1);

                Book book2 = new Book("The Pragmatic Programmer", "David Thomas, Andrew Hunt", "Programming", 
                    "Panduan klasik untuk software engineering.", 
                    "https://covers.openlibrary.org/b/id/11495201-L.jpg", BookStatus.READING, user1);
                bookRepository.save(book2);

                // Buat Data Buku untuk User 2
                Book book3 = new Book("Sapiens", "Yuval Noah Harari", "History", 
                    "Sejarah singkat umat manusia.", 
                    "https://covers.openlibrary.org/b/id/8282386-L.jpg", BookStatus.WANT_TO_READ, user2);
                bookRepository.save(book3);
                
                Book book4 = new Book("Clean Code", "Robert C. Martin", "Programming", 
                    "Cara menulis kode yang bersih dan mudah dipelihara.", 
                    "https://covers.openlibrary.org/b/id/8259466-L.jpg", BookStatus.READING, user2);
                bookRepository.save(book4);

                System.out.println("✅ Data awal berhasil ditambahkan ke database!");
            }
        };
    }
}
