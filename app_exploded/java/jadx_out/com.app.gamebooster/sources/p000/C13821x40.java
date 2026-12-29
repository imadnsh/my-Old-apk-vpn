package p000;

import expo.modules.core.errors.ModuleDestroyedException;
import io.sentry.android.core.AbstractC6925S;
import okhttp3.JavaNetCookieJar;

/* renamed from: x40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13821x40 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f60119a;

    /* renamed from: b */
    public final /* synthetic */ C14146z40 f60120b;

    public /* synthetic */ C13821x40(C14146z40 c14146z40, int i) {
        this.f60119a = i;
        this.f60120b = c14146z40;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f60119a;
        Ti2 ti2 = Ti2.f14964a;
        C14146z40 c14146z40 = this.f60120b;
        switch (i) {
            case 0:
                InterfaceC0684KF interfaceC0684KF = (InterfaceC0684KF) c14146z40.f61617e.getValue();
                JavaNetCookieJar javaNetCookieJar = new JavaNetCookieJar((C8820Dc0) c14146z40.f61616d.getValue());
                C11033fz1 c11033fz1 = (C11033fz1) interfaceC0684KF;
                c11033fz1.getClass();
                c11033fz1.f45323a = javaNetCookieJar;
                break;
            default:
                ((C8820Dc0) c14146z40.f61616d.getValue()).getClass();
                ((C11033fz1) ((InterfaceC0684KF) c14146z40.f61617e.getValue())).f45323a = null;
                try {
                    AbstractC1676ZI.m8932k((InterfaceC1218SG) c14146z40.f61618f.getValue(), new ModuleDestroyedException(0));
                    break;
                } catch (IllegalStateException unused) {
                    AbstractC6925S.m30751h("z40", "The scope does not have a job in it");
                    break;
                }
        }
        return ti2;
    }
}
