public class Main {
    public static void main(String[] args) {
        ReportDirector director = new ReportDirector();

        IReportBuilder textBuilder = new TextReportBuilder();
        director.constructReport(textBuilder, "Текстовый отчет", "Это содержимое отчета", "Автор: Елнұр");
        Report textReport = textBuilder.getReport();
        System.out.println("=== Текстовый отчет ===");
        System.out.println(textReport);

        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        director.constructReport(htmlBuilder, "HTML отчет", "Это содержимое HTML отчета", "Автор: Елнұр");
        Report htmlReport = htmlBuilder.getReport();
        System.out.println("\n=== HTML отчет ===");
        System.out.println(htmlReport.toHtml());
    }
}
