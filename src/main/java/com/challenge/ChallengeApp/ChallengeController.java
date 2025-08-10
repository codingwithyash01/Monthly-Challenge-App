package com.challenge.ChallengeApp;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.*;

@RestController
public class ChallengeController {

private ChallengeService challengeService;

public ChallengeController(ChallengeService challengeService){
    this.challengeService = challengeService;
}

    @GetMapping("/challenges")
    public ResponseEntity<List<Challenge>> getAllChallenges(){
        return new ResponseEntity<>(challengeService.getAllChallenges(), HttpStatus.OK);
    }

    @PostMapping("/challenges")
 public ResponseEntity<String> addChallenge(@RequestBody Challenge challenge){
        boolean isChallengeAdded = challengeService.addChallenge(challenge);
        if(isChallengeAdded) return new ResponseEntity<>("Challenge added successfully", HttpStatus.OK);
        else return new ResponseEntity<>("Challenge not added successfully", HttpStatus.NOT_FOUND);
    }
    @GetMapping("/challenges/{month}")
    public ResponseEntity<Challenge> getAChallenges(@PathVariable String month){
        Challenge challenge = challengeService.getChallenge(month);
        if(challenge!= null) return new ResponseEntity<>(challenge, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping("/challenges/{id}")
    public ResponseEntity<String> updateChallenge(@PathVariable Long id, @RequestBody Challenge updatedChallenge){
    boolean isUpdated = challengeService.updateChallenge(id, updatedChallenge);
        if(isUpdated) return new ResponseEntity<>("Challenge updated successfully", HttpStatus.OK);
        else return new ResponseEntity<>("Challenge not updated successfully", HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/challenges")
    public ResponseEntity<String> deleteChallenge(@PathVariable Long id){
    boolean isDeleted = challengeService.deleteChallenge(id);
        if(isDeleted) return new ResponseEntity<>("Challenge deleted successfully", HttpStatus.OK);
        else return new ResponseEntity<>("Challenge not deleted successfully", HttpStatus.NOT_FOUND);
    }
}
