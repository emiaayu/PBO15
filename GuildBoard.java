import java.util.ArrayList;
import java.util.List;

public class GuildBoard {

    private List<GuildMember> members = new ArrayList<>();

    public void addMember(GuildMember m) {
        members.add(m);
    }

    public void terbitkanMisi(String namaMisi) {
        // Notifikasi ke semua Hero yang terdaftar (Observer Pattern)
        for (GuildMember m : members) {
            m.terimaMisi(namaMisi);
        }

        // Mencatat sejarah penerbitan misi ke satu-satunya Logger Server
        // yang ada di seluruh aplikasi (Singleton Pattern), sehingga semua
        // log misi tersimpan konsisten di satu tempat, tidak tercecer
        // di banyak instance Logger yang berbeda.
        LoggerSingleton.getInstance().catat("Misi '" + namaMisi + "' telah diterbitkan ke " + members.size() + " Hero");
    }
}