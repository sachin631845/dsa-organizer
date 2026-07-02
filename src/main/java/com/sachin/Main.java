package com.sachin;

import com.sachin.service.OrganizerService;

public class Main {

    public static void main(String[] args) throws Exception {

        OrganizerService organizer =
                new OrganizerService();

        organizer.organizeLatestProblem();

    }

}