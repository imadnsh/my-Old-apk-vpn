package io.sentry.android.replay;

import java.io.File;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;
import p000.GD0;

/* renamed from: io.sentry.android.replay.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7063d {

    /* renamed from: a */
    public final File f48402a;

    /* renamed from: b */
    public final int f48403b;

    /* renamed from: c */
    public final long f48404c;

    public C7063d(File file, int i, long j) {
        this.f48402a = file;
        this.f48403b = i;
        this.f48404c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7063d)) {
            return false;
        }
        C7063d c7063d = (C7063d) obj;
        return AbstractC10379bz0.m10859k(this.f48402a, c7063d.f48402a) && this.f48403b == c7063d.f48403b && this.f48404c == c7063d.f48404c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48404c) + GD0.m2519a(this.f48403b, this.f48402a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeneratedVideo(video=");
        sb.append(this.f48402a);
        sb.append(", frameCount=");
        sb.append(this.f48403b);
        sb.append(", duration=");
        return AbstractC8432xM.m35721g(sb, this.f48404c, ')');
    }
}
