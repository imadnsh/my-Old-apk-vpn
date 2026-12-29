package p000;

import android.util.Log;
import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q61 {
    /* renamed from: a */
    public static void m5876a(String str, C11356hy1 c11356hy1) {
        NativeVpnModule nativeVpnModule;
        AbstractC10379bz0.m10865q(str, "status");
        nativeVpnModule = NativeVpnModule.instance;
        if (nativeVpnModule == null) {
            Log.d("NativeVpnModule", "emitAnalysisOutcome: instance is null, event dropped (status=" + str + ")");
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putString("status", str);
        if (c11356hy1 == null) {
            createMap.putNull("rateLimit");
        } else {
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putBoolean("limited", c11356hy1.f46729a);
            createMap2.putInt("method", c11356hy1.f46730b);
            createMap.putMap("rateLimit", createMap2);
        }
        nativeVpnModule.emitOnVpnAnalysisOutcome(createMap);
    }

    /* renamed from: b */
    public static void m5877b(C11170gq2 c11170gq2) {
        NativeVpnModule nativeVpnModule;
        AbstractC10379bz0.m10865q(c11170gq2, "snapshot");
        int i = c11170gq2.f45867a;
        nativeVpnModule = NativeVpnModule.instance;
        if (nativeVpnModule == null) {
            Log.d("NativeVpnModule", "emitAnalysisProgress: instance is null, event dropped (progress=" + i + ")");
            return;
        }
        WritableMap createMap = Arguments.createMap();
        createMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i);
        createMap.putInt("total_bridges", c11170gq2.f45868b);
        createMap.putInt("pinged_bridges", c11170gq2.f45869c);
        createMap.putBoolean("is_finished", c11170gq2.f45870d);
        nativeVpnModule.emitOnVpnAnalysisProgress(createMap);
    }

    /* renamed from: c */
    public static void m5878c(Pq2 pq2) {
        NativeVpnModule nativeVpnModule;
        AbstractC10379bz0.m10865q(pq2, "status");
        String str = pq2.f11924a;
        nativeVpnModule = NativeVpnModule.instance;
        if (nativeVpnModule != null) {
            WritableMap createMap = Arguments.createMap();
            createMap.putString("status", str);
            nativeVpnModule.emitOnVpnPrepare(createMap);
        } else {
            Log.d("NativeVpnModule", "emitVpnPrepareStatus: instance is null, event dropped (status=" + str + ")");
        }
    }

    /* renamed from: d */
    public static void m5879d(Pq2 pq2) {
        NativeVpnModule nativeVpnModule;
        AbstractC10379bz0.m10865q(pq2, "status");
        String str = pq2.f11924a;
        nativeVpnModule = NativeVpnModule.instance;
        if (nativeVpnModule != null) {
            WritableMap createMap = Arguments.createMap();
            createMap.putString("status", str);
            nativeVpnModule.emitOnVpnStatus(createMap);
        } else {
            Log.d("NativeVpnModule", "emitVpnStatus: instance is null, event dropped (status=" + str + ")");
        }
    }
}
