package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ag1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8667Ag1 {

    /* renamed from: a */
    public final String f433a;

    /* renamed from: b */
    public final String f434b;

    /* renamed from: c */
    public final Integer f435c;

    /* renamed from: d */
    public final Long f436d;

    /* renamed from: e */
    public final String f437e;

    public C8667Ag1() {
        this(null, null, null, null, null, 31, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8667Ag1)) {
            return false;
        }
        C8667Ag1 c8667Ag1 = (C8667Ag1) obj;
        return AbstractC10379bz0.m10859k(this.f433a, c8667Ag1.f433a) && AbstractC10379bz0.m10859k(this.f434b, c8667Ag1.f434b) && AbstractC10379bz0.m10859k(this.f435c, c8667Ag1.f435c) && AbstractC10379bz0.m10859k(this.f436d, c8667Ag1.f436d) && AbstractC10379bz0.m10859k(this.f437e, c8667Ag1.f437e);
    }

    public final int hashCode() {
        String str = this.f433a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f434b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f435c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f436d;
        int hashCode4 = (hashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.f437e;
        return hashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OptionalHeaders(cacheKey=");
        sb.append(this.f433a);
        sb.append(", rywToken=");
        sb.append(this.f434b);
        sb.append(", retryCount=");
        sb.append(this.f435c);
        sb.append(", sessionDuration=");
        sb.append(this.f436d);
        sb.append(", jwt=");
        return GD0.m2531m(sb, this.f437e, ')');
    }

    public C8667Ag1(String str, String str2, Integer num, Long l, String str3) {
        this.f433a = str;
        this.f434b = str2;
        this.f435c = num;
        this.f436d = l;
        this.f437e = str3;
    }

    public /* synthetic */ C8667Ag1(String str, String str2, Integer num, Long l, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str3);
    }
}
