const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any user collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("progress").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("progress").doc("vocab_n5_001").set({
      userId: ALICE_UID,
      itemType: "VOCAB",
      level: "N5",
      mastery: 1,
      correctCount: 1,
      wrongCount: 0,
      weak: false,
      bookmarked: false,
      lastReviewedDate: "2026-12-18",
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("Owner can create and update profile, progress, history, mockResult, and tutorMessage", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 10000);
  const later = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Shubham",
      activeLevel: "N5",
      dailyGoal: 20,
      todayCompleted: 0,
      lastStudyDate: "2026-12-18",
      streakDays: 0,
      longestStreak: 0,
      darkThemeMode: "SYSTEM",
      reminderEnabled: true,
      reminderHour: 20,
      totalXp: 0,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      activeLevel: "N4",
      dailyGoal: 30,
      updatedAt: later,
    })
  );

  // Reject ghost field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: later,
    })
  );

  // Reject createdAt mutation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: later,
      updatedAt: later,
    })
  );

  // Progress create & update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("progress").doc("vocab_n5_001").set({
      userId: ALICE_UID,
      itemType: "VOCAB",
      level: "N5",
      mastery: 2,
      correctCount: 2,
      wrongCount: 0,
      weak: false,
      bookmarked: true,
      lastReviewedDate: "2026-12-18",
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("progress").get()
  );

  // Mock result immutable create
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("mockResults").doc("mock_001").set({
      userId: ALICE_UID,
      level: "N5",
      examType: "MOCK",
      score: 16,
      totalQuestions: 20,
      vocabScore: 4,
      grammarScore: 4,
      readingScore: 4,
      listeningScore: 4,
      durationSeconds: 420,
      passed: true,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("mockResults").doc("mock_001").update({
      score: 20,
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("tutorMessages").doc("msg_future").set({
      userId: ALICE_UID,
      role: "USER",
      mode: "CHAT",
      text: "こんにちは",
      level: "N5",
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Cross-user isolation blocks reads and writes to another user", async () => {
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 10000);

  await assertSucceeds(
    bobDb.collection("users").doc(BOB_UID).collection("dailyHistory").doc("2026-12-18").set({
      userId: BOB_UID,
      dateKey: "2026-12-18",
      wordsReviewed: 5,
      kanjiReviewed: 2,
      grammarReviewed: 1,
      quizzesCompleted: 1,
      minutesStudied: 15,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("dailyHistory").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("dailyHistory").doc("2026-12-18").get());
});
