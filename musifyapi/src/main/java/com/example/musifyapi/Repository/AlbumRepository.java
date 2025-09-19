package com.example.musifyapi.Repository;

import com.example.musifyapi.Document.Album;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlbumRepository extends MongoRepository<Album,String> {
}
