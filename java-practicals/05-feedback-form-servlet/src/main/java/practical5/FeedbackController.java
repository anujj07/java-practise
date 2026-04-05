package practical5;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FeedbackController {

    @PostMapping(value = "/FeedbackServlet", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> submitFeedback(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String rating,
            @RequestParam String comments) {

        String safeComments = comments.length() > 200
                ? "Comments should not exceed 200 characters."
                : escapeHtml(comments);

        String html = """
                <html>
                <body>
                <h2>Feedback Submitted Successfully</h2>
                <p>Name: %s</p>
                <p>Email: %s</p>
                <p>Rating: %s</p>
                <p>Comments: %s</p>
                </body>
                </html>
                """.formatted(
                escapeHtml(name),
                escapeHtml(email),
                escapeHtml(rating),
                safeComments);

        return ResponseEntity.ok(html);
    }

    private String escapeHtml(String value) {
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
