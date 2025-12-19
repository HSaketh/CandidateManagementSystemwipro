package com.wipro.candidate.dao;

import java.sql.*;
import java.util.ArrayList;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.util.DBUtil;

public class CandidateDAO {

    public String generateCandidateId(String name) {
        try {
            Connection con = DBUtil.getDBConn();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO CANDID_SEQ VALUES (NULL)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int seq = rs.getInt(1);
                return name.substring(0, 2).toUpperCase() + seq;
            }

            return null;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String addCandidate(CandidateBean c) {
        try {
            Connection con = DBUtil.getDBConn();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO CANDIDATE_TBL VALUES (?,?,?,?,?,?,?)"
            );

            ps.setString(1, c.getId());
            ps.setString(2, c.getName());
            ps.setInt(3, c.getM1());
            ps.setInt(4, c.getM2());
            ps.setInt(5, c.getM3());
            ps.setString(6, c.getResult());
            ps.setString(7, c.getGrade());

            ps.executeUpdate();
            return "SUCCESS";

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }

    public ArrayList<CandidateBean> getByResult(String criteria) {

        ArrayList<CandidateBean> list = new ArrayList<>();

        try {
            Connection con = DBUtil.getDBConn();

            String sql = "SELECT * FROM CANDIDATE_TBL";
            if (!criteria.equals("ALL")) {
                sql += " WHERE RESULT=?";
            }

            PreparedStatement ps = con.prepareStatement(sql);

            if (!criteria.equals("ALL")) {
                ps.setString(1, criteria);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CandidateBean c = new CandidateBean();
                c.setId(rs.getString(1));
                c.setName(rs.getString(2));
                c.setM1(rs.getInt(3));
                c.setM2(rs.getInt(4));
                c.setM3(rs.getInt(5));
                c.setResult(rs.getString(6));
                c.setGrade(rs.getString(7));
                list.add(c);
            }

            return list.isEmpty() ? null : list;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
