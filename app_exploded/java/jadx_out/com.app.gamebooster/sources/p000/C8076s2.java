package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: s2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8076s2 implements InterfaceC7746nZ {

    /* renamed from: a */
    public final ParsableBitArray f56630a;

    /* renamed from: b */
    public final ParsableByteArray f56631b;

    /* renamed from: c */
    public final String f56632c;

    /* renamed from: d */
    public final int f56633d;

    /* renamed from: e */
    public String f56634e;

    /* renamed from: f */
    public Yc2 f56635f;

    /* renamed from: g */
    public int f56636g;

    /* renamed from: h */
    public int f56637h;

    /* renamed from: i */
    public boolean f56638i;

    /* renamed from: j */
    public long f56639j;

    /* renamed from: k */
    public Format f56640k;

    /* renamed from: l */
    public int f56641l;

    /* renamed from: m */
    public long f56642m;

    public C8076s2() {
        this(null, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x028f  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r23) {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8076s2.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f56636g = 0;
        this.f56637h = 0;
        this.f56638i = false;
        this.f56642m = C1848C.TIME_UNSET;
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
        this.f56634e = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        this.f56635f = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f56642m = j;
    }

    public C8076s2(String str, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[128]);
        this.f56630a = parsableBitArray;
        this.f56631b = new ParsableByteArray(parsableBitArray.data);
        this.f56636g = 0;
        this.f56642m = C1848C.TIME_UNSET;
        this.f56632c = str;
        this.f56633d = i;
    }
}
