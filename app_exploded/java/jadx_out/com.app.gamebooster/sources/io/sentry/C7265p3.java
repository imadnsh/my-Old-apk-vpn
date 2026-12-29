package io.sentry;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.ads.BuildConfig;
import io.sentry.protocol.C7307w;
import io.sentry.protocol.EnumC7278H;
import io.sentry.util.AbstractC7386b;
import p000.C8500yQ;
import p000.O02;

/* renamed from: io.sentry.p3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7265p3 extends C7185h3 {

    /* renamed from: s */
    public static final EnumC7278H f48909s = EnumC7278H.CUSTOM;

    /* renamed from: p */
    public String f48910p;

    /* renamed from: q */
    public EnumC7278H f48911q;

    /* renamed from: r */
    public final O02 f48912r;

    public C7265p3(String str, EnumC7278H enumC7278H, String str2, O02 o02) {
        super(new C7307w(), new C7226j3(), str2, null);
        AbstractC7386b.m31279t(str, "name is required");
        this.f48910p = str;
        this.f48911q = enumC7278H;
        m31125a(o02);
        this.f48771m = AbstractC7386b.m31267h(null, o02 == null ? null : (Boolean) o02.f10593a, o02 == null ? null : (Double) o02.f10594b, o02 == null ? null : (Double) o02.f10595c);
    }

    /* renamed from: b */
    public static C7265p3 m31209b(C8500yQ c8500yQ) {
        O02 o02;
        Boolean bool = (Boolean) c8500yQ.f61106e;
        C7125c c7125c = (C7125c) c8500yQ.f61107f;
        Double d = c7125c.f48588c;
        if (bool == null) {
            o02 = null;
        } else {
            Double d2 = c7125c.f48589d;
            o02 = new O02(bool, d, Double.valueOf(d2 == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2.doubleValue()));
        }
        return new C7265p3((C7307w) c8500yQ.f61103b, (C7226j3) c8500yQ.f61104c, (C7226j3) c8500yQ.f61105d, o02, c7125c);
    }

    public C7265p3(C7307w c7307w, C7226j3 c7226j3, C7226j3 c7226j32, O02 o02, C7125c c7125c) {
        super(c7307w, c7226j3, BuildConfig.FLAVOR, c7226j32);
        this.f48910p = "<unlabeled transaction>";
        this.f48912r = o02;
        this.f48911q = f48909s;
        this.f48771m = AbstractC7386b.m31267h(c7125c, o02 == null ? null : (Boolean) o02.f10593a, o02 == null ? null : (Double) o02.f10594b, o02 != null ? (Double) o02.f10595c : null);
    }
}
