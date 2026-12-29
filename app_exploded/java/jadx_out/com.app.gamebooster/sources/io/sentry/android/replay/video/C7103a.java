package io.sentry.android.replay.video;

import java.io.File;
import p000.AbstractC10379bz0;
import p000.GD0;

/* renamed from: io.sentry.android.replay.video.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7103a {

    /* renamed from: a */
    public final File f48532a;

    /* renamed from: b */
    public final int f48533b;

    /* renamed from: c */
    public final int f48534c;

    /* renamed from: d */
    public final int f48535d;

    /* renamed from: e */
    public final int f48536e;

    /* renamed from: f */
    public final String f48537f = "video/avc";

    public C7103a(File file, int i, int i2, int i3, int i4) {
        this.f48532a = file;
        this.f48533b = i;
        this.f48534c = i2;
        this.f48535d = i3;
        this.f48536e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7103a)) {
            return false;
        }
        C7103a c7103a = (C7103a) obj;
        return AbstractC10379bz0.m10859k(this.f48532a, c7103a.f48532a) && this.f48533b == c7103a.f48533b && this.f48534c == c7103a.f48534c && this.f48535d == c7103a.f48535d && this.f48536e == c7103a.f48536e && AbstractC10379bz0.m10859k(this.f48537f, c7103a.f48537f);
    }

    public final int hashCode() {
        return this.f48537f.hashCode() + GD0.m2519a(this.f48536e, GD0.m2519a(this.f48535d, GD0.m2519a(this.f48534c, GD0.m2519a(this.f48533b, this.f48532a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MuxerConfig(file=");
        sb.append(this.f48532a);
        sb.append(", recordingWidth=");
        sb.append(this.f48533b);
        sb.append(", recordingHeight=");
        sb.append(this.f48534c);
        sb.append(", frameRate=");
        sb.append(this.f48535d);
        sb.append(", bitRate=");
        sb.append(this.f48536e);
        sb.append(", mimeType=");
        return GD0.m2531m(sb, this.f48537f, ')');
    }
}
