package p000;

import androidx.media3.common.TrackGroup;
import io.sentry.C6864U2;
import io.sentry.C7171f3;
import io.sentry.EnumC7166e3;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6800E1;
import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: bQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C1951bQ implements InterfaceC7606lQ, InterfaceC6816I1 {

    /* renamed from: a */
    public final /* synthetic */ boolean f21785a;

    /* renamed from: b */
    public final /* synthetic */ Object f21786b;

    /* renamed from: c */
    public final /* synthetic */ Object f21787c;

    /* renamed from: d */
    public final /* synthetic */ Object f21788d;

    public /* synthetic */ C1951bQ(C7804oQ c7804oQ, C6693hQ c6693hQ, boolean z, int[] iArr) {
        this.f21786b = c7804oQ;
        this.f21787c = c6693hQ;
        this.f21785a = z;
        this.f21788d = iArr;
    }

    @Override // p000.InterfaceC7606lQ
    /* renamed from: a */
    public C11081gG1 mo10649a(int i, TrackGroup trackGroup, int[] iArr) {
        C7804oQ c7804oQ = (C7804oQ) this.f21786b;
        C6693hQ c6693hQ = (C6693hQ) this.f21787c;
        int[] iArr2 = (int[]) this.f21788d;
        c7804oQ.getClass();
        C2014cQ c2014cQ = new C2014cQ(c7804oQ);
        int i2 = iArr2[i];
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (int i3 = 0; i3 < trackGroup.length; i3++) {
            m32841n.m29208a(new C6431dQ(i, trackGroup, i3, c6693hQ, iArr[i3], this.f21785a, c2014cQ, i2));
        }
        return m32841n.m31341g();
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public void mo10650h(final InterfaceC7168f0 interfaceC7168f0) {
        final EnumC7166e3 enumC7166e3 = (EnumC7166e3) this.f21786b;
        final AtomicReference atomicReference = (AtomicReference) this.f21787c;
        final C6864U2 c6864u2 = (C6864U2) this.f21788d;
        final boolean z = this.f21785a;
        interfaceC7168f0.mo30495v(new InterfaceC6800E1() { // from class: io.sentry.android.core.f0
            @Override // io.sentry.InterfaceC6800E1
            /* renamed from: b */
            public final void mo8129b(C7171f3 c7171f3) {
                if (c7171f3 == null) {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.INFO, "Session is null on updateSession", new Object[0]);
                    return;
                }
                if (c7171f3.m31117c(EnumC7166e3.this, null, z, null)) {
                    if (c7171f3.f48705g == EnumC7166e3.Crashed) {
                        c7171f3.m31116b(new Date());
                        interfaceC7168f0.mo30472S();
                    }
                    atomicReference.set(c7171f3.clone());
                }
            }
        });
    }

    public /* synthetic */ C1951bQ(EnumC7166e3 enumC7166e3, boolean z, AtomicReference atomicReference, C6864U2 c6864u2) {
        this.f21786b = enumC7166e3;
        this.f21785a = z;
        this.f21787c = atomicReference;
        this.f21788d = c6864u2;
    }
}
