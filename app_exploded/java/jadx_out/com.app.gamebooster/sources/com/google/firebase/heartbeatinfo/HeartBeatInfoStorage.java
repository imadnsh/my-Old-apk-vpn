package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.datastorage.JavaDataStorageKt;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p000.AbstractC11188gw2;
import p000.AbstractC8323vk;
import p000.C10037Zq1;
import p000.I31;
import p000.Ti2;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class HeartBeatInfoStorage {
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final JavaDataStorage firebaseDataStore;
    private static final C10037Zq1 GLOBAL = new C10037Zq1("fire-global");
    private static final C10037Zq1 HEART_BEAT_COUNT_TAG = new C10037Zq1("fire-count");
    private static final C10037Zq1 LAST_STORED_DATE = AbstractC11188gw2.m29889Z("last-used-date");

    public HeartBeatInfoStorage(Context context, String str) {
        this.firebaseDataStore = new JavaDataStorage(context, AbstractC8323vk.m35202m(HEARTBEAT_PREFERENCES_NAME, str));
    }

    private long cleanUpStoredHeartBeats(I31 i31) {
        long longValue = ((Long) JavaDataStorageKt.getOrDefault(i31, HEART_BEAT_COUNT_TAG, 0L)).longValue();
        Set hashSet = new HashSet();
        String str = null;
        String str2 = "";
        for (Map.Entry entry : i31.mo3409a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Set<String> set = (Set) entry.getValue();
                for (String str3 : set) {
                    if (str == null || str.compareTo(str3) > 0) {
                        str2 = ((C10037Zq1) entry.getKey()).f19626a;
                        hashSet = set;
                        str = str3;
                    }
                }
            }
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.remove(str);
        i31.m3414h(AbstractC11188gw2.m29891a0(str2), hashSet2);
        long j = longValue - 1;
        i31.m3413g(HEART_BEAT_COUNT_TAG, Long.valueOf(j));
        return j;
    }

    private String getFormattedDate(long j) {
        return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private C10037Zq1 getStoredUserAgentString(I31 i31, String str) {
        for (Map.Entry entry : i31.mo3409a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return AbstractC11188gw2.m29891a0(((C10037Zq1) entry.getKey()).f19626a);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Ti2 lambda$deleteAllHeartBeats$0(I31 i31) {
        long j = 0;
        for (Map.Entry entry : i31.mo3409a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                C10037Zq1 c10037Zq1 = (C10037Zq1) entry.getKey();
                Set set = (Set) entry.getValue();
                String formattedDate = getFormattedDate(System.currentTimeMillis());
                if (set.contains(formattedDate)) {
                    Object[] objArr = {formattedDate};
                    HashSet hashSet = new HashSet(1);
                    Object obj = objArr[0];
                    Objects.requireNonNull(obj);
                    if (!hashSet.add(obj)) {
                        throw new IllegalArgumentException(AbstractC8323vk.m35201l(obj, "duplicate element: "));
                    }
                    i31.m3413g(c10037Zq1, Collections.unmodifiableSet(hashSet));
                    j++;
                } else {
                    i31.m3412f(c10037Zq1);
                }
            }
        }
        if (j == 0) {
            i31.m3412f(HEART_BEAT_COUNT_TAG);
            return null;
        }
        i31.m3413g(HEART_BEAT_COUNT_TAG, Long.valueOf(j));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Ti2 lambda$postHeartBeatCleanUp$1(String str, I31 i31) {
        i31.m3413g(LAST_STORED_DATE, str);
        removeStoredDate(i31, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Ti2 lambda$storeHeartBeat$2(String str, String str2, C10037Zq1 c10037Zq1, I31 i31) {
        C10037Zq1 c10037Zq12 = LAST_STORED_DATE;
        if (((String) JavaDataStorageKt.getOrDefault(i31, c10037Zq12, "")).equals(str)) {
            C10037Zq1 storedUserAgentString = getStoredUserAgentString(i31, str);
            if (storedUserAgentString == null || storedUserAgentString.f19626a.equals(str2)) {
                return null;
            }
            updateStoredUserAgent(i31, c10037Zq1, str);
            return null;
        }
        C10037Zq1 c10037Zq13 = HEART_BEAT_COUNT_TAG;
        long longValue = ((Long) JavaDataStorageKt.getOrDefault(i31, c10037Zq13, 0L)).longValue();
        if (longValue + 1 == 30) {
            longValue = cleanUpStoredHeartBeats(i31);
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(i31, c10037Zq1, new HashSet()));
        hashSet.add(str);
        i31.m3413g(c10037Zq1, hashSet);
        i31.m3413g(c10037Zq13, Long.valueOf(longValue + 1));
        i31.m3413g(c10037Zq12, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Ti2 lambda$updateGlobalHeartBeat$3(long j, I31 i31) {
        i31.m3413g(GLOBAL, Long.valueOf(j));
        return null;
    }

    private void removeStoredDate(I31 i31, String str) {
        C10037Zq1 storedUserAgentString = getStoredUserAgentString(i31, str);
        if (storedUserAgentString == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(i31, storedUserAgentString, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            i31.m3412f(storedUserAgentString);
        } else {
            i31.getClass();
            i31.m3414h(storedUserAgentString, hashSet);
        }
    }

    private void updateStoredUserAgent(I31 i31, C10037Zq1 c10037Zq1, String str) {
        removeStoredDate(i31, str);
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(i31, c10037Zq1, new HashSet()));
        hashSet.add(str);
        i31.m3413g(c10037Zq1, hashSet);
    }

    public synchronized void deleteAllHeartBeats() {
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Ti2 lambda$deleteAllHeartBeats$0;
                lambda$deleteAllHeartBeats$0 = HeartBeatInfoStorage.this.lambda$deleteAllHeartBeats$0((I31) obj);
                return lambda$deleteAllHeartBeats$0;
            }
        });
    }

    public synchronized List<HeartBeatResult> getAllHeartBeats() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String formattedDate = getFormattedDate(System.currentTimeMillis());
            for (Map.Entry<C10037Zq1, Object> entry : this.firebaseDataStore.getAllSync().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(formattedDate);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(HeartBeatResult.create(entry.getKey().f19626a, new ArrayList(hashSet)));
                    }
                }
            }
            updateGlobalHeartBeat(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public int getHeartBeatCount() {
        return ((Long) this.firebaseDataStore.getSync(HEART_BEAT_COUNT_TAG, 0L)).intValue();
    }

    public synchronized long getLastGlobalHeartBeat() {
        return ((Long) this.firebaseDataStore.getSync(GLOBAL, -1L)).longValue();
    }

    public boolean isSameDateUtc(long j, long j2) {
        return getFormattedDate(j).equals(getFormattedDate(j2));
    }

    public synchronized void postHeartBeatCleanUp() {
        final String formattedDate = getFormattedDate(System.currentTimeMillis());
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Ti2 lambda$postHeartBeatCleanUp$1;
                lambda$postHeartBeatCleanUp$1 = HeartBeatInfoStorage.this.lambda$postHeartBeatCleanUp$1(formattedDate, (I31) obj);
                return lambda$postHeartBeatCleanUp$1;
            }
        });
    }

    public synchronized boolean shouldSendGlobalHeartBeat(long j) {
        return shouldSendSdkHeartBeat(GLOBAL, j);
    }

    public synchronized boolean shouldSendSdkHeartBeat(C10037Zq1 c10037Zq1, long j) {
        if (isSameDateUtc(((Long) this.firebaseDataStore.getSync(c10037Zq1, -1L)).longValue(), j)) {
            return false;
        }
        this.firebaseDataStore.putSync(c10037Zq1, Long.valueOf(j));
        return true;
    }

    public synchronized void storeHeartBeat(long j, final String str) {
        final String formattedDate = getFormattedDate(j);
        final C10037Zq1 m29891a0 = AbstractC11188gw2.m29891a0(str);
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Ti2 lambda$storeHeartBeat$2;
                lambda$storeHeartBeat$2 = HeartBeatInfoStorage.this.lambda$storeHeartBeat$2(formattedDate, str, m29891a0, (I31) obj);
                return lambda$storeHeartBeat$2;
            }
        });
    }

    public synchronized void updateGlobalHeartBeat(final long j) {
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Ti2 lambda$updateGlobalHeartBeat$3;
                lambda$updateGlobalHeartBeat$3 = HeartBeatInfoStorage.lambda$updateGlobalHeartBeat$3(j, (I31) obj);
                return lambda$updateGlobalHeartBeat$3;
            }
        });
    }

    public HeartBeatInfoStorage(JavaDataStorage javaDataStorage) {
        this.firebaseDataStore = javaDataStorage;
    }
}
