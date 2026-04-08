package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_correct_boolean() {
        //case1
        assertEquals(true, team.equals(team));
        //case2
        assertEquals(false, team.equals(0));
        //case3
        team.setName("a");
        team.addMember("a");
        Team teamTT = new Team("a");
        teamTT.addMember("a");
        Team teamTF = new Team("a");
        teamTF.addMember("b");
        Team teamFT = new Team("b");
        teamFT.addMember("a");
        Team teamFF = new Team("b");
        teamFF.addMember("b");
        assertEquals(true, team.equals(teamTT));
        assertEquals(false, team.equals(teamTF));
        assertEquals(false, team.equals(teamFT));
        assertEquals(false, team.equals(teamFF));
    }

    @Test
    public void hashCode_returns_correct_int(){
        Team t = new Team("cs156");
        t.addMember("yuhang");
        int result = t.hashCode();
        int expectedResult = -709100113;
        assertEquals(expectedResult,result);
    }

}
