package p000;

import java.util.ArrayList;

/* renamed from: Db0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8817Db0 {

    /* renamed from: a */
    public final ArrayList f2773a;

    /* renamed from: b */
    public final char f2774b;

    /* renamed from: c */
    public final double f2775c;

    /* renamed from: d */
    public final String f2776d;

    /* renamed from: e */
    public final String f2777e;

    public C8817Db0(ArrayList arrayList, char c, double d, String str, String str2) {
        this.f2773a = arrayList;
        this.f2774b = c;
        this.f2775c = d;
        this.f2776d = str;
        this.f2777e = str2;
    }

    /* renamed from: a */
    public static int m1547a(char c, String str, String str2) {
        return str2.hashCode() + AbstractC13186t92.m34585c(c * 31, 31, str);
    }

    public final int hashCode() {
        return m1547a(this.f2774b, this.f2777e, this.f2776d);
    }
}
