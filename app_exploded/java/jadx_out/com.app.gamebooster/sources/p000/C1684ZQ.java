package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: ZQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1684ZQ implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public int f19255a = -1;

    /* renamed from: b */
    public int f19256b;

    /* renamed from: c */
    public int f19257c;

    /* renamed from: d */
    public C8754Bx0 f19258d;

    /* renamed from: e */
    public int f19259e;

    /* renamed from: f */
    public final /* synthetic */ C1751aR f19260f;

    public C1684ZQ(C1751aR c1751aR) {
        this.f19260f = c1751aR;
        int m29587r = C10987fk0.m29587r(0, 0, c1751aR.f20049a.length());
        this.f19256b = m29587r;
        this.f19257c = m29587r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8960a() {
        /*
            r7 = this;
            int r0 = r7.f19257c
            r1 = 0
            if (r0 >= 0) goto Lb
            r7.f19255a = r1
            r0 = 0
            r7.f19258d = r0
            return
        Lb:
            aR r2 = r7.f19260f
            int r3 = r2.f20050b
            r4 = -1
            r5 = 1
            if (r3 <= 0) goto L1a
            int r6 = r7.f19259e
            int r6 = r6 + r5
            r7.f19259e = r6
            if (r6 >= r3) goto L22
        L1a:
            java.lang.CharSequence r3 = r2.f20049a
            int r3 = r3.length()
            if (r0 <= r3) goto L34
        L22:
            Bx0 r0 = new Bx0
            int r1 = r7.f19256b
            java.lang.CharSequence r2 = r2.f20049a
            int r2 = p000.AbstractC13814x12.m35593E0(r2)
            r0.<init>(r1, r2, r5)
            r7.f19258d = r0
            r7.f19257c = r4
            goto L79
        L34:
            kotlin.jvm.functions.Function2 r0 = r2.f20051c
            java.lang.CharSequence r3 = r2.f20049a
            int r6 = r7.f19257c
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r0.invoke(r3, r6)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 != 0) goto L58
            Bx0 r0 = new Bx0
            int r1 = r7.f19256b
            java.lang.CharSequence r2 = r2.f20049a
            int r2 = p000.AbstractC13814x12.m35593E0(r2)
            r0.<init>(r1, r2, r5)
            r7.f19258d = r0
            r7.f19257c = r4
            goto L79
        L58:
            java.lang.Object r2 = r0.f51157a
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f51158b
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r7.f19256b
            Bx0 r3 = p000.C10987fk0.m29598w0(r3, r2)
            r7.f19258d = r3
            int r2 = r2 + r0
            r7.f19256b = r2
            if (r0 != 0) goto L76
            r1 = r5
        L76:
            int r2 = r2 + r1
            r7.f19257c = r2
        L79:
            r7.f19255a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1684ZQ.m8960a():void");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f19255a == -1) {
            m8960a();
        }
        return this.f19255a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f19255a == -1) {
            m8960a();
        }
        if (this.f19255a == 0) {
            throw new NoSuchElementException();
        }
        C8754Bx0 c8754Bx0 = this.f19258d;
        AbstractC10379bz0.m10863o(c8754Bx0, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f19258d = null;
        this.f19255a = -1;
        return c8754Bx0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
