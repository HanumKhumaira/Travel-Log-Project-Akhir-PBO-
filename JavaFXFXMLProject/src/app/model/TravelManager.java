package app.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TravelManager {

    public void addTravel(PersonalTravel t) {
        String sql = "INSERT INTO travels (travel_type, name, travel_date, place, duration, mood, weather, expectation, reality, rating, note, photo_path) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        
        try (Connection conn = DatabaseKoneksi.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, t.getTravelType());
            pstmt.setString(2, t.getName());
            pstmt.setString(3, t.getDate());
            pstmt.setString(4, t.getPlace());
            pstmt.setString(5, t.getTravelDuration());
            pstmt.setString(6, t.getMood());
            pstmt.setString(7, t.getWeather());
            pstmt.setString(8, t.getExpectation());
            pstmt.setString(9, t.getReality());
            pstmt.setInt(10, t.getRating());
            pstmt.setString(11, t.getNote());
            pstmt.setString(12, t.getPhotoPath());
            
            pstmt.executeUpdate();
            System.out.println("✓ Journal berhasil disimpan ke database!");
        } catch (SQLException e) {
            System.err.println("✗ Error saat menyimpan: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Get all travels as ArrayList (untuk photo display)
    public ArrayList<PersonalTravel> getAllTravels() {
        ArrayList<PersonalTravel> travels = new ArrayList<>();
        String sql = "SELECT * FROM travels ORDER BY id ASC";

        try (Connection conn = DatabaseKoneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                PersonalTravel t = new PersonalTravel();
                t.setTravelType(rs.getString("travel_type"));
                t.setName(rs.getString("name"));
                t.setDate(rs.getString("travel_date"));
                t.setPlace(rs.getString("place"));
                t.setTravelDuration(rs.getString("duration"));
                t.setMood(rs.getString("mood"));
                t.setWeather(rs.getString("weather"));
                t.setExpectation(rs.getString("expectation"));
                t.setReality(rs.getString("reality"));
                t.setRating(rs.getInt("rating"));
                t.setNote(rs.getString("note"));
                t.setPhotoPath(rs.getString("photo_path"));
                travels.add(t);
            }
        } catch (SQLException e) {
            System.err.println("✗ Error saat mengambil data: " + e.getMessage());
            e.printStackTrace();
        }

        return travels;
    }

    public String showAll() {
        ArrayList<PersonalTravel> travels = getAllTravels();

        if (travels.isEmpty()) return "No journals yet... Let's go exploring and have a blast! 🌍✈️\n";

        StringBuilder sb = new StringBuilder();
        sb.append(getMoodSummary(travels));
        sb.append("\n\n");
        
        for (int i = 0; i < travels.size(); i++) {
            sb.append("[#").append(i).append("] ").append(travels.get(i).toString());
        }
        return sb.toString();
    }

    private String getMoodSummary(ArrayList<PersonalTravel> travels) {
        if (travels.isEmpty()) return "";
        
        Map<String, Integer> moodCount = new HashMap<>();
        for (PersonalTravel t : travels) {
            String mood = t.getMood();
            if (mood != null && !mood.isEmpty()) {
                moodCount.put(mood, moodCount.getOrDefault(mood, 0) + 1);
            }
        }
        
        if (moodCount.isEmpty()) return "";
        
        String topMood = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : moodCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                topMood = entry.getKey();
            }
        }
        
        int percentage = (maxCount * 100) / travels.size();
        
        StringBuilder sb = new StringBuilder();
        sb.append("  ✨ Adventure Recap ✨").append(System.lineSeparator());
        sb.append("  Wow, you've been ").append(topMood).append(" ").append(percentage)
          .append("% of the time! 🌟").append(System.lineSeparator());
        sb.append("  Go record more of those amazing journeys! ✈️").append(System.lineSeparator());
        sb.append("  Total memories captured: ").append(travels.size()).append(System.lineSeparator());
        
        return sb.toString();
    }

    public boolean deleteTravel(int index) {
        String findIdSql = "SELECT id FROM travels ORDER BY id ASC LIMIT 1 OFFSET ?";
        String deleteSql = "DELETE FROM travels WHERE id = ?";

        try (Connection conn = DatabaseKoneksi.getConnection()) {
            int realId = -1;
            try (PreparedStatement pstmt = conn.prepareStatement(findIdSql)) {
                pstmt.setInt(1, index);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) realId = rs.getInt("id");
            }

            if (realId != -1) {
                try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                    pstmt.setInt(1, realId);
                    pstmt.executeUpdate();
                    System.out.println("✓ Journal #" + index + " berhasil dihapus!");
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("✗ Error saat menghapus: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public int getTotalJournals() {
        String sql = "SELECT COUNT(*) FROM travels";
        try (Connection conn = DatabaseKoneksi.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("✗ Error saat menghitung: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }
}