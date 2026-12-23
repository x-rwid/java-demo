package demobeanfactory;

@Singleton
public class MyApplication {
    @Inject
    private DBService dbService;

    public boolean isDBServiceSet() {
        return dbService != null;
    }
}
