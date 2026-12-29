package p000;

import com.ironsource.C3427He;
import com.ironsource.C3696We;
import com.ironsource.C3714Xe;
import com.ironsource.InterfaceC3553Oe;

/* renamed from: fr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC11010fr2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45242a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC3553Oe f45243b;

    /* renamed from: c */
    public final /* synthetic */ C3427He f45244c;

    public /* synthetic */ RunnableC11010fr2(C3427He c3427He, InterfaceC3553Oe interfaceC3553Oe) {
        this.f45242a = 2;
        this.f45244c = c3427He;
        this.f45243b = interfaceC3553Oe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45242a) {
            case 0:
                C3696We.m20115b(this.f45243b, this.f45244c);
                break;
            case 1:
                C3714Xe.m20195a(this.f45243b, this.f45244c);
                break;
            default:
                C3714Xe.a.m20214a(this.f45244c, this.f45243b);
                break;
        }
    }

    public /* synthetic */ RunnableC11010fr2(InterfaceC3553Oe interfaceC3553Oe, C3427He c3427He, int i) {
        this.f45242a = i;
        this.f45243b = interfaceC3553Oe;
        this.f45244c = c3427He;
    }
}
