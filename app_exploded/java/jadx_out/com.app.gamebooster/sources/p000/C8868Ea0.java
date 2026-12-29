package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: Ea0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8868Ea0 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final ParsableByteArray f3493a = new ParsableByteArray(4);

    /* renamed from: b */
    public final ParsableByteArray f3494b = new ParsableByteArray(9);

    /* renamed from: c */
    public final ParsableByteArray f3495c = new ParsableByteArray(11);

    /* renamed from: d */
    public final ParsableByteArray f3496d = new ParsableByteArray();

    /* renamed from: e */
    public final C12565pN1 f3497e;

    /* renamed from: f */
    public InterfaceC12846r50 f3498f;

    /* renamed from: g */
    public int f3499g;

    /* renamed from: h */
    public boolean f3500h;

    /* renamed from: i */
    public long f3501i;

    /* renamed from: j */
    public int f3502j;

    /* renamed from: k */
    public int f3503k;

    /* renamed from: l */
    public int f3504l;

    /* renamed from: m */
    public long f3505m;

    /* renamed from: n */
    public boolean f3506n;

    /* renamed from: o */
    public C1638Yj f3507o;

    /* renamed from: p */
    public C11324hn2 f3508p;

    public C8868Ea0() {
        C12565pN1 c12565pN1 = new C12565pN1(new C6500eU(), 8);
        c12565pN1.f54785c = C1848C.TIME_UNSET;
        c12565pN1.f54786d = new long[0];
        c12565pN1.f54787e = new long[0];
        this.f3497e = c12565pN1;
        this.f3499g = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x03a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0009 A[SYNTHETIC] */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r27, p000.E80 r28) {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8868Ea0.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        ParsableByteArray parsableByteArray = this.f3493a;
        C6756iO c6756iO = (C6756iO) interfaceC12520p50;
        c6756iO.mo5271a(parsableByteArray.getData(), 0, 3, false);
        parsableByteArray.setPosition(0);
        if (parsableByteArray.readUnsignedInt24() == 4607062) {
            c6756iO.mo5271a(parsableByteArray.getData(), 0, 2, false);
            parsableByteArray.setPosition(0);
            if ((parsableByteArray.readUnsignedShort() & 250) == 0) {
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 4, false);
                parsableByteArray.setPosition(0);
                int readInt = parsableByteArray.readInt();
                c6756iO.f47094f = 0;
                c6756iO.m30285j(readInt, false);
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 4, false);
                parsableByteArray.setPosition(0);
                if (parsableByteArray.readInt() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        if (j == 0) {
            this.f3499g = 1;
            this.f3500h = false;
        } else {
            this.f3499g = 3;
        }
        this.f3502j = 0;
    }

    /* renamed from: d */
    public final ParsableByteArray m1917d(InterfaceC12520p50 interfaceC12520p50) {
        int i = this.f3504l;
        ParsableByteArray parsableByteArray = this.f3496d;
        if (i > parsableByteArray.capacity()) {
            parsableByteArray.reset(new byte[Math.max(parsableByteArray.capacity() * 2, this.f3504l)], 0);
        } else {
            parsableByteArray.setPosition(0);
        }
        parsableByteArray.setLimit(this.f3504l);
        interfaceC12520p50.readFully(parsableByteArray.getData(), 0, this.f3504l);
        return parsableByteArray;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f3498f = interfaceC12846r50;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
