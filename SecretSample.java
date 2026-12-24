package qa;

import java.sql.Connection;
import java.sql.DriverManager;

public class SecretSample {

    public Connection oneLine() throws Exception {
        return DriverManager.getConnection("jdbc:postgresql://localhost/qa", "qa", "QaPass-160-DoNotUse");
    }

    public Connection manyLines() throws Exception {
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost/qa",
            "qa",
            "AKIAQA160TESTKEY0001");
    }

    public void token(QaClient client) {
        client.setPassword("ghp_QA160FakeTokenForTestingOnly00000000");
    }
}
