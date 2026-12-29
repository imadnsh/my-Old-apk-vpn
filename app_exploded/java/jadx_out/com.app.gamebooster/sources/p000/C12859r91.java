package p000;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* renamed from: r91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12859r91 extends AbstractC7997r0 implements ZA0 {

    /* renamed from: a */
    public static final C12859r91 f55981a = new C12859r91(V81.f16067h);

    @Override // p000.ZA0
    /* renamed from: A */
    public final InterfaceC1167RU mo8849A(Function1 function1) {
        return C13022s91.f56737a;
    }

    @Override // p000.ZA0
    /* renamed from: C */
    public final Object mo8850C(AbstractC0017AF abstractC0017AF) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p000.ZA0
    /* renamed from: D */
    public final InterfaceC1167RU mo8851D(boolean z, boolean z2, C1391V c1391v) {
        return C13022s91.f56737a;
    }

    @Override // p000.ZA0
    /* renamed from: I */
    public final InterfaceC7926pw mo8852I(C12209nB0 c12209nB0) {
        return C13022s91.f56737a;
    }

    @Override // p000.ZA0
    /* renamed from: Q */
    public final boolean mo8853Q() {
        return false;
    }

    @Override // p000.ZA0
    /* renamed from: c */
    public final void mo8854c(CancellationException cancellationException) {
    }

    @Override // p000.ZA0
    /* renamed from: g */
    public final CancellationException mo8855g() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p000.ZA0
    public final boolean isActive() {
        return true;
    }

    @Override // p000.ZA0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
