package lotto;

import java.util.*;

public class Result {
    private final EnumMap<Rank, Integer> counts = new EnumMap<>(Rank.class);

    public Result() {
        for(Rank r : Rank.values()){
            counts.put(r,0);
        }
    }

    public void add(Rank rank) {
        if(rank == null) return; // 미집계 등수 제외
        counts.put(rank, counts.get(rank) + 1);
    }

    public Map<Rank, Integer> asMap() {
        return  Collections.unmodifiableMap(counts);
    }

    public long totalPrize() {
        long sum = 0;
        for(Rank r : Rank.values()){
            sum += (long)r.prize() * counts.get(r);
        }
        return sum;
    }

    public double yieldPercent(long spent) {
        if(spent <= 0) return 0.0;
        double rate = (totalPrize() / (double)spent) * 100.0;
        return Math.round(rate*10) / 10.0; //소수점 둘째 반올림
    }
}
