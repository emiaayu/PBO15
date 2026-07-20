public class MainGuild {
    public static void main(String[] args) {

        GuildBoard guildBoard = new GuildBoard();

        Hero hero1 = new Hero("Aldric");
        Hero hero2 = new Hero("Brienne");
        Hero hero3 = new Hero("Cedric");

        guildBoard.addMember(hero1);
        guildBoard.addMember(hero2);
        guildBoard.addMember(hero3);

        guildBoard.terbitkanMisi("Bunuh Naga di Gunung Merapi");
    }
}
