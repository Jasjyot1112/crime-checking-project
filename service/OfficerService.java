package service;

import dao.OfficerDAO;
import model.Officer;

import java.util.List;

public class OfficerService {

    private OfficerDAO officerDAO;

    public OfficerService() {
        this.officerDAO = new OfficerDAO();
    }

    public List<Officer> getAllOfficers() {
        return officerDAO.getAllOfficers();
    }
}
