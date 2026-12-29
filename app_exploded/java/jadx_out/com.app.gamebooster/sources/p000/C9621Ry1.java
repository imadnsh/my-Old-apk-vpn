package p000;

import com.adjust.sdk.Constants;
import com.facebook.react.bridge.WritableNativeMap;
import com.ironsource.mediationsdk.C5142d;
import kotlin.Pair;

/* renamed from: Ry1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9621Ry1 {

    /* renamed from: c */
    public static final Object f13551c = AbstractC10949fW0.m29437j0(new Pair(23, "select"), new Pair(66, "select"), new Pair(62, "select"), new Pair(85, "playPause"), new Pair(89, "rewind"), new Pair(90, "fastForward"), new Pair(86, "stop"), new Pair(87, C5142d.f36182D), new Pair(88, "previous"), new Pair(19, "up"), new Pair(22, "right"), new Pair(20, "down"), new Pair(21, "left"), new Pair(165, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH), new Pair(82, "menu"));

    /* renamed from: a */
    public final EB1 f13552a;

    /* renamed from: b */
    public int f13553b = -1;

    public C9621Ry1(EB1 eb1) {
        this.f13552a = eb1;
    }

    /* renamed from: a */
    public final void m6552a(int i, int i2, String str) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i2);
        if (i != -1) {
            writableNativeMap.putInt("tag", i);
        }
        this.f13552a.m1813l("onHWKeyEvent", writableNativeMap);
    }
}
