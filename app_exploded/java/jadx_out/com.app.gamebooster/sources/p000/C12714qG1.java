package p000;

import java.util.Arrays;

/* renamed from: qG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12714qG1 {

    /* renamed from: a */
    public final long f55414a;

    /* renamed from: b */
    public final long f55415b;

    /* renamed from: c */
    public final long f55416c;

    /* renamed from: d */
    public final long f55417d;

    /* renamed from: e */
    public final long f55418e;

    /* renamed from: f */
    public final float[] f55419f;

    /* renamed from: g */
    public final C7835ol f55420g;

    public C12714qG1(long j, long j2, long j3, long j4, long j5, float[] fArr, C7835ol c7835ol) {
        this.f55414a = j;
        this.f55415b = j2;
        this.f55416c = j3;
        this.f55417d = j4;
        this.f55418e = j5;
        this.f55419f = fArr;
        this.f55420g = c7835ol;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L5
            goto L65
        L5:
            r1 = 0
            if (r7 == 0) goto L66
            java.lang.Class<qG1> r2 = p000.C12714qG1.class
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L11
            goto L66
        L11:
            qG1 r7 = (p000.C12714qG1) r7
            long r2 = r6.f55414a
            long r4 = r7.f55414a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1c
            goto L66
        L1c:
            long r2 = r6.f55415b
            long r4 = r7.f55415b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L25
            goto L66
        L25:
            long r2 = r6.f55418e
            long r4 = r7.f55418e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2e
            goto L66
        L2e:
            long r2 = r6.f55416c
            long r4 = r7.f55416c
            boolean r2 = p000.C14125yx0.m36232a(r2, r4)
            if (r2 != 0) goto L39
            goto L66
        L39:
            long r2 = r6.f55417d
            long r4 = r7.f55417d
            boolean r2 = p000.C14125yx0.m36232a(r2, r4)
            if (r2 != 0) goto L44
            goto L66
        L44:
            float[] r2 = r7.f55419f
            float[] r3 = r6.f55419f
            if (r3 != 0) goto L50
            if (r2 != 0) goto L4e
            r2 = r0
            goto L57
        L4e:
            r2 = r1
            goto L57
        L50:
            if (r2 != 0) goto L53
            goto L4e
        L53:
            boolean r2 = r3.equals(r2)
        L57:
            if (r2 != 0) goto L5a
            goto L66
        L5a:
            ol r2 = r6.f55420g
            ol r7 = r7.f55420g
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L65
            goto L66
        L65:
            return r0
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12714qG1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int m4799f = AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(Long.hashCode(this.f55414a) * 31, 31, this.f55415b), 31, this.f55418e), 31, this.f55416c), 31, this.f55417d);
        float[] fArr = this.f55419f;
        return this.f55420g.hashCode() + ((m4799f + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
