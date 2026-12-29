package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class II0 implements InterfaceC7746nZ {

    /* renamed from: a */
    public final String f6275a;

    /* renamed from: b */
    public final int f6276b;

    /* renamed from: c */
    public final ParsableByteArray f6277c;

    /* renamed from: d */
    public final ParsableBitArray f6278d;

    /* renamed from: e */
    public Yc2 f6279e;

    /* renamed from: f */
    public String f6280f;

    /* renamed from: g */
    public Format f6281g;

    /* renamed from: h */
    public int f6282h;

    /* renamed from: i */
    public int f6283i;

    /* renamed from: j */
    public int f6284j;

    /* renamed from: k */
    public int f6285k;

    /* renamed from: l */
    public long f6286l;

    /* renamed from: m */
    public boolean f6287m;

    /* renamed from: n */
    public int f6288n;

    /* renamed from: o */
    public int f6289o;

    /* renamed from: p */
    public int f6290p;

    /* renamed from: q */
    public boolean f6291q;

    /* renamed from: r */
    public long f6292r;

    /* renamed from: s */
    public int f6293s;

    /* renamed from: t */
    public long f6294t;

    /* renamed from: u */
    public int f6295u;

    /* renamed from: v */
    public String f6296v;

    public II0(String str, int i) {
        this.f6275a = str;
        this.f6276b = i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(1024);
        this.f6277c = parsableByteArray;
        this.f6278d = new ParsableBitArray(parsableByteArray.getData());
        this.f6286l = C1848C.TIME_UNSET;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x01a3, code lost:
    
        if (r19.f6287m == false) goto L89;
     */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r20) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.II0.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f6282h = 0;
        this.f6286l = C1848C.TIME_UNSET;
        this.f6287m = false;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f6279e = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
        c1350ul.m7302c();
        this.f6280f = (String) c1350ul.f15343e;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f6286l = j;
    }
}
