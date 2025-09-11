package com.FitnessTracker.ServerSide.repository;

import com.FitnessTracker.ServerSide.entity.User;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBMapper;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBQueryExpression;
import com.amazonaws.services.dynamodbv2.datamodeling.DynamoDBScanExpression;
import com.amazonaws.services.dynamodbv2.datamodeling.PaginatedScanList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    Logger logger = LoggerFactory.getLogger(UserRepository.class);

    private final DynamoDBMapper dynamoDBMapper;

    public UserRepository(DynamoDBMapper dynamoDBMapper) {
        this.dynamoDBMapper = dynamoDBMapper;
    }

    public void save(User user) {
        dynamoDBMapper.save(user);
    }

    public User findById(String userId) {
        return dynamoDBMapper.load(User.class, userId);
    }

    public List<User> findAll() {
        DynamoDBScanExpression scanExp = new DynamoDBScanExpression();
        PaginatedScanList<User> result = dynamoDBMapper.scan(User.class, scanExp);
        return new ArrayList<>(result);
    }

    public List<String> findAllUserIds() {
        List<User> users = findAll();
        List<String> userIds = new ArrayList<>();
        for (User user : users) {
            userIds.add(user.getUserId());
        }
        return userIds;
    }

    public void update(User user) {
        dynamoDBMapper.save(user);
    }

    public Optional<User> findByUsername(String username) {
        User userKey = new User();
        userKey.setUsername(username);

        DynamoDBQueryExpression<User> query = new DynamoDBQueryExpression<User>()
                .withHashKeyValues(userKey);

        List<User> result = dynamoDBMapper.query(User.class, query);
        return result.stream().findFirst();
    }

    public void delete(User user) {
        dynamoDBMapper.delete(user);
    }

    public User findByEmail(String email) {
        DynamoDBScanExpression scanExp = new DynamoDBScanExpression();
        PaginatedScanList<User> result = dynamoDBMapper.scan(User.class, scanExp);

        logger.info("Scanning for user with email: " + email);

        for (User user : result) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        logger.info("No user found with email: " + email);
        return null;
    }
}