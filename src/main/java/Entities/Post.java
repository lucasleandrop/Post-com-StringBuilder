package Entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Post {
    private Date moment;
    private String title;
    private String content;
    private int likes;

    private List<Comment> comments = new ArrayList<>();

    public Post() {
    }

    public Post(Date moment, String title, String content, int likes) {
        this.moment = moment;
        this.title = title;
        this.content = content;
        this.likes = likes;
    }

    public Date getMoment() {
        return moment;
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public List<Comment> getComments() {
        return comments;
    }
    public void addComments(Comment comment){
        comments.add(comment);
    }

    public void removeComments(Comment comment){
        comments.remove(comment);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("--- POST DETALHES ---\n");
        sb.append("Título: ").append(title).append("\n");
        sb.append("Conteúdo: ").append(content).append("\n");
        sb.append("Momento: ").append(moment).append("\n");
        sb.append("Likes: ").append(likes).append("\n");

        sb.append("--- Comentários (").append(comments.size()).append(") ---\n");

        if (comments.isEmpty()) {
            sb.append("Nenhum comentário neste post.\n");
        } else {

            for (Comment c : comments) {
                sb.append("Comentário: ").append(c.toString()).append("\n");
            }
        }
        sb.append("---------------------\n");

        return sb.toString();
    }
}
