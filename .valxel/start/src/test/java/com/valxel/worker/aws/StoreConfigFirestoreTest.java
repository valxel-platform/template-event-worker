package com.valxel.worker.aws;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.cloud.firestore.Firestore;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.testcontainers.gcloud.FirestoreEmulatorContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

/** The Firestore client as the app builds it, against the Firestore emulator (Testcontainers; needs Docker). */
@Testcontainers
class StoreConfigFirestoreTest {

    @Container
    static final FirestoreEmulatorContainer emulator = new FirestoreEmulatorContainer(
            DockerImageName.parse("gcr.io/google.com/cloudsdktool/google-cloud-cli:546.0.0-emulators"));

    @Test
    void theClientWritesToTheBoundDatabase() throws Exception {
        Firestore firestore = StoreConfig.firestore("test-project", "(default)", emulator.getEmulatorEndpoint());
        try {
            firestore.collection("probes").document("p-1").set(Map.of("message", "Hi")).get();
            assertThat(firestore.collection("probes").document("p-1").get().get().getString("message")).isEqualTo("Hi");
        } finally {
            firestore.close();
        }
    }
}
