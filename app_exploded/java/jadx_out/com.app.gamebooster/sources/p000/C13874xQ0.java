package p000;

import android.content.ContentResolver;
import java.util.concurrent.Executor;

/* renamed from: xQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13874xQ0 implements InterfaceC8708Ba2 {

    /* renamed from: a */
    public final Executor f60366a;

    /* renamed from: b */
    public final C9076Hw0 f60367b;

    /* renamed from: c */
    public final ContentResolver f60368c;

    public C13874xQ0(Executor executor, C9076Hw0 c9076Hw0, ContentResolver contentResolver) {
        this.f60366a = executor;
        this.f60367b = c9076Hw0;
        this.f60368c = contentResolver;
    }

    @Override // p000.InterfaceC8708Ba2
    /* renamed from: a */
    public final boolean mo692a(FH1 fh1) {
        return AbstractC6490eM.m29051U(512, 512, fh1);
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        InterfaceC14111ys1 interfaceC14111ys1 = c0249Dm.f2889c;
        C9120Ir0 c9120Ir0 = c0249Dm.f2887a;
        c0249Dm.m1595j("local", "exif");
        C13711wQ0 c13711wQ0 = new C13711wQ0(this, abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, c9120Ir0);
        c0249Dm.m1589a(new C0223DM(c13711wQ0, 2));
        this.f60366a.execute(c13711wQ0);
    }
}
