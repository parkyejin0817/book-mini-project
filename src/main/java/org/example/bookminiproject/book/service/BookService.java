package org.example.bookminiproject.book.service;

import lombok.RequiredArgsConstructor;
import org.example.bookminiproject.book.domain.Book;
import org.example.bookminiproject.book.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookrepo;


    // 새 Book 데이터 저장 or 수정할 때도 사용
    public Book save(Book book) {
        return bookrepo.save(book);
    }

    // 모든 책 목록 가져오기
    public List<Book> findAll() {
        return bookrepo.findAll();
    }

    // id로 책 삭제
    public void delete(Long id) {
        bookrepo.deleteById(id);
    }

    // 기존 데이터 불러와 값 바꾸고 save()로 덮어쓰기
    public Book update(Book book) {
        return bookrepo.save(book);

    }

    // Id 상세보기
    public Book findById(Long id) {
        return bookrepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException
                        ("Error: " + id + "는 없는 ID 입니다."));
    }



}
