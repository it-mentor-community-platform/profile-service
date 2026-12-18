package com.itmentorcommunityplatform.profileservice.mapper;


import com.itmentorcommunityplatform.profileservice.domain.Project;
import com.itmentorcommunityplatform.profileservice.dto.AchievementData;
import com.itmentorcommunityplatform.profileservice.dto.ProjectData;
import com.itmentorcommunityplatform.profileservice.dto.event.ProjectCreatedEvent;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    @Mapping(target = "id", ignore = true)
    Project projectCreatedEvent(ProjectCreatedEvent projectCreatedEvent);

    @Mapping(target = "id", ignore = true)
    Project projectData(ProjectData projectData);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "authorTelegramUserId", target = "telegramUserId")
    AchievementData achievementData(ProjectCreatedEvent projectCreatedEvent);
}
