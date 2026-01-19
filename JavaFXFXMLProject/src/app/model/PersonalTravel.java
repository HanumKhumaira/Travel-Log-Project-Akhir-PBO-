package app.model;

public class PersonalTravel {
    private String travelType, name, date, place, travelDuration, mood, weather, expectation, reality, note, photoPath;
    private int rating;

    // ===== GETTER & SETTER =====
    public String getTravelType() { return travelType; }
    public void setTravelType(String travelType) { this.travelType = travelType; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }

    public String getTravelDuration() { return travelDuration; }
    public void setTravelDuration(String travelDuration) { this.travelDuration = travelDuration; }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }

    public String getWeather() { return weather; }
    public void setWeather(String weather) { this.weather = weather; }

    public String getExpectation() { return expectation; }
    public void setExpectation(String expectation) { this.expectation = expectation; }

    public String getReality() { return reality; }
    public void setReality(String reality) { this.reality = reality; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.lineSeparator());
        sb.append("  ✦  ").append(name == null ? "" : name).append("  ✦").append(System.lineSeparator());
        sb.append(System.lineSeparator());

        String fmt = "  %-14s  :  %s" + System.lineSeparator();
        sb.append(String.format(fmt, "Type", travelType == null ? "" : travelType));
        sb.append(String.format(fmt, "Date", date == null ? "" : date));
        sb.append(String.format(fmt, "Place", place == null ? "" : place));
        sb.append(String.format(fmt, "Duration", travelDuration == null ? "" : travelDuration));
        sb.append(String.format(fmt, "Mood", mood == null ? "" : mood));
        sb.append(String.format(fmt, "Weather", weather == null ? "" : weather));
        
        sb.append(System.lineSeparator());
        sb.append(String.format(fmt, "Expectation", expectation == null || expectation.isEmpty() ? "—" : expectation));
        sb.append(String.format(fmt, "Reality", reality == null || reality.isEmpty() ? "—" : reality));
        
        sb.append(System.lineSeparator());
        String stars = "★".repeat(Math.max(0, Math.min(5, rating))) + "☆".repeat(Math.max(0, 5 - rating));
        sb.append(String.format(fmt, "Rating", stars));
        sb.append(String.format(fmt, "Note", note == null ? "" : note));
        
        if (photoPath != null && !photoPath.isEmpty()) {
            sb.append(String.format(fmt, "Photo", photoPath));
        }

        sb.append(System.lineSeparator());
        sb.append("  " + "─".repeat(56)).append(System.lineSeparator());
        sb.append(System.lineSeparator());
        return sb.toString();
    }
}
