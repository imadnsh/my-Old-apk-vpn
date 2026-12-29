package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T22 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final X22 f14348a;

    /* renamed from: b */
    public final Format f14349b;

    /* renamed from: f */
    public Yc2 f14353f;

    /* renamed from: g */
    public int f14354g;

    /* renamed from: e */
    public byte[] f14352e = Util.EMPTY_BYTE_ARRAY;

    /* renamed from: d */
    public final ParsableByteArray f14351d = new ParsableByteArray();

    /* renamed from: c */
    public final ArrayList f14350c = new ArrayList();

    /* renamed from: h */
    public int f14355h = 0;

    /* renamed from: i */
    public long[] f14356i = Util.EMPTY_LONG_ARRAY;

    /* renamed from: j */
    public long f14357j = C1848C.TIME_UNSET;

    public T22(X22 x22, Format format) {
        this.f14348a = x22;
        this.f14349b = format.buildUpon().setSampleMimeType(MimeTypes.APPLICATION_MEDIA3_CUES).setCodecs(format.sampleMimeType).setCueReplacementBehavior(x22.mo66I()).build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r20.f14354g != r14) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r2 == (-1)) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007e, code lost:
    
        r4 = r20.f14357j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0082, code lost:
    
        if (r4 == androidx.media3.common.C1848C.TIME_UNSET) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0084, code lost:
    
        r2 = new p000.W22(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008f, code lost:
    
        r20.f14348a.mo67r(r20.f14352e, 0, r20.f14354g, r2, new p000.WX0(r20, 21));
        java.util.Collections.sort(r11);
        r20.f14356i = new long[r11.size()];
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b6, code lost:
    
        if (r2 >= r11.size()) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b8, code lost:
    
        r20.f14356i[r2] = ((p000.S22) r11.get(r2)).f13605a;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c9, code lost:
    
        r20.f14352e = androidx.media3.common.util.Util.EMPTY_BYTE_ARRAY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cd, code lost:
    
        r20.f14355h = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008c, code lost:
    
        r2 = p000.W22.f16678c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d6, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer("SubtitleParser failed.", r0);
     */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r21, p000.E80 r22) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.T22.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        return true;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        int i = this.f14355h;
        Assertions.checkState((i == 0 || i == 5) ? false : true);
        this.f14357j = j2;
        if (this.f14355h == 2) {
            this.f14355h = 1;
        }
        if (this.f14355h == 4) {
            this.f14355h = 3;
        }
    }

    /* renamed from: d */
    public final void m6905d(S22 s22) {
        Assertions.checkStateNotNull(this.f14353f);
        byte[] bArr = s22.f13606b;
        int length = bArr.length;
        ParsableByteArray parsableByteArray = this.f14351d;
        parsableByteArray.reset(bArr);
        this.f14353f.mo3879b(parsableByteArray, length, 0);
        this.f14353f.mo3878a(s22.f13605a, 1, length, 0, null);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        Assertions.checkState(this.f14355h == 0);
        Yc2 mo4490n = interfaceC12846r50.mo4490n(0, 3);
        this.f14353f = mo4490n;
        mo4490n.mo3880c(this.f14349b);
        interfaceC12846r50.mo4489k();
        interfaceC12846r50.mo4487h(new C8856Du0(new long[]{0}, new long[]{0}, C1848C.TIME_UNSET));
        this.f14355h = 1;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
        if (this.f14355h == 5) {
            return;
        }
        this.f14348a.reset();
        this.f14355h = 5;
    }
}
