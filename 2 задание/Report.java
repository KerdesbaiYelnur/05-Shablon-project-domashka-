public class Report {
    private String header;
    private String content;
    private String footer;

    public void setHeader(String header) {
        this.header = header;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    @Override
    public String toString() {
        return "Header: " + header + "\n" +
                "Content: " + content + "\n" +
                "Footer: " + footer;
    }

    public String toHtml() {
        return "<html>\n<head><title>" + header + "</title></head>\n" +
                "<body>\n<h1>" + header + "</h1>\n" +
                "<p>" + content + "</p>\n" +
                "<footer>" + footer + "</footer>\n" +
                "</body>\n</html>";
    }
}
