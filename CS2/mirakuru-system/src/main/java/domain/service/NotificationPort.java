package domain.service;

import com.team.arrow.domain.affected.entity.Affected;

public interface NotificationPort {
    void notifyHighThreat(Affected affected);
    void notifyStatusChange(Affected affected);
    void notifyTeam(String message);
}
