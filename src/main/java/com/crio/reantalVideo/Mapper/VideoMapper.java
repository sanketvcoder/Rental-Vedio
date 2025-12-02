package com.crio.reantalVideo.Mapper;

import com.crio.reantalVideo.Model.Video;
import com.crio.reantalVideo.DTO.VideoDTO;

public class VideoMapper {
    public static Video toEntity(VideoDTO dto) {
        if (dto == null) return null;
        Video v = new Video();
        v.setId(dto.getId());
        v.setTitle(dto.getTitle());
        v.setDirector(dto.getDirector());
        v.setGenre(dto.getGenre());
        v.setAvailable(dto.isAvailable());
        return v;
    }

    public static VideoDTO toDTO(Video v) {
        if (v == null) return null;
        VideoDTO dto = new VideoDTO();
        dto.setId(v.getId());
        dto.setTitle(v.getTitle());
        dto.setDirector(v.getDirector());
        dto.setGenre(v.getGenre());
        dto.setAvailable(v.isAvailable());
        return dto;
    }
}
