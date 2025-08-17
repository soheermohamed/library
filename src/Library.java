public class Library {
    private Book[] books; //مصفوفة للكتب الموجودة
    private int bookCount; //لمعرفة عدد الكتب حاليا
    private Member[] members; //مصفوفة للأعضاء المشتركين
    private int memberCount; //لمعرفة عدد الأعضاء حاليا

    public Library(int maxbooks, int maxMember) {
        this.books = new Book[maxbooks]; //إنشاء مصفوفة جديدة لتخزين الكتب
        this.bookCount = 0;
        this.members = new Member[maxMember]; // إنشاء مصفوفة جديدة لتخزين الأعضاء
        this.memberCount = 0;
    }

    public void addBook(Book book){ //ميثود لإضافة كتاب جديد
        if (bookCount < books.length){ //التحقق من السعة المتاحة
            this.books[bookCount]=book; //يتم وضع الكتاب في المكان الفارغ التالي في المصفوفة
            bookCount++; //زيادة عدد الكتب الحالية
            System.out.println("The book has been added: "+book.getTitle());
        } else {
            System.out.println("The library is full, No more books can be added.");
        }
    }

    public void removeBook(String isbn) { //لإزالة كتاب من المكتبة
        for (int i = 0; i < bookCount; i++) {//حلقة للبحث على الكتاب المراد
            if (books[i].getIsbn().equals(isbn)) {//يتم مقارنة رقم تعريف الكتاب في المصفوفة لإزالته
                for (int j = i; j < bookCount - 1; j++) {//حلقة بدايتها موضع الكتاب المُزال
                    books[j] = books[j + 1]; //يتم تحريك كل كتاب تالي في المصفوفة إلى موضع سابق
                }
                books[bookCount - 1] = null; // يتم تعيين آخر مكان في المصفوفة إلى null لمنع وجود مرجع مكرر
                bookCount--;//لتعكس أن هناك الآن كتبا أقل في المصفوفة
                System.out.println("The book has been removed");
                return;// لإنهاء الميثود فورا بعد العثور على الكتاب
            }
        }
        System.out.println("There is no book with this isbn: " + isbn);//في حالة عدم العثور على الكتاب
    }
    public void registerMember(Member member) { // ميثود لتسجيل عضو جديد
        if (memberCount < members.length) {
            this.members[memberCount] = member;
            memberCount++;
            System.out.println("Member registered: " + member.getName());
        } else {
            System.out.println("The library has reached its maximum number of members.");
        }
    }

    public void removeMember(String memberId) { // ميثود لإزالة عضو باستخدام رقم عضويته
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMemberId().equals(memberId)) {
                // إزالة العضو من المصفوفة وتحريك العناصر التالية
                for (int j = i; j < memberCount - 1; j++) {
                    members[j] = members[j + 1];
                }
                members[memberCount - 1] = null;
                memberCount--;
                System.out.println("Member removed.");
                return;
            }
        }
        System.out.println("There is no member with this number: " + memberId);
    }

    public Book findBook(String isbn) { // ميثود للبحث عن كتاب وإرجاع الكائن الخاص به
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return books[i];
            }
        }
        return null; // إرجاع null إذا لم يتم العثور على الكتاب
    }
}
