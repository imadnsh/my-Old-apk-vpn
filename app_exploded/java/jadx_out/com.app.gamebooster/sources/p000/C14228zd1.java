package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;

/* renamed from: zd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14228zd1 implements InterfaceC12354o50 {

    /* renamed from: a */
    public InterfaceC12846r50 f61915a;

    /* renamed from: b */
    public AbstractC11040g12 f61916b;

    /* renamed from: c */
    public boolean f61917c;

    /* JADX WARN: Removed duplicated region for block: B:60:0x017a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017b  */
    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int mo87a(p000.InterfaceC12520p50 r21, p000.E80 r22) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14228zd1.mo87a(p50, E80):int");
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        try {
            return m36334d(interfaceC12520p50);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        AbstractC11040g12 abstractC11040g12 = this.f61916b;
        if (abstractC11040g12 != null) {
            C8715Bd1 c8715Bd1 = abstractC11040g12.f45340a;
            C8769Cd1 c8769Cd1 = c8715Bd1.f1186a;
            c8769Cd1.f2098a = 0;
            c8769Cd1.f2099b = 0L;
            c8769Cd1.f2100c = 0;
            c8769Cd1.f2101d = 0;
            c8769Cd1.f2102e = 0;
            c8715Bd1.f1187b.reset(0);
            c8715Bd1.f1188c = -1;
            c8715Bd1.f1190e = false;
            if (j == 0) {
                abstractC11040g12.mo1287d(!abstractC11040g12.f45351l);
            } else if (abstractC11040g12.f45347h != 0) {
                abstractC11040g12.f45344e = (abstractC11040g12.f45348i * j2) / C1848C.MICROS_PER_SECOND;
                ((InterfaceC8823Dd1) Util.castNonNull(abstractC11040g12.f45343d)).mo1571c(abstractC11040g12.f45344e);
                abstractC11040g12.f45347h = 2;
            }
        }
    }

    /* renamed from: d */
    public final boolean m36334d(InterfaceC12520p50 interfaceC12520p50) {
        boolean z;
        C8769Cd1 c8769Cd1 = new C8769Cd1();
        if (c8769Cd1.m1267a(interfaceC12520p50, true) && (c8769Cd1.f2098a & 2) == 2) {
            int min = Math.min(c8769Cd1.f2102e, 8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(min);
            interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), min);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.bytesLeft() >= 5 && parsableByteArray.readUnsignedByte() == 127 && parsableByteArray.readUnsignedInt() == 1179402563) {
                this.f61916b = new G80();
                return true;
            }
            parsableByteArray.setPosition(0);
            try {
                z = Up2.m7427c(1, parsableByteArray, true);
            } catch (ParserException unused) {
                z = false;
            }
            if (z) {
                this.f61916b = new Tp2();
            } else {
                parsableByteArray.setPosition(0);
                if (C8775Cg1.m1284e(parsableByteArray, C8775Cg1.f2132o)) {
                    this.f61916b = new C8775Cg1();
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        this.f61915a = interfaceC12846r50;
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
    }
}
