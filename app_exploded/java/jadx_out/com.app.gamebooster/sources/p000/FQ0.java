package p000;

import android.content.ContentResolver;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FQ0 implements InterfaceC13460us1 {

    /* renamed from: a */
    public final /* synthetic */ int f4229a;

    /* renamed from: b */
    public final Executor f4230b;

    /* renamed from: c */
    public final ContentResolver f4231c;

    public /* synthetic */ FQ0(Executor executor, ContentResolver contentResolver, int i) {
        this.f4229a = i;
        this.f4230b = executor;
        this.f4231c = contentResolver;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        switch (this.f4229a) {
            case 0:
                C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
                InterfaceC14111ys1 interfaceC14111ys1 = c0249Dm.f2889c;
                C9120Ir0 c9120Ir0 = c0249Dm.f2887a;
                c0249Dm.m1595j("local", "thumbnail_bitmap");
                EQ0 eq0 = new EQ0(this, abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, interfaceC14111ys1, interfaceC13623vs1, c9120Ir0, new CancellationSignal());
                c0249Dm.m1589a(new C0223DM(eq0, 4));
                this.f4230b.execute(eq0);
                break;
            default:
                C0249Dm c0249Dm2 = (C0249Dm) interfaceC13623vs1;
                InterfaceC14111ys1 interfaceC14111ys12 = c0249Dm2.f2889c;
                C9120Ir0 c9120Ir02 = c0249Dm2.f2887a;
                c0249Dm2.m1595j("local", "video");
                C14036yQ0 c14036yQ0 = new C14036yQ0(this, abstractC7491jm, interfaceC14111ys12, interfaceC13623vs1, interfaceC14111ys12, interfaceC13623vs1, c9120Ir02);
                c0249Dm2.m1589a(new C0223DM(c14036yQ0, 5));
                this.f4230b.execute(c14036yQ0);
                break;
        }
    }
}
