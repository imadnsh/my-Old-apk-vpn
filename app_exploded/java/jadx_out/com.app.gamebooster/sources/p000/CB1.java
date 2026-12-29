package p000;

import android.graphics.Rect;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5192n4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CB1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    public final Rect f1701a;

    /* renamed from: b */
    public final int f1702b;

    /* renamed from: c */
    public boolean f1703c = false;

    /* renamed from: d */
    public int f1704d = 0;

    /* renamed from: e */
    public int f1705e = 0;

    /* renamed from: f */
    public final /* synthetic */ EB1 f1706f;

    public CB1(EB1 eb1) {
        this.f1706f = eb1;
        AbstractC1676ZI.m8905E(eb1.getContext().getApplicationContext());
        this.f1701a = new Rect();
        this.f1702b = (int) AbstractC13263th0.m34703X(60.0f);
    }

    /* renamed from: a */
    public static WritableMap m1121a(double d, double d2, double d3, double d4) {
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putDouble("height", d4);
        createMap2.putDouble(C5192n4.f36679g, d2);
        createMap2.putDouble("width", d3);
        createMap2.putDouble(C5192n4.f36680h, d);
        createMap.putMap("endCoordinates", createMap2);
        createMap.putString("easing", "keyboard");
        createMap.putDouble("duration", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        return createMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d5, code lost:
    
        r2 = r2.getDisplayCutout();
     */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onGlobalLayout() {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.CB1.onGlobalLayout():void");
    }
}
