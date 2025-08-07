package app.data;

import app.enums.ResultEnum;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Stats extends LastResultHolder{

    private final String teamName;
    private int playedEvents;
    private int sumOfGainedPoints;
    private int sumOfGoalsScored;
    private int sumOfGoalsConceded;
    public Stats(String teamName) {
        this.teamName = teamName;
        this.playedEvents = 0;
        this.sumOfGainedPoints = 0;
        this.sumOfGoalsScored = 0;
        this.sumOfGoalsConceded = 0;
    }

    public void update(int goalsScored, int goalsConceded) {
        playedEvents++;
        sumOfGoalsScored += goalsScored;
        sumOfGoalsConceded += goalsConceded;
        if (goalsScored > goalsConceded) {
            addResult(ResultEnum.W);
            sumOfGainedPoints += 3;
        } else if (goalsScored == goalsConceded) {
            addResult(ResultEnum.D);
            sumOfGainedPoints += 1;
        } else {
            addResult(ResultEnum.L);
        }
    }

    public String getResult() {
       return String.format("%s %s %s %s %s", teamName, playedEvents, sumOfGainedPoints,
               sumOfGoalsScored, sumOfGoalsConceded);
    }

    public String getStatistics() {
        return String.format("%s %s %s %s %s %s %s", teamName, getLastResults(), getAvgGoals(), playedEvents, sumOfGainedPoints,
                sumOfGoalsScored, sumOfGoalsConceded);
    }

    public double getAvgGoals() {
        if (playedEvents != 0) {
            BigDecimal avgGoals = BigDecimal.valueOf((sumOfGoalsScored + sumOfGoalsConceded) / playedEvents);
            avgGoals = avgGoals.setScale(2, RoundingMode.HALF_UP);
            return avgGoals.doubleValue();
        } else {
            return 0.0;
        }
    }
}
