package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* renamed from: hl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6714hl implements InterfaceC12354o50 {

    /* renamed from: a */
    public final ParsableByteArray f46559a;

    /* renamed from: b */
    public final C8343w2 f46560b;

    /* renamed from: c */
    public final boolean f46561c;

    /* renamed from: d */
    public final C1162RP f46562d;

    /* renamed from: e */
    public int f46563e;

    /* renamed from: f */
    public InterfaceC12846r50 f46564f;

    /* renamed from: g */
    public C6778il f46565g;

    /* renamed from: h */
    public long f46566h;

    /* renamed from: i */
    public C0126Bw[] f46567i;

    /* renamed from: j */
    public long f46568j;

    /* renamed from: k */
    public C0126Bw f46569k;

    /* renamed from: l */
    public int f46570l;

    /* renamed from: m */
    public long f46571m;

    /* renamed from: n */
    public long f46572n;

    /* renamed from: o */
    public int f46573o;

    /* renamed from: p */
    public boolean f46574p;

    public C6714hl(int i, C1162RP c1162rp) {
        this.f46562d = c1162rp;
        this.f46561c = (i & 1) == 0;
        this.f46559a = new ParsableByteArray(12);
        this.f46560b = new C8343w2();
        this.f46564f = new C12683q50(1);
        this.f46567i = new C0126Bw[0];
        this.f46571m = -1L;
        this.f46572n = -1L;
        this.f46570l = -1;
        this.f46566h = C1848C.TIME_UNSET;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0112  */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r23, p000.E80 r24) {
        /*
            Method dump skipped, instructions count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6714hl.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        ParsableByteArray parsableByteArray = this.f46559a;
        interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), 12);
        parsableByteArray.setPosition(0);
        if (parsableByteArray.readLittleEndianInt() == 1179011410) {
            parsableByteArray.skipBytes(4);
            if (parsableByteArray.readLittleEndianInt() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f46568j = -1L;
        this.f46569k = null;
        for (C0126Bw c0126Bw : this.f46567i) {
            if (c0126Bw.f1431j == 0) {
                c0126Bw.f1429h = 0;
            } else {
                c0126Bw.f1429h = c0126Bw.f1433l[Util.binarySearchFloor(c0126Bw.f1432k, j, true, true)];
            }
        }
        if (j != 0) {
            this.f46563e = 6;
        } else if (this.f46567i.length == 0) {
            this.f46563e = 0;
        } else {
            this.f46563e = 3;
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f46563e = 0;
        if (this.f46561c) {
            interfaceC12846r50 = new Z22(interfaceC12846r50, this.f46562d);
        }
        this.f46564f = interfaceC12846r50;
        this.f46568j = -1L;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
