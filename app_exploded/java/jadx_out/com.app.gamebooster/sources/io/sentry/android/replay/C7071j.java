package io.sentry.android.replay;

import java.io.File;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: io.sentry.android.replay.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7071j {

    /* renamed from: a */
    public final File f48435a;

    /* renamed from: b */
    public final long f48436b;

    /* renamed from: c */
    public final String f48437c;

    public C7071j(File file, long j, String str) {
        this.f48435a = file;
        this.f48436b = j;
        this.f48437c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7071j)) {
            return false;
        }
        C7071j c7071j = (C7071j) obj;
        return AbstractC10379bz0.m10859k(this.f48435a, c7071j.f48435a) && this.f48436b == c7071j.f48436b && AbstractC10379bz0.m10859k(this.f48437c, c7071j.f48437c);
    }

    public final int hashCode() {
        int m4799f = AbstractC9327Mm1.m4799f(this.f48435a.hashCode() * 31, 31, this.f48436b);
        String str = this.f48437c;
        return m4799f + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReplayFrame(screenshot=");
        sb.append(this.f48435a);
        sb.append(", timestamp=");
        sb.append(this.f48436b);
        sb.append(", screen=");
        return GD0.m2531m(sb, this.f48437c, ')');
    }
}
