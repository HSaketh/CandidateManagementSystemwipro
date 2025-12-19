package com.wipro.candidate.services;

import java.util.ArrayList;

import com.wipro.candidate.bean.CandidateBean;
import com.wipro.candidate.dao.CandidateDAO;
import com.wipro.candidate.util.WrongDataException;

public class CandidateMain {

    public String addCandidate(CandidateBean c) {

        try {
            if (c == null ||
                c.getName() == null ||
                c.getName().trim().length() < 2 ||
                c.getM1() < 0 || c.getM1() > 100 ||
                c.getM2() < 0 || c.getM2() > 100 ||
                c.getM3() < 0 || c.getM3() > 100) {

                throw new WrongDataException();
            }

            CandidateDAO dao = new CandidateDAO();

            String id = dao.generateCandidateId(c.getName());
            c.setId(id);

            int total = c.getM1() + c.getM2() + c.getM3();

            if (total >= 240) {
                c.setResult("PASS");
                c.setGrade("Distinction");
            } else if (total >= 180) {
                c.setResult("PASS");
                c.setGrade("First Class");
            } else if (total >= 150) {
                c.setResult("PASS");
                c.setGrade("Second Class");
            } else if (total >= 105) {
                c.setResult("PASS");
                c.setGrade("Third Class");
            } else {
                c.setResult("FAIL");
                c.setGrade("No Grade");
            }

            String status = dao.addCandidate(c);

            if ("SUCCESS".equals(status)) {
                return c.getId() + ":" + c.getResult();
            }
            return "Error";

        } catch (WrongDataException e) {
            return e.toString();
        }
    }

    public ArrayList<CandidateBean> displayAll(String criteria) {
        try {
            if (!(criteria.equals("PASS") ||
                  criteria.equals("FAIL") ||
                  criteria.equals("ALL"))) {
                throw new WrongDataException();
            }

            CandidateDAO dao = new CandidateDAO();
            return dao.getByResult(criteria);

        } catch (WrongDataException e) {
            return null;
        }
    }

    public static void main(String[] args) {

        CandidateMain cm = new CandidateMain();

        CandidateBean cb = new CandidateBean();
        cb.setName("Ramesh");
        cb.setM1(85);
        cb.setM2(78);
        cb.setM3(90);

        System.out.println(cm.addCandidate(cb));
    }
}
