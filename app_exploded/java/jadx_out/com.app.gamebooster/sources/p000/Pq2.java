package p000;

import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Pq2 {

    /* renamed from: b */
    public static final Pq2 f11917b;

    /* renamed from: c */
    public static final Pq2 f11918c;

    /* renamed from: d */
    public static final Pq2 f11919d;

    /* renamed from: e */
    public static final Pq2 f11920e;

    /* renamed from: f */
    public static final Pq2 f11921f;

    /* renamed from: g */
    public static final Pq2 f11922g;

    /* renamed from: h */
    public static final /* synthetic */ Pq2[] f11923h;

    /* renamed from: a */
    public final String f11924a;

    static {
        Pq2 pq2 = new Pq2("STARTED", 0, C5126m4.i.f35966g0);
        f11917b = pq2;
        Pq2 pq22 = new Pq2("CANCELLED", 1, "cancelled");
        f11918c = pq22;
        Pq2 pq23 = new Pq2("DISCONNECTED", 2, "disconnected");
        f11919d = pq23;
        Pq2 pq24 = new Pq2("CONNECTED", 3, AndroidDynamicDeviceInfoDataSource.USB_EXTRA_CONNECTED);
        f11920e = pq24;
        Pq2 pq25 = new Pq2("CONNECTING", 4, "connecting");
        f11921f = pq25;
        Pq2 pq26 = new Pq2("DISCONNECTING", 5, "disconnecting");
        f11922g = pq26;
        Pq2[] pq2Arr = {pq2, pq22, pq23, pq24, pq25, pq26};
        f11923h = pq2Arr;
        LV1.m4405s(pq2Arr);
    }

    public Pq2(String str, int i, String str2) {
        this.f11924a = str2;
    }

    public static Pq2 valueOf(String str) {
        return (Pq2) Enum.valueOf(Pq2.class, str);
    }

    public static Pq2[] values() {
        return (Pq2[]) f11923h.clone();
    }
}
