import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class WalletServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response)
                       throws ServletException, IOException
    {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Get values from form
        int balance = Integer.parseInt(request.getParameter("balance"));
        int amount = Integer.parseInt(request.getParameter("amount"));

        int updatedBalance;

        // Check sufficient balance
        if(amount <= balance)
        {
            updatedBalance = balance - amount;

            out.println("<h2>Transaction Successful</h2>");
            out.println("<h3>Updated Wallet Balance: " 
                        + updatedBalance + "</h3>");
        }
        else
        {
            out.println("<h2>Insufficient Balance</h2>");
        }
    }
}