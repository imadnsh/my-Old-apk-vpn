package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;

/* renamed from: u2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8211u2 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final C8276v2 f58156a = new C8276v2(null, 0);

    /* renamed from: b */
    public final ParsableByteArray f58157b = new ParsableByteArray(16384);

    /* renamed from: c */
    public boolean f58158c;

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        ParsableByteArray parsableByteArray = this.f58157b;
        int read = interfaceC12520p50.read(parsableByteArray.getData(), 0, 16384);
        if (read == -1) {
            return -1;
        }
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(read);
        boolean z = this.f58158c;
        C8276v2 c8276v2 = this.f58156a;
        if (!z) {
            c8276v2.f58794n = 0L;
            this.f58158c = true;
        }
        c8276v2.mo429a(parsableByteArray);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        return false;
     */
    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo88b(p000.InterfaceC12520p50 r15) {
        /*
            r14 = this;
            androidx.media3.common.util.ParsableByteArray r0 = new androidx.media3.common.util.ParsableByteArray
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = r2
        L9:
            byte[] r4 = r0.getData()
            r5 = r15
            iO r5 = (p000.C6756iO) r5
            r5.mo5271a(r4, r2, r1, r2)
            r0.setPosition(r2)
            int r4 = r0.readUnsignedInt24()
            r6 = 4801587(0x494433, float:6.728456E-39)
            r7 = 3
            if (r4 == r6) goto L96
            r5.f47094f = r2
            r5.m30285j(r3, r2)
            r15 = r2
            r1 = r3
        L27:
            byte[] r4 = r0.getData()
            r6 = 7
            r5.mo5271a(r4, r2, r6, r2)
            r0.setPosition(r2)
            int r4 = r0.readUnsignedShort()
            r8 = 44096(0xac40, float:6.1792E-41)
            r9 = 44097(0xac41, float:6.1793E-41)
            if (r4 == r8) goto L50
            if (r4 == r9) goto L50
            r5.f47094f = r2
            int r1 = r1 + 1
            int r15 = r1 - r3
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r15 < r4) goto L4b
            goto L8f
        L4b:
            r5.m30285j(r1, r2)
            r15 = r2
            goto L27
        L50:
            r8 = 1
            int r15 = r15 + r8
            r10 = 4
            if (r15 < r10) goto L56
            return r8
        L56:
            byte[] r8 = r0.getData()
            int r11 = r8.length
            r12 = -1
            if (r11 >= r6) goto L60
            r11 = r12
            goto L8d
        L60:
            r11 = 2
            r11 = r8[r11]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 8
            r13 = r8[r7]
            r13 = r13 & 255(0xff, float:3.57E-43)
            r11 = r11 | r13
            r13 = 65535(0xffff, float:9.1834E-41)
            if (r11 != r13) goto L87
            r10 = r8[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r10 = r10 << 16
            r11 = 5
            r11 = r8[r11]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << 8
            r10 = r10 | r11
            r11 = 6
            r8 = r8[r11]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r11 = r10 | r8
            goto L88
        L87:
            r6 = r10
        L88:
            if (r4 != r9) goto L8c
            int r6 = r6 + 2
        L8c:
            int r11 = r11 + r6
        L8d:
            if (r11 != r12) goto L90
        L8f:
            return r2
        L90:
            int r11 = r11 + (-7)
            r5.m30285j(r11, r2)
            goto L27
        L96:
            r0.skipBytes(r7)
            int r4 = r0.readSynchSafeInt()
            int r6 = r4 + 10
            int r3 = r3 + r6
            r5.m30285j(r4, r2)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8211u2.mo88b(p50):boolean");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        this.f58158c = false;
        this.f58156a.mo430c();
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f58156a.mo432e(interfaceC12846r50, new C1350UL(0, 1));
        interfaceC12846r50.mo4489k();
        interfaceC12846r50.mo4487h(new C6649gl(C1848C.TIME_UNSET));
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
