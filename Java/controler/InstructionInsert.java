package oes.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import oes.db.Instructions;
import oes.model.InstructionsDao;

/**
 * implementation class InstructionInsert
 */
@WebServlet("/InstructionInsert")
public class InstructionInsert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InstructionInsert() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		String instruction = request.getParameter("inst");
		
		Instructions ist = new Instructions();
		ist.setInstruction(instruction);
		
		boolean status = InstructionsDao.insertInstruction(ist);
		if(status)
		{
			String msg1 = "Instruction Added";
	    	response.sendRedirect(request.getContextPath() + "/web/AddInstruction.jsp?msg1=" + URLEncoder.encode(msg1, StandardCharsets.UTF_8.name()));
		}
		else
		{
			String msg2 = "Instruction not Added";
	    	response.sendRedirect(request.getContextPath() + "/web/AddInstruction.jsp?msg2=" + URLEncoder.encode(msg2, StandardCharsets.UTF_8.name()));
		}
		

	}



}
