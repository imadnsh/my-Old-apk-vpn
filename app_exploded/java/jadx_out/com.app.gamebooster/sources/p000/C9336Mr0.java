package p000;

import android.content.Context;
import android.net.Uri;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Objects;

/* renamed from: Mr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9336Mr0 {

    /* renamed from: a */
    public final String f9690a;

    /* renamed from: b */
    public final EnumC10036Zq0 f9691b;

    /* renamed from: c */
    public final Uri f9692c;

    /* renamed from: d */
    public final double f9693d;

    /* renamed from: e */
    public final boolean f9694e;

    public C9336Mr0(Context context, String str, double d, double d2, EnumC10036Zq0 enumC10036Zq0) {
        Uri m6322b;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(enumC10036Zq0, "cacheControl");
        this.f9690a = str;
        this.f9691b = enumC10036Zq0;
        try {
            m6322b = Uri.parse(str);
            if (m6322b.getScheme() == null) {
                this.f9694e = true;
                m6322b = RH1.m6322b(context, str);
            }
        } catch (NullPointerException unused) {
            this.f9694e = true;
            m6322b = RH1.m6322b(context, this.f9690a);
        }
        this.f9692c = m6322b;
        this.f9693d = d * d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C9336Mr0.class.equals(obj.getClass())) {
            return false;
        }
        C9336Mr0 c9336Mr0 = (C9336Mr0) obj;
        return Double.compare(c9336Mr0.f9693d, this.f9693d) == 0 && this.f9694e == c9336Mr0.f9694e && AbstractC10379bz0.m10859k(this.f9692c, c9336Mr0.f9692c) && AbstractC10379bz0.m10859k(this.f9690a, c9336Mr0.f9690a) && this.f9691b == c9336Mr0.f9691b;
    }

    public final int hashCode() {
        return Objects.hash(this.f9692c, this.f9690a, Double.valueOf(this.f9693d), Boolean.valueOf(this.f9694e), this.f9691b);
    }

    public /* synthetic */ C9336Mr0(Context context, String str, EnumC10036Zq0 enumC10036Zq0, int i) {
        this(context, str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (i & 16) != 0 ? EnumC10036Zq0.f19621a : enumC10036Zq0);
    }
}
