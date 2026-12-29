package io.sentry.android.replay;

import io.sentry.EnumC6868V2;
import java.util.Date;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: io.sentry.android.replay.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7064e {

    /* renamed from: a */
    public final C7115y f48405a;

    /* renamed from: b */
    public final C7070i f48406b;

    /* renamed from: c */
    public final Date f48407c;

    /* renamed from: d */
    public final int f48408d;

    /* renamed from: e */
    public final long f48409e;

    /* renamed from: f */
    public final EnumC6868V2 f48410f;

    /* renamed from: g */
    public final String f48411g;

    /* renamed from: h */
    public final List f48412h;

    public C7064e(C7115y c7115y, C7070i c7070i, Date date, int i, long j, EnumC6868V2 enumC6868V2, String str, List list) {
        this.f48405a = c7115y;
        this.f48406b = c7070i;
        this.f48407c = date;
        this.f48408d = i;
        this.f48409e = j;
        this.f48410f = enumC6868V2;
        this.f48411g = str;
        this.f48412h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7064e)) {
            return false;
        }
        C7064e c7064e = (C7064e) obj;
        return AbstractC10379bz0.m10859k(this.f48405a, c7064e.f48405a) && AbstractC10379bz0.m10859k(this.f48406b, c7064e.f48406b) && AbstractC10379bz0.m10859k(this.f48407c, c7064e.f48407c) && this.f48408d == c7064e.f48408d && this.f48409e == c7064e.f48409e && this.f48410f == c7064e.f48410f && AbstractC10379bz0.m10859k(this.f48411g, c7064e.f48411g) && AbstractC10379bz0.m10859k(this.f48412h, c7064e.f48412h);
    }

    public final int hashCode() {
        int hashCode = (this.f48410f.hashCode() + AbstractC9327Mm1.m4799f(GD0.m2519a(this.f48408d, (this.f48407c.hashCode() + ((this.f48406b.hashCode() + (this.f48405a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f48409e)) * 31;
        String str = this.f48411g;
        return this.f48412h.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "LastSegmentData(recorderConfig=" + this.f48405a + ", cache=" + this.f48406b + ", timestamp=" + this.f48407c + ", id=" + this.f48408d + ", duration=" + this.f48409e + ", replayType=" + this.f48410f + ", screenAtStart=" + this.f48411g + ", events=" + this.f48412h + ')';
    }
}
