package me.saurav.eshorts.service;

import java.util.Collections;

import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class UserDetailsServiceImpl implements UserDetailsService {
    private final MongoTemplate mongoTemplate;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Query query = new Query(Criteria.where("_id").is(username));
        query.fields()
                .include("password")
                .include("_id");

        Document res = mongoTemplate.findOne(query, Document.class, "user");
        if (res == null)
            throw new UsernameNotFoundException("user does not exit");

        User user = new User(res.getString("_id"), res.getString("password"), Collections.emptyList());

        return user;

    }

}
