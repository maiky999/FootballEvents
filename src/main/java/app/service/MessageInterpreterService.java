package app.service;

import app.data.Stats;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class MessageInterpreterService {
    private final ObjectMapper mapper;
    private final BufferedReader reader;
    private final Map<String, Stats> statistics;

    public MessageInterpreterService(String messageFile) {
        mapper = new ObjectMapper();
        statistics = new HashMap<>();

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(messageFile);
        if (inputStream != null) {
            reader = new BufferedReader(new InputStreamReader(inputStream));
        } else {
            throw new RuntimeException("File not found");
        }
    }
    public void process() throws IOException {
        String serviceMessage;
        while ((serviceMessage = reader.readLine()) != null) {
            JsonNode json = mapper.readTree(serviceMessage);
            String serviceType = json.get("type").asText();

            switch (serviceType) {
                case "RESULT":
                    handleResult(json);
                    break;
                case "GET_STATISTICS":
                    handleStatistics(json);
                    break;
            }
        }
    }

    private void handleResult(JsonNode json) {
        JsonNode result = json.get("result");
        String homeTeam = result.get("home_team").asText();
        String awayTeam = result.get("away_team").asText();
        int homeScore = result.get("home_score").asInt();
        int awayScore = result.get("away_score").asInt();

        statistics.putIfAbsent(homeTeam, new Stats(homeTeam));
        statistics.putIfAbsent(awayTeam, new Stats(awayTeam));

        Stats homeTeamStats = statistics.get(homeTeam);
        homeTeamStats.update(homeScore, awayScore);
        Stats awayTeamStats = statistics.get(awayTeam);
        awayTeamStats.update(awayScore, homeScore);

        System.out.println(homeTeamStats.getResult());
        System.out.println(awayTeamStats.getResult());
    }

    private void handleStatistics(JsonNode json) {
        JsonNode teams = json.get("get_statistics").get("teams");
        teams.forEach(teamNode -> {
            String team = teamNode.asText();
            Stats teamStats = statistics.getOrDefault(team, new Stats(team));
            System.out.println(teamStats.getStatistics());
        });
    }
}
