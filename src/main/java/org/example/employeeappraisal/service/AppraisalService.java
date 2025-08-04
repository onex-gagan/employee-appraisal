package org.example.employeeappraisal.service;
import org.example.employeeappraisal.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class AppraisalService {
    public double calculateAppraisal(Employee emp) {
        double score = 0.0;

        // 🔹 Tickets Resolved (normalized to 100 max tickets = 25%)
        int resolved = emp.getTicketsResolved();
        double ticketResolvedScore = Math.min(resolved, 100) * 0.25;
        score += ticketResolvedScore;

        // 🔸 Tickets Overdue (max -10%)
        int overdue = emp.getTicketsOverdue();
        double overduePenalty = Math.min(overdue * 0.5, 10); // Each overdue ticket reduces 0.5%
        score -= overduePenalty;

        // 🔹 Self Rating (1–5 mapped to 0–10%)
        double selfRatingScore = Math.min(emp.getSelfRating(), 5.0) * 2.0;
        score += selfRatingScore;

        // 🔹 Manager Rating (1–5 mapped to 0–25%)
        double managerRatingScore = Math.min(emp.getManagerRating(), 5.0) * 5.0;
        score += managerRatingScore;

        // 🔹 Time Since Last Appraisal (max 10%)
        int months = emp.getMonthsSinceLastAppraisal();
        double timeScore = Math.min(months * 1.0, 10.0);
        score += timeScore;

        // 🔹 Compensation-Based Penalty or Bonus (CTC based)
        double ctc = emp.getAnnualPackage();
        if (ctc < 800000) {
            score += 5.0; // Lower salary → more room for hike
        } else if (ctc > 2000000) {
            score -= 5.0; // High earners → stricter hikes
        }

        // 🔴 Disciplinary Action: Heavy penalty
        if (emp.isHadDisciplinaryAction()) {
            score -= 15.0;
        }

        // 🟢 Extra Office Activities: Bonus
        if (emp.isParticipatedInExtraActivities()) {
            score += 5.0;
        }

        // Round off the final score to percentage (e.g., 0 to 100%)
        double finalScore = Math.max(0, Math.min(score, 100));

        // 🔁 Scale to appraisal % range (e.g., 5% to 30% max)
        double minHike = 5.0;
        double maxHike = 50.0;
        double hike = minHike + ((finalScore / 100.0) * (maxHike - minHike));

        return Math.round(hike * 100.0) / 100.0; // round to 2 decimals
    }
}
