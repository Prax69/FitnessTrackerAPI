package com.FitnessTracker.ServerSide.event;

import com.FitnessTracker.ServerSide.mapper.UniversalMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class GeneralEventListener {

    Logger logger = LoggerFactory.getLogger(GeneralEventListener.class);

    @Autowired
    private UniversalMapper mapper;

    @EventListener
    public void handleAnyEvent(Object event) {
        logger.info("Received event: " + event.getClass().getSimpleName());

    }
}
