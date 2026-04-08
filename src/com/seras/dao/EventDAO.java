package com.seras.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import com.seras.util.DBConnection;

public class EventDAO {
	
	

	public void addEvent(String name, int resourceId, String date, String start, String end)
	        throws com.seras.exception.ScheduleConflictException {

	    try {
	        Connection conn = DBConnection.getConnection();

	        // 🔥 CHECK CONFLICT
	        String checkQuery = "SELECT * FROM events WHERE resource_id=? AND date=?";
	        PreparedStatement checkPs = conn.prepareStatement(checkQuery);

	        checkPs.setInt(1, resourceId);
	        checkPs.setString(2, date);

	        ResultSet rs = checkPs.executeQuery();

	        while (rs.next()) {

	            String existingStart = rs.getString("start_time");
	            String existingEnd = rs.getString("end_time");

	            // 🔥 OVERLAP LOGIC
	            if (!(end.compareTo(existingStart) <= 0 || start.compareTo(existingEnd) >= 0)) {
	                throw new com.seras.exception.ScheduleConflictException("Time slot conflict!");
	            }
	        }

	        // 🔥 INSERT IF SAFE
	        String query = "INSERT INTO events (event_name, resource_id, date, start_time, end_time) VALUES (?, ?, ?, ?, ?)";
	        PreparedStatement ps = conn.prepareStatement(query);

	        ps.setString(1, name);
	        ps.setInt(2, resourceId);
	        ps.setString(3, date);
	        ps.setString(4, start);
	        ps.setString(5, end);

	        ps.executeUpdate();

	    } catch (com.seras.exception.ScheduleConflictException e) {
	        throw e; // pass to UI
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	public java.util.ArrayList<String[]> getAllEvents() {

        java.util.ArrayList<String[]> list = new java.util.ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String query = "SELECT * FROM events";
            PreparedStatement ps = conn.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String[] row = new String[5];

                row[0] = String.valueOf(rs.getInt("id"));
                row[1] = rs.getString("event_name");
                row[2] = String.valueOf(rs.getInt("resource_id"));
                row[3] = rs.getString("date");
                row[4] = rs.getString("start_time") + " - " + rs.getString("end_time");

                list.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
	
	// 🔥 TOTAL EVENTS
	public int getTotalEvents() {

	    int count = 0;

	    try {
	        Connection conn = DBConnection.getConnection();

	        String query = "SELECT COUNT(*) FROM events";
	        PreparedStatement ps = conn.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            count = rs.getInt(1);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return count;
	}
	
	// 🔥 TODAY EVENTS
	public int getTodayEvents() {

	    int count = 0;

	    try {
	        Connection conn = DBConnection.getConnection();

	        String query = "SELECT COUNT(*) FROM events WHERE date = CURDATE()";
	        PreparedStatement ps = conn.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            count = rs.getInt(1);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return count;
	}
	
	// 🔥 MOST USED RESOURCE
	public String getMostUsedResource() {

	    String result = "N/A";

	    try {
	        Connection conn = DBConnection.getConnection();

	        String query = "SELECT resource_id, COUNT(*) as total FROM events GROUP BY resource_id ORDER BY total DESC LIMIT 1";
	        PreparedStatement ps = conn.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            result = "Resource ID: " + rs.getInt("resource_id");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}
}