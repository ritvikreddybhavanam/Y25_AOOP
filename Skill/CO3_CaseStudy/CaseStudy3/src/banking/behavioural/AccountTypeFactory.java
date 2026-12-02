package banking.behavioural;

public class AccountTypeFactory {

    private static java.util.Map<String, AccountType> pool =
            new java.util.HashMap<>();

    public static AccountType getType(String name) {

        if (!pool.containsKey(name)) {
            pool.put(name, new AccountType(name));
        }

        return pool.get(name);
    }
}
