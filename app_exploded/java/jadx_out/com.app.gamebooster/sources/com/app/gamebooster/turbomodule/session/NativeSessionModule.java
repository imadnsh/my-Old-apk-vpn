package com.app.gamebooster.turbomodule.session;

import android.content.SharedPreferences;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.SessionStatisticsData;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeSessionSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC13426uh0;
import p000.AbstractC9977Yn1;
import p000.C11411iI1;
import p000.C11985lq2;
import p000.E61;
import p000.IR1;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0014J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"¨\u0006%"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/session/NativeSessionModule;", "Lcom/app/gamebooster/turbomodule/NativeSessionSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Llq2;", "runtime", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Llq2;)V", "Lcom/app/gamebooster/SessionStatisticsData;", "sessionStatistics", "Lcom/facebook/react/bridge/WritableMap;", "createSessionStatisticsMap", "(Lcom/app/gamebooster/SessionStatisticsData;)Lcom/facebook/react/bridge/WritableMap;", "createPendingSessionMap", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "getLatestSessionStatistics", "(Lcom/facebook/react/bridge/Promise;)V", "clearSessionStatistics", "()V", "", "hasActiveSession", "()Z", "getHadSimpleStatistics", "getActiveSessionDuration", "Lcom/facebook/react/bridge/WritableArray;", "getPendingSessions", "()Lcom/facebook/react/bridge/WritableArray;", "getStoredPingStatistics", "()Lcom/facebook/react/bridge/WritableMap;", "savePendingSession", "clearPendingSessions", "clearStoredPingStatistics", "Llq2;", "Companion", "E61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativeSessionModule extends NativeSessionSpec {
    public static final int $stable = 8;
    public static final E61 Companion = new E61();
    public static final String NAME = "NativeSession";
    private final C11985lq2 runtime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeSessionModule(ReactApplicationContext reactApplicationContext, C11985lq2 c11985lq2) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(c11985lq2, "runtime");
        this.runtime = c11985lq2;
    }

    private static final Ti2 clearStoredPingStatistics$lambda$4(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private final WritableMap createPendingSessionMap(SessionStatisticsData sessionStatistics) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString(AnalyticsEventTypeAdapter.SESSION_ID, sessionStatistics.session_id);
        createMap.putInt("app_id", sessionStatistics.app_id);
        createMap.putInt("duration", sessionStatistics.duration);
        createMap.putDouble("started_at", sessionStatistics.started_at);
        createMap.putDouble("ended_at", sessionStatistics.ended_at);
        createMap.putInt("min_ping", sessionStatistics.min_ping);
        createMap.putInt("max_ping", sessionStatistics.max_ping);
        createMap.putInt("avg_ping", sessionStatistics.avg_ping);
        return createMap;
    }

    private final WritableMap createSessionStatisticsMap(SessionStatisticsData sessionStatistics) {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createSessionStatisticsMap$lambda$5(sessionStatistics, createMap);
        return createMap;
    }

    private static final Ti2 createSessionStatisticsMap$lambda$5(SessionStatisticsData sessionStatisticsData, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString(AnalyticsEventTypeAdapter.SESSION_ID, sessionStatisticsData.session_id);
        writableMap.putInt("app_id", sessionStatisticsData.app_id);
        writableMap.putInt("duration", sessionStatisticsData.duration);
        writableMap.putDouble("started_at", sessionStatisticsData.started_at);
        writableMap.putDouble("ended_at", sessionStatisticsData.ended_at);
        writableMap.putInt("min_ping", sessionStatisticsData.min_ping);
        writableMap.putInt("max_ping", sessionStatisticsData.max_ping);
        writableMap.putInt("avg_ping", sessionStatisticsData.avg_ping);
        writableMap.putInt("pkts_sent", sessionStatisticsData.pkts_sent);
        writableMap.putInt("pkts_recvd", sessionStatisticsData.pkts_recvd);
        writableMap.putDouble("bytes_sent", sessionStatisticsData.bytes_sent);
        writableMap.putDouble("bytes_recvd", sessionStatisticsData.bytes_recvd);
        return Ti2.f14964a;
    }

    private static final Ti2 getHadSimpleStatistics$lambda$1(NativeSessionModule nativeSessionModule, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", ((Boolean) nativeSessionModule.runtime.f51873e.f58302a.getValue()).booleanValue());
        return Ti2.f14964a;
    }

    private static final Ti2 getStoredPingStatistics$lambda$3(WritableMap writableMap) {
        String jSONArray;
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        synchronized (AbstractC9977Yn1.f18817a) {
            ArrayDeque arrayDeque = AbstractC9977Yn1.f18818b;
            if (arrayDeque.isEmpty()) {
                jSONArray = "[]";
            } else {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it = arrayDeque.iterator();
                AbstractC10379bz0.m10864p(it, "iterator(...)");
                while (it.hasNext()) {
                    try {
                        jSONArray2.put(new JSONObject((String) it.next()));
                    } catch (JSONException e) {
                        AbstractC6925S.m30769z("PingStatisticsStorage", "Invalid ping JSON, skipping: " + e.getMessage());
                    }
                }
                jSONArray = jSONArray2.toString();
                AbstractC10379bz0.m10864p(jSONArray, "toString(...)");
            }
        }
        writableMap.putString("value", jSONArray);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public void clearPendingSessions() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        reactApplicationContext.getSharedPreferences("session_storage", 0).edit().putString("pending_sessions", "[]").apply();
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public void clearSessionStatistics() {
        Utils.clearSessionStatistics();
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public WritableMap clearStoredPingStatistics() {
        try {
            synchronized (AbstractC9977Yn1.f18817a) {
                AbstractC9977Yn1.f18818b.clear();
            }
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            clearStoredPingStatistics$lambda$4(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to clear stored ping statistics.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "STORED_PING_STATISTICS_CLEAR_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public void getActiveSessionDuration(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        promise.resolve(Double.valueOf(Utils.getSessionStatistics() != null ? r0.duration : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public void getHadSimpleStatistics(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        getHadSimpleStatistics$lambda$1(this, createMap);
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public void getLatestSessionStatistics(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        SessionStatisticsData sessionStatistics = Utils.getSessionStatistics();
        if (sessionStatistics != null) {
            promise.resolve(createSessionStatisticsMap(sessionStatistics));
            return;
        }
        WritableMap createMap = Arguments.createMap();
        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "SESSION_STATISTICS_UNAVAILABLE");
        m34589g.putString("message", "Session statistics are not available.");
        createMap.putMap("error", m34589g);
        promise.resolve(createMap);
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public WritableArray getPendingSessions() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        SharedPreferences sharedPreferences = reactApplicationContext.getSharedPreferences("session_storage", 0);
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("pending_sessions", "[]"));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                SessionStatisticsData sessionStatisticsData = new SessionStatisticsData();
                sessionStatisticsData.session_id = jSONObject.getString(AnalyticsEventTypeAdapter.SESSION_ID);
                sessionStatisticsData.app_id = jSONObject.getInt("app_id");
                sessionStatisticsData.duration = jSONObject.getInt("duration");
                sessionStatisticsData.started_at = jSONObject.getLong("started_at");
                sessionStatisticsData.ended_at = jSONObject.getLong("ended_at");
                sessionStatisticsData.min_ping = jSONObject.getInt("min_ping");
                sessionStatisticsData.max_ping = jSONObject.getInt("max_ping");
                sessionStatisticsData.avg_ping = jSONObject.getInt("avg_ping");
                arrayList.add(sessionStatisticsData);
            }
        } catch (JSONException e) {
            AbstractC6925S.m30742A("SessionStorage", "Failed to read pending sessions", e);
        }
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            createArray.pushMap(createPendingSessionMap((SessionStatisticsData) it.next()));
        }
        return createArray;
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public WritableMap getStoredPingStatistics() {
        try {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getStoredPingStatistics$lambda$3(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read stored ping statistics.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "STORED_PING_STATISTICS_READ_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public boolean hasActiveSession() {
        Object m34972o;
        try {
            m34972o = Boolean.valueOf(SoftrouterService.isSoftrouterStarted() != 0);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object obj = Boolean.FALSE;
        if (m34972o instanceof C11411iI1) {
            m34972o = obj;
        }
        return ((Boolean) m34972o).booleanValue();
    }

    @Override // com.app.gamebooster.turbomodule.NativeSessionSpec
    public void savePendingSession(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        SessionStatisticsData sessionStatistics = Utils.getSessionStatistics();
        if (sessionStatistics == null) {
            promise.resolve(Boolean.FALSE);
            return;
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        IR1 ir1 = IR1.f6362b;
        SharedPreferences sharedPreferences = reactApplicationContext.getSharedPreferences("session_storage", 0);
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("pending_sessions", "[]"));
            JSONObject put = new JSONObject().put(AnalyticsEventTypeAdapter.SESSION_ID, sessionStatistics.session_id).put("app_id", sessionStatistics.app_id).put("duration", sessionStatistics.duration).put("started_at", sessionStatistics.started_at);
            long j = sessionStatistics.ended_at;
            if (j <= 0) {
                j = ((Number) ir1.invoke()).longValue();
            }
            jSONArray.put(put.put("ended_at", j).put("min_ping", sessionStatistics.min_ping).put("max_ping", sessionStatistics.max_ping).put("avg_ping", sessionStatistics.avg_ping));
            sharedPreferences.edit().putString("pending_sessions", jSONArray.toString()).apply();
        } catch (JSONException e) {
            AbstractC6925S.m30742A("SessionStorage", "Failed to save pending session", e);
        }
        promise.resolve(Boolean.TRUE);
    }
}
