
public class Main {
    public static void main(String[] args) {
        Library library = new Library(100, 50);

        // 2. إنشاء بعض الكتب (Book)
        Book book1 = new Book("فن اللامبالاة", "مارك مانسون", "978-0-06-245771-8");
        Book book2 = new Book("نظرية الفستق", "فهد عامر الأحمدي", "978-603-01-9252-8");
        Book book3 = new Book("مائة عام من العزلة", "غابرييل غارسيا ماركيز", "978-0-241-96858-1");

        // 3. إضافة الكتب إلى المكتبة
        System.out.println("--- إضافة الكتب ---");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // 4. إنشاء بعض الأعضاء (Member)
        // نفترض أن كل عضو يمكنه استعارة 3 كتب كحد أقصى
        Member member1 = new Member("علي", "M001", 3);
        Member member2 = new Member("فاطمة", "M002", 3);

        // 5. تسجيل الأعضاء في المكتبة
        System.out.println("\n--- تسجيل الأعضاء ---");
        library.registerMember(member1);
        library.registerMember(member2);

        // 6. عمليات الاستعارة والإرجاع
        System.out.println("\n--- عمليات الاستعارة ---");
        // علي يستعير كتابين
        member1.borrowedBook(book1); // الكتاب متاح، تتم الاستعارة
        member1.borrowedBook(book2); // الكتاب متاح، تتم الاستعارة

        // فاطمة تحاول استعارة كتاب استعاره علي
        member2.borrowedBook(book1); // الكتاب غير متاح، يتم طباعة رسالة خطأ

        // عرض تفاصيل الكتب بعد الاستعارة
        System.out.println("\n--- تفاصيل الكتب بعد الاستعارة ---");
        book1.displayDetails();
        System.out.println("---");
        book2.displayDetails();
        System.out.println("---");
        book3.displayDetails();

        // 7. إرجاع كتاب
        System.out.println("\n--- عمليات الإرجاع ---");
        member1.returnBook(book1); // علي يعيد الكتاب الأول

        // عرض تفاصيل الكتاب بعد الإرجاع
        System.out.println("---");
        book1.displayDetails();
    }
}