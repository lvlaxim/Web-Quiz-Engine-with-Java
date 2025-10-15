package engine.service;

import org.springframework.stereotype.Component;

@Component
public class IdProvider {

    private int id = 0;

    public int getNextId() {
        return id++;
    }

}
