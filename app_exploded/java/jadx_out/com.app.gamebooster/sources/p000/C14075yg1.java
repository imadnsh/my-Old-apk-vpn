package p000;

import android.text.TextUtils;

/* renamed from: yg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14075yg1 {

    /* renamed from: e */
    public static final C13750wg1 f61328e = new C13750wg1();

    /* renamed from: a */
    public final Object f61329a;

    /* renamed from: b */
    public final InterfaceC13913xg1 f61330b;

    /* renamed from: c */
    public final String f61331c;

    /* renamed from: d */
    public volatile byte[] f61332d;

    public C14075yg1(String str, Object obj, InterfaceC13913xg1 interfaceC13913xg1) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f61331c = str;
        this.f61329a = obj;
        this.f61330b = interfaceC13913xg1;
    }

    /* renamed from: a */
    public static C14075yg1 m36169a(Object obj, String str) {
        return new C14075yg1(str, obj, f61328e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C14075yg1) {
            return this.f61331c.equals(((C14075yg1) obj).f61331c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61331c.hashCode();
    }

    public final String toString() {
        return AbstractC0804Lz.m4595l(this.f61331c, "'}", new StringBuilder("Option{key='"));
    }
}
