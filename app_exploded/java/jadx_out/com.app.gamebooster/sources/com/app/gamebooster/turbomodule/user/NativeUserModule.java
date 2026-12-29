package com.app.gamebooster.turbomodule.user;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeUserSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.G61;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/user/NativeUserModule;", "Lcom/app/gamebooster/turbomodule/NativeUserSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/bridge/WritableMap;", "getUserInfo", "()Lcom/facebook/react/bridge/WritableMap;", "Companion", "G61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NativeUserModule extends NativeUserSpec {
    public static final int $stable = 8;
    public static final G61 Companion = new G61();
    public static final String NAME = "NativeUser";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeUserModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
    }

    private static final Ti2 getUserInfo$lambda$0(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeUserSpec
    public WritableMap getUserInfo() {
        try {
            String userInfo = Utils.getUserInfo();
            if (userInfo != null && userInfo.length() != 0) {
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                getUserInfo$lambda$0(userInfo, createMap);
                return createMap;
            }
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            WritableMap createMap3 = Arguments.createMap();
            createMap3.putString(BackendInternalErrorDeserializer.CODE, "USER_INFO_UNAVAILABLE");
            createMap3.putString("message", "No user info available.");
            createMap2.putMap("error", createMap3);
            return createMap2;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read user info.";
            }
            WritableMap createMap4 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "USER_INFO_READ_FAILED");
            m34589g.putString("message", message);
            createMap4.putMap("error", m34589g);
            return createMap4;
        }
    }
}
