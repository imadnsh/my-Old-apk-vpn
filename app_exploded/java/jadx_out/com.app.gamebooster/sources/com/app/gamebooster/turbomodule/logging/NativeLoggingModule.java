package com.app.gamebooster.turbomodule.logging;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeLoggingSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.C10565d61;
import p000.FB1;
import p000.RunnableC10383c01;
import p000.RunnableC12416oV0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/logging/NativeLoggingModule;", "Lcom/app/gamebooster/turbomodule/NativeLoggingSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "isDebugEnabled", "()Z", "enabled", "LTi2;", "setDebugEnabled", "(Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "paths", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "prepareLogFile", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V", "getLogFilePath", "(Lcom/facebook/react/bridge/Promise;)V", "Companion", "d61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NativeLoggingModule extends NativeLoggingSpec {
    public static final int $stable = 8;
    public static final C10565d61 Companion = new C10565d61();
    public static final String NAME = "NativeLogging";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeLoggingModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLogFilePath$lambda$5(Promise promise) {
        String logFilePath = Utils.getLogFilePath();
        if (logFilePath == null || logFilePath.length() == 0) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "GET_LOG_FILE_PATH_UNAVAILABLE");
            m34589g.putString("message", "No log file is available yet.");
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
            return;
        }
        WritableArray createArray = Arguments.createArray();
        createArray.pushString(logFilePath);
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        getLogFilePath$lambda$5$lambda$4(createArray, createMap2);
        promise.resolve(createMap2);
    }

    private static final Ti2 getLogFilePath$lambda$5$lambda$4(WritableArray writableArray, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putArray("value", writableArray);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareLogFile$lambda$2(List list, Promise promise) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (new File((String) obj).exists()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PREPARE_LOG_FILE_NOT_FOUND");
            m34589g.putString("message", "None of the provided log paths point to an existing file.");
            createMap.putMap("error", m34589g);
            promise.resolve(createMap);
            return;
        }
        String str = (String) AbstractC8207tz.m34795Q0(arrayList);
        String concat = AbstractC13814x12.m35622h1(IOUtils.DIR_SEPARATOR_UNIX, str, str).concat("/app_log.zip");
        try {
            FB1.m2140K0(str, concat);
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            prepareLogFile$lambda$2$lambda$1(concat, createMap2);
            promise.resolve(createMap2);
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to compress log file.";
            }
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "PREPARE_LOG_FILE_ZIP_FAILED");
            m34589g2.putString("message", message);
            createMap3.putMap("error", m34589g2);
            promise.resolve(createMap3);
        }
    }

    private static final Ti2 prepareLogFile$lambda$2$lambda$1(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeLoggingSpec
    public void getLogFilePath(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        new Thread(new RunnableC12416oV0(promise, 9)).start();
    }

    @Override // com.app.gamebooster.turbomodule.NativeLoggingSpec
    public boolean isDebugEnabled() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        return reactApplicationContext.getSharedPreferences("app_debug_logging", 0).getBoolean("enabled", false);
    }

    @Override // com.app.gamebooster.turbomodule.NativeLoggingSpec
    public void prepareLogFile(ReadableArray paths, Promise promise) {
        AbstractC10379bz0.m10865q(paths, "paths");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ArrayList arrayList = new ArrayList();
        int size = paths.size();
        for (int i = 0; i < size; i++) {
            String string = paths.getString(i);
            if (string != null) {
                arrayList.add(string);
            }
        }
        new Thread(new RunnableC10383c01(4, arrayList, promise)).start();
    }

    @Override // com.app.gamebooster.turbomodule.NativeLoggingSpec
    public void setDebugEnabled(boolean enabled) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        reactApplicationContext.getSharedPreferences("app_debug_logging", 0).edit().putBoolean("enabled", enabled).apply();
    }
}
