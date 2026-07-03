package com.example.lad3;

public class Note {

        String title;
        String conTent;
        String createdDate;
        public void getSummary() {
            System.out.println("[" + title + "] " + conTent);
        }


}
 class User {
    public String username;
    public String email;

    public void addNote(Note note) {
        System.out.println("Add Note : " + note.title);
    }
}