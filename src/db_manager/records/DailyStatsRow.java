package db_manager.records;

import java.util.Date;

public record DailyStatsRow(Date date, double calories, double protein, double carbs,
                            double weight_lb) {
}
