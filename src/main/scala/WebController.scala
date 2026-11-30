import javax.servlet.http.{HttpServletRequest, HttpServletResponse}
import java.io.PrintWriter
import org.owasp.encoder.Encode

object WebController {
  
  def handleUserProfile(request: HttpServletRequest, response: HttpServletResponse): Unit = {
    response.setContentType("text/html; charset=UTF-8")
    val writer: PrintWriter = response.getWriter()
    val username = request.getParameter("username")
    
    writer.println("<!DOCTYPE html>")
    writer.println("<html>")
    writer.println("<head><title>User Profile</title></head>")
    writer.println("<body>")
    writer.println("<h1>User Profile</h1>")
    
    if (username != null) {
      val encodedUsername = Encode.forHtml(username)
      writer.println("<p>Username: " + encodedUsername + "</p>")
    }
    
    writer.println("</body>")
    writer.println("</html>")
    writer.flush()
  }
}
