package p000;

import android.content.res.Resources;
import java.io.IOException;

/* renamed from: YT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1620YT implements InterfaceC8493yJ {

    /* renamed from: a */
    public final Resources.Theme f18577a;

    /* renamed from: b */
    public final Resources f18578b;

    /* renamed from: c */
    public final InterfaceC1687ZT f18579c;

    /* renamed from: d */
    public final int f18580d;

    /* renamed from: e */
    public Object f18581e;

    public C1620YT(Resources.Theme theme, Resources resources, InterfaceC1687ZT interfaceC1687ZT, int i) {
        this.f18577a = theme;
        this.f18578b = resources;
        this.f18579c = interfaceC1687ZT;
        this.f18580d = i;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        return this.f18579c.mo454a();
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        Object obj = this.f18581e;
        if (obj != null) {
            try {
                this.f18579c.mo455b(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        try {
            Object mo456c = this.f18579c.mo456c(this.f18580d, this.f18577a, this.f18578b);
            this.f18581e = mo456c;
            interfaceC8429xJ.mo4095f(mo456c);
        } catch (Resources.NotFoundException e) {
            interfaceC8429xJ.mo4094c(e);
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        return 1;
    }
}
