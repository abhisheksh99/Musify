package com.example.musifyapi.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.musifyapi.Document.Album;
import com.example.musifyapi.Repository.AlbumRepository;
import com.example.musifyapi.controller.AlbumController;
import com.example.musifyapi.dto.AlbumListResponse;
import com.example.musifyapi.dto.AlbumRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final Cloudinary cloudinary;

    public Album addAlbum(AlbumRequest albumRequest) throws IOException {
        Map<String, Object> imageUploadResult = cloudinary.uploader()
                .upload(albumRequest.getImageFile().getBytes(),
                        ObjectUtils.asMap("resource_type", "image"));

        Album newAlbum = Album.builder()
                .name(albumRequest.getName())
                .desc(albumRequest.getDesc())
                .bgColour(albumRequest.getBgColor())
                .imageUrl(imageUploadResult.get("secure_url").toString())
                .build();

        return albumRepository.save(newAlbum);
    }

    public AlbumListResponse getAllAlbums(){
        return new AlbumListResponse(true,albumRepository.findAll());
    }

    public Boolean removeAlbum(String id){
        Album existingAlbum = albumRepository.findById(id).orElseThrow(()->new RuntimeException("Album not found"));
        albumRepository.delete(existingAlbum);
        return true;
    }
}
