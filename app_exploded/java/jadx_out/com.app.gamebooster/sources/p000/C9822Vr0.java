package p000;

import android.content.res.Resources;

/* renamed from: Vr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9822Vr0 {

    /* renamed from: a */
    public final Resources.Theme f16514a;

    /* renamed from: b */
    public final int f16515b;

    public C9822Vr0(Resources.Theme theme, int i) {
        this.f16514a = theme;
        this.f16515b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9822Vr0)) {
            return false;
        }
        C9822Vr0 c9822Vr0 = (C9822Vr0) obj;
        return AbstractC10379bz0.m10859k(this.f16514a, c9822Vr0.f16514a) && this.f16515b == c9822Vr0.f16515b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16515b) + (this.f16514a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(theme=");
        sb.append(this.f16514a);
        sb.append(", id=");
        return AbstractC8323vk.m35204o(sb, this.f16515b, ')');
    }
}
