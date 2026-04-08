package com.dao;

import java.sql.*;
import java.util.*;

import com.dto.Gym;
import com.util.Dbutil;

public class Gymdao {

	// ================= REGISTER =================
	public boolean register(String name, int age, String gym, String experience, String workouttime, String frequency,
			String goals, String trainingstyle, String username, String password) {

		String sql = "INSERT INTO gymuser(name,age,gym,experience,workouttime,frequency,goals,trainingstyle,username,password) VALUES(?,?,?,?,?,?,?,?,?,?)";

		try (Connection con = Dbutil.getConnection();
		PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, gym);
			ps.setString(4, experience);
			ps.setString(5, workouttime);
			ps.setString(6, frequency);
			ps.setString(7, goals);
			ps.setString(8, trainingstyle);
			ps.setString(9, username);
			ps.setString(10, password);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	// ================= LOGIN =================
	public Gym login(String username, String password) {

		String sql = "SELECT * FROM gymuser WHERE username=? AND password=?";

		try (Connection con = Dbutil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, username);
			ps.setString(2, password);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					Gym g = new Gym();
					g.setId(rs.getInt("id"));
					g.setName(rs.getString("name"));
					g.setAge(rs.getInt("age"));
					g.setGym(rs.getString("gym"));
					g.setExperience(rs.getString("experience"));
					g.setUsername(rs.getString("username"));

					return g;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	// ================= GET ALL USERS =================
	public List<Gym> getallgymuser() {

		List<Gym> list = new ArrayList<>();
		String sql = "SELECT * FROM gymuser";

		try (Connection con = Dbutil.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Gym g = new Gym();
				g.setId(rs.getInt("id"));
				g.setName(rs.getString("name"));
				g.setAge(rs.getInt("age"));
				g.setGym(rs.getString("gym"));
				g.setExperience(rs.getString("experience"));
				g.setUsername(rs.getString("username"));

				list.add(g);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// ================= UPDATE =================
	public boolean updategymuser(Gym g) {

		String sql = "UPDATE gymuser SET name=?,age=?,gym=?,experience=?,workouttime=?,frequency=?,goals=?,trainingstyle=?,username=?,password=? WHERE id=?";

		try (Connection con = Dbutil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, g.getName());
			ps.setInt(2, g.getAge());
			ps.setString(3, g.getGym());
			ps.setString(4, g.getExperience());
			ps.setString(5, g.getWorkoutTime());
			ps.setString(6, g.getFrequency());
			ps.setString(7, g.getGoals());
			ps.setString(8, g.getTrainingStyle());
			ps.setString(9, g.getUsername());
			ps.setString(10, g.getPassword());
			ps.setInt(11, g.getId());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	// ================= DELETE =================
	public boolean deletegymuser(int id) {

		String sql = "DELETE FROM gymuser WHERE id=?";

		try (Connection con = Dbutil.getConnection();
		PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public List<Gym> getAllUsersExcept(int id) {

	    List<Gym> list = new ArrayList<>();

	    String sql = "SELECT * FROM gymuser WHERE id != ?";

	    try (Connection con = Dbutil.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Gym g = new Gym();
	            g.setId(rs.getInt("id"));
	            g.setName(rs.getString("name"));
	            g.setGym(rs.getString("gym"));
	            list.add(g);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
}
