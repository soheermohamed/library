public class Member {
    private String name; //اسم العضو
    private String memberId; //رقم تعريف العضو
    private Book[] borrowedBooks; //مصفوفة للكتب المستعارة
    private int borrowedCount;//عداد لمعرفة عدد الكتب المستعارة حاليا

    public Member(String name, String memberId, int maxBooks) {// max لتحديد أقصى حد للكتب التي يمكن للعضو استعارتها
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks= new Book[maxBooks]; //إنشاء مصفوفة جديدة لتخزين الكتب المستعارة
        this.borrowedCount=0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public Book[] getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowedBook(Book book){ //ميثود لإضافة كتاب إلى مصفوفة الكتب المستعارة
        if (borrowedCount < borrowedBooks.length){ //إذا تحقق هذا الشرط فهذا يعني أن هناك مساحة لإضافة كتاب جديد
            if (book.isAvailable()){ // التحقق من حالة الكتاب إذا كان موجود أو لا
                this.borrowedBooks[borrowedCount] = book;// يتم وضع الكتاب في المكان الفارغ التالي في المصفوفة
                borrowedCount++; //زيادة عدد الكتب المستعارة الحالية
                System.out.println(this.name + " borrowed the book: "+ book.getTitle());
            }else {
                System.out.println("The book: "+ book.getTitle()+" is not available for borrowing.");
            }
        }else {
            System.out.println(this.name + " has reached the maximum number of books borrowing.");
        }
    }

    public void returnBook(Book book){ //لإزالة كتاب من مجموعة الكتب التي استعارها العضو
        for (int i=0;i<borrowedCount;i++){//حلقة للبحث على الكتاب المراد
            if (borrowedBooks[i].getIsbn().equals(book.getIsbn())){//يتم مقارنة رقم تعريف الكتاب الحالي في المصفوفة مع رقم تعريف الكتاب المُراد إرجاعه
                for (int j=i;j<borrowedCount-1;j++){//حلقة بدايتها موضع الكتاب الذي وجدناه
                    borrowedBooks[j]= borrowedBooks[j+1]; //يتم تحريك كل كتاب تالي في المصفوفة إلى موضع سابق
                }
                borrowedBooks[borrowedCount-1]=null; // يتم تعيين آخر مكان في المصفوفة إلى null لمنع وجود مرجع مكرر
                borrowedCount--;//لتعكس أن هناك الآن كتبا أقل في المصفوفة
                book.setAvailable(true);// ليصبح متاحا للاستعارة مرة أخرى
                System.out.println(this.name + " returned the book: "+ book.getTitle());
                return;// لإنهاء الميثود فورا بعد العثور على الكتاب
            }
        }
        System.out.println("The book: "+ book.getTitle()+ " was not borrowed by "+this.name);//في حالة عدم العثور على الكتاب
    }
}
