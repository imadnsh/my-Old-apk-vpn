package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: RD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1150RD {

    /* renamed from: b */
    public int f12948b;

    /* renamed from: c */
    public boolean f12949c;

    /* renamed from: d */
    public final C7662mE f12950d;

    /* renamed from: e */
    public final int f12951e;

    /* renamed from: f */
    public C1150RD f12952f;

    /* renamed from: i */
    public CX1 f12955i;

    /* renamed from: a */
    public HashSet f12947a = null;

    /* renamed from: g */
    public int f12953g = 0;

    /* renamed from: h */
    public int f12954h = Integer.MIN_VALUE;

    public C1150RD(C7662mE c7662mE, int i) {
        this.f12950d = c7662mE;
        this.f12951e = i;
    }

    /* renamed from: a */
    public final void m6269a(C1150RD c1150rd, int i) {
        m6270b(c1150rd, i, Integer.MIN_VALUE, false);
    }

    /* renamed from: b */
    public final boolean m6270b(C1150RD c1150rd, int i, int i2, boolean z) {
        if (c1150rd == null) {
            m6278j();
            return true;
        }
        if (!z && !m6277i(c1150rd)) {
            return false;
        }
        this.f12952f = c1150rd;
        if (c1150rd.f12947a == null) {
            c1150rd.f12947a = new HashSet();
        }
        HashSet hashSet = this.f12952f.f12947a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f12953g = i;
        this.f12954h = i2;
        return true;
    }

    /* renamed from: c */
    public final void m6271c(int i, Os2 os2, ArrayList arrayList) {
        HashSet hashSet = this.f12947a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C90.m1049A(((C1150RD) it.next()).f12950d, i, arrayList, os2);
            }
        }
    }

    /* renamed from: d */
    public final int m6272d() {
        if (this.f12949c) {
            return this.f12948b;
        }
        return 0;
    }

    /* renamed from: e */
    public final int m6273e() {
        C1150RD c1150rd;
        if (this.f12950d.f52249g0 == 8) {
            return 0;
        }
        int i = this.f12954h;
        return (i == Integer.MIN_VALUE || (c1150rd = this.f12952f) == null || c1150rd.f12950d.f52249g0 != 8) ? this.f12953g : i;
    }

    /* renamed from: f */
    public final C1150RD m6274f() {
        int i = this.f12951e;
        int m4582A = AbstractC0804Lz.m4582A(i);
        C7662mE c7662mE = this.f12950d;
        switch (m4582A) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return c7662mE.f52220K;
            case 2:
                return c7662mE.f52221L;
            case 3:
                return c7662mE.f52218I;
            case 4:
                return c7662mE.f52219J;
            default:
                throw new AssertionError(AbstractC8323vk.m35213x(i));
        }
    }

    /* renamed from: g */
    public final boolean m6275g() {
        HashSet hashSet = this.f12947a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C1150RD) it.next()).m6274f().m6276h()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final boolean m6276h() {
        return this.f12952f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0063 A[RETURN] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m6277i(p000.C1150RD r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L5
            goto L65
        L5:
            mE r1 = r11.f12950d
            int r11 = r11.f12951e
            r2 = 6
            int r3 = r10.f12951e
            r4 = 1
            if (r11 != r3) goto L1c
            if (r3 != r2) goto L63
            boolean r11 = r1.f52214E
            if (r11 == 0) goto L65
            mE r11 = r10.f12950d
            boolean r11 = r11.f52214E
            if (r11 != 0) goto L63
            goto L65
        L1c:
            int r5 = p000.AbstractC0804Lz.m4582A(r3)
            r6 = 4
            r7 = 2
            r8 = 9
            r9 = 8
            switch(r5) {
                case 0: goto L65;
                case 1: goto L53;
                case 2: goto L3f;
                case 3: goto L53;
                case 4: goto L3f;
                case 5: goto L3a;
                case 6: goto L33;
                case 7: goto L65;
                case 8: goto L65;
                default: goto L29;
            }
        L29:
            java.lang.AssertionError r11 = new java.lang.AssertionError
            java.lang.String r0 = p000.AbstractC8323vk.m35213x(r3)
            r11.<init>(r0)
            throw r11
        L33:
            if (r11 == r2) goto L65
            if (r11 == r9) goto L65
            if (r11 == r8) goto L65
            goto L63
        L3a:
            if (r11 == r7) goto L65
            if (r11 != r6) goto L63
            goto L65
        L3f:
            r2 = 3
            if (r11 == r2) goto L48
            r2 = 5
            if (r11 != r2) goto L46
            goto L48
        L46:
            r2 = r0
            goto L49
        L48:
            r2 = r4
        L49:
            boolean r1 = r1 instanceof p000.C9858Wi0
            if (r1 == 0) goto L52
            if (r2 != 0) goto L63
            if (r11 != r8) goto L65
            goto L63
        L52:
            return r2
        L53:
            if (r11 == r7) goto L5a
            if (r11 != r6) goto L58
            goto L5a
        L58:
            r2 = r0
            goto L5b
        L5a:
            r2 = r4
        L5b:
            boolean r1 = r1 instanceof p000.C9858Wi0
            if (r1 == 0) goto L64
            if (r2 != 0) goto L63
            if (r11 != r9) goto L65
        L63:
            return r4
        L64:
            return r2
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1150RD.m6277i(RD):boolean");
    }

    /* renamed from: j */
    public final void m6278j() {
        HashSet hashSet;
        C1150RD c1150rd = this.f12952f;
        if (c1150rd != null && (hashSet = c1150rd.f12947a) != null) {
            hashSet.remove(this);
            if (this.f12952f.f12947a.size() == 0) {
                this.f12952f.f12947a = null;
            }
        }
        this.f12947a = null;
        this.f12952f = null;
        this.f12953g = 0;
        this.f12954h = Integer.MIN_VALUE;
        this.f12949c = false;
        this.f12948b = 0;
    }

    /* renamed from: k */
    public final void m6279k() {
        CX1 cx1 = this.f12955i;
        if (cx1 == null) {
            this.f12955i = new CX1(1);
        } else {
            cx1.m1232c();
        }
    }

    /* renamed from: l */
    public final void m6280l(int i) {
        this.f12948b = i;
        this.f12949c = true;
    }

    public final String toString() {
        return this.f12950d.f52251h0 + ":" + AbstractC8323vk.m35213x(this.f12951e);
    }
}
