package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.Ug */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3662Ug {

    /* renamed from: a */
    private final boolean f29994a;

    /* renamed from: b */
    private final boolean f29995b;

    /* renamed from: c */
    private final boolean f29996c;

    public C3662Ug(boolean z, boolean z2, boolean z3) {
        this.f29994a = z;
        this.f29995b = z2;
        this.f29996c = z3;
    }

    /* renamed from: a */
    public final boolean m19867a() {
        return this.f29994a;
    }

    /* renamed from: b */
    public final boolean m19868b() {
        return this.f29995b;
    }

    /* renamed from: c */
    public final boolean m19869c() {
        return this.f29996c;
    }

    /* renamed from: d */
    public final boolean m19870d() {
        return this.f29996c;
    }

    /* renamed from: e */
    public final boolean m19871e() {
        return this.f29994a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3662Ug)) {
            return false;
        }
        C3662Ug c3662Ug = (C3662Ug) obj;
        return this.f29994a == c3662Ug.f29994a && this.f29995b == c3662Ug.f29995b && this.f29996c == c3662Ug.f29996c;
    }

    /* renamed from: f */
    public final boolean m19872f() {
        return this.f29995b;
    }

    /* renamed from: g */
    public final JSONObject m19873g() {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put(C5383v8.f38077k, this.f29994a).put(C5383v8.f38078l, this.f29995b).put(C5383v8.f38079m, this.f29996c);
        AbstractC10379bz0.m10864p(put, "put(...)");
        return put;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f29996c) + AbstractC13186t92.m34587e(Boolean.hashCode(this.f29994a) * 31, 31, this.f29995b);
    }

    public String toString() {
        return "ViewVisibilityParams(isVisible=" + this.f29994a + ", isWindowVisible=" + this.f29995b + ", isShown=" + this.f29996c + ")";
    }

    /* renamed from: a */
    public final C3662Ug m19866a(boolean z, boolean z2, boolean z3) {
        return new C3662Ug(z, z2, z3);
    }

    /* renamed from: a */
    public static /* synthetic */ C3662Ug m19865a(C3662Ug c3662Ug, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = c3662Ug.f29994a;
        }
        if ((i & 2) != 0) {
            z2 = c3662Ug.f29995b;
        }
        if ((i & 4) != 0) {
            z3 = c3662Ug.f29996c;
        }
        return c3662Ug.m19866a(z, z2, z3);
    }
}
