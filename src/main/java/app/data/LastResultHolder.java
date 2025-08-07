package app.data;

import app.enums.ResultEnum;

import java.util.LinkedList;
import java.util.stream.Collectors;

public abstract class LastResultHolder {
    protected final LinkedList<ResultEnum> lastResults;

    public LastResultHolder() {
        lastResults = new LinkedList<>();
    }

    protected void addResult(ResultEnum result) {
        if (lastResults.size() == 3) {
            lastResults.removeLast();
        }
        lastResults.add(result);
    }

    protected String getLastResults() {
        return lastResults.stream()
                .map(Enum::name)
                .collect(Collectors.joining());
    }
}
