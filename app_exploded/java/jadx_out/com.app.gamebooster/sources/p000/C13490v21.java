package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: v21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13490v21 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final long f58796a;

    /* renamed from: b */
    public final ParsableByteArray f58797b;

    /* renamed from: c */
    public final C21 f58798c;

    /* renamed from: d */
    public final C13909xf0 f58799d;

    /* renamed from: e */
    public final C13132sr2 f58800e;

    /* renamed from: f */
    public final C6500eU f58801f;

    /* renamed from: g */
    public InterfaceC12846r50 f58802g;

    /* renamed from: h */
    public Yc2 f58803h;

    /* renamed from: i */
    public Yc2 f58804i;

    /* renamed from: j */
    public int f58805j;

    /* renamed from: k */
    public Metadata f58806k;

    /* renamed from: l */
    public long f58807l;

    /* renamed from: m */
    public long f58808m;

    /* renamed from: n */
    public long f58809n;

    /* renamed from: o */
    public int f58810o;

    /* renamed from: p */
    public ZO1 f58811p;

    /* renamed from: q */
    public boolean f58812q;

    /* renamed from: r */
    public boolean f58813r;

    /* renamed from: s */
    public long f58814s;

    public C13490v21(int i) {
        this(C1848C.TIME_UNSET);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (r4 != 1231971951) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x037d  */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r58, p000.E80 r59) {
        /*
            Method dump skipped, instructions count: 1343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13490v21.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        return m35046f(interfaceC12520p50, true);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f58805j = 0;
        this.f58807l = C1848C.TIME_UNSET;
        this.f58808m = 0L;
        this.f58810o = 0;
        this.f58814s = j2;
        ZO1 zo1 = this.f58811p;
        if (!(zo1 instanceof AbstractC8910Eu0) || ((AbstractC8910Eu0) zo1).m2029a(j2)) {
            return;
        }
        this.f58813r = true;
        this.f58804i = this.f58801f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.mo5275e() > (r2 - 4)) goto L12;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m35045d(p000.InterfaceC12520p50 r9) {
        /*
            r8 = this;
            ZO1 r0 = r8.f58811p
            r1 = 1
            if (r0 == 0) goto L1b
            long r2 = r0.mo2059f()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1b
            long r4 = r9.mo5275e()
            r6 = 4
            long r2 = r2 - r6
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1b
            goto L29
        L1b:
            androidx.media3.common.util.ParsableByteArray r0 = r8.f58797b     // Catch: java.io.EOFException -> L29
            byte[] r0 = r0.getData()     // Catch: java.io.EOFException -> L29
            r2 = 0
            r3 = 4
            boolean r9 = r9.mo5271a(r0, r2, r3, r1)     // Catch: java.io.EOFException -> L29
            r9 = r9 ^ r1
            return r9
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13490v21.m35045d(p50):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r19 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r18.mo5279i(r3 + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
    
        r17.f58805j = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
    
        r18.mo5272b();
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m35046f(p000.InterfaceC12520p50 r18, boolean r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            if (r19 == 0) goto La
            r2 = 32768(0x8000, float:4.5918E-41)
            goto Lc
        La:
            r2 = 131072(0x20000, float:1.83671E-40)
        Lc:
            r1.mo5272b()
            long r3 = r1.getPosition()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 0
            r5 = 0
            if (r3 != 0) goto L38
            sr2 r3 = r0.f58800e
            androidx.media3.common.Metadata r3 = r3.m34442S(r1, r4)
            r0.f58806k = r3
            if (r3 == 0) goto L2a
            xf0 r6 = r0.f58799d
            r6.m35819b(r3)
        L2a:
            long r6 = r1.mo5275e()
            int r3 = (int) r6
            if (r19 != 0) goto L34
            r1.mo5279i(r3)
        L34:
            r6 = r5
        L35:
            r7 = r6
            r8 = r7
            goto L3b
        L38:
            r3 = r5
            r6 = r3
            goto L35
        L3b:
            boolean r9 = r17.m35045d(r18)
            r10 = 1
            if (r9 == 0) goto L4b
            if (r7 <= 0) goto L45
            goto L99
        L45:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L4b:
            androidx.media3.common.util.ParsableByteArray r9 = r0.f58797b
            r9.setPosition(r5)
            int r9 = r9.readInt()
            if (r6 == 0) goto L64
            long r11 = (long) r6
            r13 = -128000(0xfffffffffffe0c00, float:NaN)
            r13 = r13 & r9
            long r13 = (long) r13
            r15 = -128000(0xfffffffffffe0c00, double:NaN)
            long r11 = r11 & r15
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 != 0) goto L6b
        L64:
            int r11 = p000.AbstractC9028Gz0.m2857O(r9)
            r12 = -1
            if (r11 != r12) goto L8b
        L6b:
            int r6 = r8 + 1
            if (r8 != r2) goto L79
            if (r19 == 0) goto L72
            return r5
        L72:
            java.lang.String r1 = "Searched too many bytes."
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r4)
            throw r1
        L79:
            if (r19 == 0) goto L84
            r1.mo5272b()
            int r7 = r3 + r6
            r1.mo5276f(r7)
            goto L87
        L84:
            r1.mo5279i(r10)
        L87:
            r7 = r5
            r8 = r6
            r6 = r7
            goto L3b
        L8b:
            int r7 = r7 + 1
            if (r7 != r10) goto L96
            C21 r6 = r0.f58798c
            r6.m997a(r9)
            r6 = r9
            goto La6
        L96:
            r9 = 4
            if (r7 != r9) goto La6
        L99:
            if (r19 == 0) goto La0
            int r3 = r3 + r8
            r1.mo5279i(r3)
            goto La3
        La0:
            r1.mo5272b()
        La3:
            r0.f58805j = r6
            return r10
        La6:
            int r11 = r11 + (-4)
            r1.mo5276f(r11)
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13490v21.m35046f(p50, boolean):boolean");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f58802g = interfaceC12846r50;
        Yc2 mo4490n = interfaceC12846r50.mo4490n(0, 1);
        this.f58803h = mo4490n;
        this.f58804i = mo4490n;
        this.f58802g.mo4489k();
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }

    public C13490v21(long j) {
        this.f58796a = j;
        this.f58797b = new ParsableByteArray(10);
        this.f58798c = new C21();
        this.f58799d = new C13909xf0();
        this.f58807l = C1848C.TIME_UNSET;
        this.f58800e = new C13132sr2(17);
        C6500eU c6500eU = new C6500eU();
        this.f58801f = c6500eU;
        this.f58804i = c6500eU;
    }
}
