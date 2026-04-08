package com.dao;

import java.sql.*;
import java.util.*;
import com.dto.Matchrequest;
import com.util.Dbutil;

public class Matchrequestdao {

    // ================= RECEIVED REQUESTS =================
    public List<Matchrequest> getRequests(int receiverId) {

        List<Matchrequest> list = new ArrayList<>();

        String sql =
            "SELECT mr.id, s.name AS sendername, mr.status " +
            "FROM matchgymuser mr " +
            "JOIN gymuser s ON mr.senderid = s.id " +
            "WHERE mr.receiverid=? AND mr.status='PENDING'";

        try (Connection con = Dbutil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, receiverId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Matchrequest m = new Matchrequest();
                m.setId(rs.getInt("id"));
                m.setSenderName(rs.getString("sendername"));
                m.setStatus(rs.getString("status"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= SENT REQUESTS =================
    public List<Matchrequest> getSentRequests(int senderId) {

        List<Matchrequest> list = new ArrayList<>();

        String sql =
            "SELECT mr.id, r.name AS receivername, mr.status " +
            "FROM matchgymuser mr " +
            "JOIN gymuser r ON mr.receiverid = r.id " +
            "WHERE mr.senderid=?";

        try (Connection con = Dbutil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, senderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Matchrequest m = new Matchrequest();
                m.setId(rs.getInt("id"));
                m.setReceiverName(rs.getString("receivername"));
                m.setStatus(rs.getString("status"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
 // ================= SEND MATCH REQUEST =================
    public boolean sendRequest(int senderId, int receiverId) {

        String sql =
            "INSERT INTO matchgymuser (senderid, receiverid, status) " +
            "VALUES (?, ?, 'PENDING')";

        try (Connection con = Dbutil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= UPDATE STATUS =================
    public void updateStatus(int id, String status) {

        String sql = "UPDATE matchgymuser SET status=? WHERE id=?";

        try (Connection con = Dbutil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}