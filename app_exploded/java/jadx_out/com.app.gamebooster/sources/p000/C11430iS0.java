package p000;

import java.util.Map;

/* renamed from: iS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11430iS0 {

    /* renamed from: a */
    public final EnumC11756kS0 f47115a;

    /* renamed from: b */
    public final String f47116b;

    /* renamed from: c */
    public final Map f47117c;

    /* renamed from: d */
    public final Map f47118d;

    /* renamed from: e */
    public final Long f47119e;

    public C11430iS0(EnumC11756kS0 enumC11756kS0, String str, Map<String, String> map, Map<String, Boolean> map2, Long l) {
        AbstractC10379bz0.m10865q(enumC11756kS0, "severity");
        AbstractC10379bz0.m10865q(str, "body");
        AbstractC10379bz0.m10865q(map, "attributes");
        AbstractC10379bz0.m10865q(map2, "boolAttributes");
        this.f47115a = enumC11756kS0;
        this.f47116b = str;
        this.f47117c = map;
        this.f47118d = map2;
        this.f47119e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11430iS0)) {
            return false;
        }
        C11430iS0 c11430iS0 = (C11430iS0) obj;
        return this.f47115a == c11430iS0.f47115a && AbstractC10379bz0.m10859k(this.f47116b, c11430iS0.f47116b) && AbstractC10379bz0.m10859k(this.f47117c, c11430iS0.f47117c) && AbstractC10379bz0.m10859k(this.f47118d, c11430iS0.f47118d) && AbstractC10379bz0.m10859k(this.f47119e, c11430iS0.f47119e);
    }

    public final int hashCode() {
        int m4588e = AbstractC0804Lz.m4588e(AbstractC0804Lz.m4588e(AbstractC13186t92.m34585c(this.f47115a.hashCode() * 31, 31, this.f47116b), 31, this.f47117c), 31, this.f47118d);
        Long l = this.f47119e;
        return m4588e + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "LogRecord(severity=" + this.f47115a + ", body=" + this.f47116b + ", attributes=" + this.f47117c + ", boolAttributes=" + this.f47118d + ", timestampNanos=" + this.f47119e + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C11430iS0(p000.EnumC11756kS0 r2, java.lang.String r3, java.util.Map r4, java.util.Map r5, java.lang.Long r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 4
            t00 r0 = p000.C13157t00.f57499a
            if (r8 == 0) goto L7
            r4 = r0
        L7:
            r8 = r7 & 8
            if (r8 == 0) goto Lc
            r5 = r0
        Lc:
            r7 = r7 & 16
            if (r7 == 0) goto L11
            r6 = 0
        L11:
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11430iS0.<init>(kS0, java.lang.String, java.util.Map, java.util.Map, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
