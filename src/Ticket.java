public class Ticket {
    private int id;
    private String level;
    private String desc;

    public Ticket(int id, String level, String desc) {
        this.id = id;
        this.level = level;
        this.desc = desc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    @Override
    public String toString() {
        return "Ticket{id=" + id + ", level=" + level + ", desc=\"" + desc + "\"}";
    }
}