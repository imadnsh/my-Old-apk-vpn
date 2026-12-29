package p000;

import android.os.Bundle;
import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.CodedException;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"LIz0;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "Hz0", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Iz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9136Iz0 extends AbstractC12180n11 {

    /* renamed from: c */
    public T41 f6780c;

    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    public final C12672q11 mo438a() {
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + (C9136Iz0.class + ".ModuleDefinition"));
        try {
            C1585Xw c1585Xw = new C1585Xw(this, false);
            c1585Xw.f18125k = "ExpoModulesCoreJSLogger";
            c1585Xw.m8306b("ExpoModulesCoreJSLogger.onNewError", "ExpoModulesCoreJSLogger.onNewWarning", "ExpoModulesCoreJSLogger.onNewDebug", "ExpoModulesCoreJSLogger.onNewInfo", "ExpoModulesCoreJSLogger.onNewTrace");
            LinkedHashMap linkedHashMap = (LinkedHashMap) c1585Xw.f18129o;
            A20 a20 = A20.f14a;
            linkedHashMap.put(a20, new C1510Wm(a20, new C6733i2(this, 15)));
            return c1585Xw.m8308d();
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: d */
    public final void m3715d(CodedException codedException) {
        String message = codedException.getMessage();
        if (message == null) {
            message = codedException.toString();
        }
        Bundle bundle = new Bundle();
        bundle.putString("message", message);
        m32572c(bundle, "ExpoModulesCoreJSLogger.onNewError");
    }
}
