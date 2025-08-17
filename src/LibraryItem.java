public class LibraryItem {
    protected String title; //عنوان الكتاب
    protected boolean isAvailable; //توضيح ما إذا كان الكتاب متاحا للإستعارة

    public LibraryItem(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void displayDetails(){
        System.out.println("The title: "+title);
        System.out.println("The condition: "+(isAvailable?"Borrowed":"available"));
    }
}
