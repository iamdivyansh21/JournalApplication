package com.journalapplication.journalApp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.journalapplication.journalApp.entity.ConfigJournalAppEntity;
import com.journalapplication.journalApp.entity.User;

public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

}
