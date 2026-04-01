package q2;

// File: HtmlFormatter.java
public class HtmlFormatter implements ReportFormatter {
    @Override
    public String formatHeader(String title) {
        // TODO: Return title wrapped in <h1> tags
        return "<h1>header</h1>";
    }

    @Override
    public String formatBody(String content) {
        // TODO: Return content wrapped in <p> tags
        return "<p>bodytext</p>";
    }

    @Override
    public String formatFooter(String footer) {
        // TODO: Return footer wrapped in <footer> tags
        return "<footer>footer</footer>";
    }
}
