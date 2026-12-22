// Name: Bernard Amprofi | Student ID: 22462553 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244123567", "Lab moved to Room 2."));
        service.add(new SmsNotification("0201987654",
                "Reminder: the DCIT201 assignment is due soon. ".repeat(4)));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your registration has been confirmed for this semester."));
        service.add(new PushNotification("tok_abc123xyz", "New notice posted."));
        service.add(new EmailNotification("wrong.address@com", "This should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 09:00");
    }
}
