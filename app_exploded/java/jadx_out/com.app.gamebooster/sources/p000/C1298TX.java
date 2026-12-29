package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: TX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1298TX implements InterfaceC7746nZ {

    /* renamed from: a */
    public final ParsableByteArray f14749a;

    /* renamed from: c */
    public final String f14751c;

    /* renamed from: d */
    public final int f14752d;

    /* renamed from: e */
    public String f14753e;

    /* renamed from: f */
    public Yc2 f14754f;

    /* renamed from: h */
    public int f14756h;

    /* renamed from: i */
    public int f14757i;

    /* renamed from: j */
    public long f14758j;

    /* renamed from: k */
    public Format f14759k;

    /* renamed from: l */
    public int f14760l;

    /* renamed from: m */
    public int f14761m;

    /* renamed from: g */
    public int f14755g = 0;

    /* renamed from: p */
    public long f14764p = C1848C.TIME_UNSET;

    /* renamed from: b */
    public final AtomicInteger f14750b = new AtomicInteger();

    /* renamed from: n */
    public int f14762n = -1;

    /* renamed from: o */
    public int f14763o = -1;

    public C1298TX(String str, int i, int i2) {
        this.f14749a = new ParsableByteArray(new byte[i2]);
        this.f14751c = str;
        this.f14752d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x047c  */
    @Override // p000.InterfaceC7746nZ
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo429a(androidx.media3.common.util.ParsableByteArray r38) {
        /*
            Method dump skipped, instructions count: 1360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1298TX.mo429a(androidx.media3.common.util.ParsableByteArray):void");
    }

    /* renamed from: b */
    public final boolean m7014b(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.bytesLeft(), i - this.f14756h);
        parsableByteArray.readBytes(bArr, this.f14756h, min);
        int i2 = this.f14756h + min;
        this.f14756h = i2;
        return i2 == i;
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: c */
    public final void mo430c() {
        this.f14755g = 0;
        this.f14756h = 0;
        this.f14757i = 0;
        this.f14764p = C1848C.TIME_UNSET;
        this.f14750b.set(0);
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
        this.f14753e = (String) c1350ul.f15343e;
        c1350ul.m7302c();
        this.f14754f = interfaceC12846r50.mo4490n(c1350ul.f15341c, 1);
    }

    @Override // p000.InterfaceC7746nZ
    /* renamed from: f */
    public final void mo433f(int i, long j) {
        this.f14764p = j;
    }

    /* renamed from: g */
    public final void m7015g(C7930q c7930q) {
        int i = c7930q.f55245b;
        String str = c7930q.f55244a;
        int i2 = c7930q.f55246c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        Format format = this.f14759k;
        if (format != null && i2 == format.channelCount && i == format.sampleRate && Util.areEqual(str, format.sampleMimeType)) {
            return;
        }
        Format format2 = this.f14759k;
        Format build = (format2 == null ? new Format.Builder() : format2.buildUpon()).setId(this.f14753e).setSampleMimeType(str).setChannelCount(i2).setSampleRate(i).setLanguage(this.f14751c).setRoleFlags(this.f14752d).build();
        this.f14759k = build;
        this.f14754f.mo3880c(build);
    }
}
