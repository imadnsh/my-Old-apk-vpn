package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* renamed from: hj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11310hj0 implements InterfaceC7746nZ {

    /* renamed from: a */
    public final C10773eP1 f46530a;

    /* renamed from: b */
    public String f46531b;

    /* renamed from: c */
    public Yc2 f46532c;

    /* renamed from: d */
    public C11147gj0 f46533d;

    /* renamed from: e */
    public boolean f46534e;

    /* renamed from: l */
    public long f46541l;

    /* renamed from: f */
    public final boolean[] f46535f = new boolean[3];

    /* renamed from: g */
    public final CO0 f46536g = new CO0(32);

    /* renamed from: h */
    public final CO0 f46537h = new CO0(33);

    /* renamed from: i */
    public final CO0 f46538i = new CO0(34);

    /* renamed from: j */
    public final CO0 f46539j = new CO0(39);

    /* renamed from: k */
    public final CO0 f46540k = new CO0(40);

    /* renamed from: m */
    public long f46542m = C1848C.TIME_UNSET;

    /* renamed from: n */
    public final ParsableByteArray f46543n = new ParsableByteArray();

    public C11310hj0(C10773eP1 c10773eP1) {
        this.f46530a = c10773eP1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a1  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r30) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11310hj0.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    /* renamed from: b */
    public final void m30101b(int i, byte[] bArr, int i2) {
        C11147gj0 c11147gj0 = this.f46533d;
        if (c11147gj0.f45783f) {
            int i3 = c11147gj0.f45781d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                c11147gj0.f45784g = (bArr[i4] & 128) != 0;
                c11147gj0.f45783f = false;
            } else {
                c11147gj0.f45781d = (i2 - i) + i3;
            }
        }
        if (!this.f46534e) {
            this.f46536g.m1169a(i, bArr, i2);
            this.f46537h.m1169a(i, bArr, i2);
            this.f46538i.m1169a(i, bArr, i2);
        }
        this.f46539j.m1169a(i, bArr, i2);
        this.f46540k.m1169a(i, bArr, i2);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f46541l = 0L;
        this.f46542m = C1848C.TIME_UNSET;
        C10987fk0.m29573k(this.f46535f);
        this.f46536g.m1174f();
        this.f46537h.m1174f();
        this.f46538i.m1174f();
        this.f46539j.m1174f();
        this.f46540k.m1174f();
        C11147gj0 c11147gj0 = this.f46533d;
        if (c11147gj0 != null) {
            c11147gj0.f45783f = false;
            c11147gj0.f45784g = false;
            c11147gj0.f45785h = false;
            c11147gj0.f45786i = false;
            c11147gj0.f45787j = false;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: d */
    public final void mo431d(boolean z) {
        Assertions.checkStateNotNull(this.f46532c);
        Util.castNonNull(this.f46533d);
        if (z) {
            C11147gj0 c11147gj0 = this.f46533d;
            long j = this.f46541l;
            c11147gj0.f45790m = c11147gj0.f45780c;
            c11147gj0.m29814a((int) (j - c11147gj0.f45779b));
            c11147gj0.f45788k = c11147gj0.f45779b;
            c11147gj0.f45779b = j;
            c11147gj0.m29814a(0);
            c11147gj0.f45786i = false;
        }
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: e */
    public final void mo432e(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        c1350ul.m7301b();
        c1350ul.m7302c();
        this.f46531b = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 2);
        this.f46532c = mo4490n;
        this.f46533d = new C11147gj0(mo4490n);
        this.f46530a.m29110a(interfaceC12846r50, c1350ul);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f46542m = j;
    }
}
