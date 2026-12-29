package p000;

import android.app.PendingIntent;

/* renamed from: sa1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13080sa1 {

    /* renamed from: a */
    public final String f57065a;

    /* renamed from: b */
    public final String f57066b;

    /* renamed from: c */
    public final String f57067c;

    /* renamed from: d */
    public final int f57068d;

    /* renamed from: e */
    public final int f57069e;

    /* renamed from: f */
    public final PendingIntent f57070f;

    public C13080sa1(String str, String str2, String str3, PendingIntent pendingIntent, int i) {
        int i2 = (i & 8) != 0 ? 2131755011 : 2131231277;
        int i3 = (i & 32) != 0 ? 0 : 1;
        this.f57065a = str;
        this.f57066b = str2;
        this.f57067c = str3;
        this.f57068d = i2;
        this.f57069e = i3;
        this.f57070f = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13080sa1)) {
            return false;
        }
        C13080sa1 c13080sa1 = (C13080sa1) obj;
        return this.f57065a.equals(c13080sa1.f57065a) && this.f57066b.equals(c13080sa1.f57066b) && this.f57067c.equals(c13080sa1.f57067c) && this.f57068d == c13080sa1.f57068d && this.f57069e == c13080sa1.f57069e && this.f57070f.equals(c13080sa1.f57070f);
    }

    public final int hashCode() {
        return this.f57070f.hashCode() + GD0.m2519a(this.f57069e, AbstractC13186t92.m34587e(GD0.m2519a(this.f57068d, AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.f57065a.hashCode() * 31, 31, this.f57066b), 31, this.f57067c), 31), 31, true), 31);
    }

    public final String toString() {
        StringBuilder m34593k = AbstractC13186t92.m34593k("NotificationConfig(channelId=", this.f57065a, ", title=", this.f57066b, ", body=");
        AbstractC8323vk.m35208s(this.f57068d, this.f57067c, ", smallIcon=", ", autoCancel=true, priority=", m34593k);
        m34593k.append(this.f57069e);
        m34593k.append(", contentIntent=");
        m34593k.append(this.f57070f);
        m34593k.append(")");
        return m34593k.toString();
    }
}
