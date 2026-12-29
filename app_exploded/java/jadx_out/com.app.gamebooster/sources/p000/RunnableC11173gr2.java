package p000;

import com.ironsource.C3463Je;
import com.ironsource.C3696We;
import com.ironsource.C3714Xe;
import com.ironsource.InterfaceC3553Oe;

/* renamed from: gr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC11173gr2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45873a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC3553Oe f45874b;

    /* renamed from: c */
    public final /* synthetic */ C3463Je f45875c;

    public /* synthetic */ RunnableC11173gr2(InterfaceC3553Oe interfaceC3553Oe, C3463Je c3463Je, int i) {
        this.f45873a = i;
        this.f45874b = interfaceC3553Oe;
        this.f45875c = c3463Je;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45873a) {
            case 0:
                C3696We.m20116b(this.f45874b, this.f45875c);
                break;
            default:
                C3714Xe.a.m20215a(this.f45874b, this.f45875c);
                break;
        }
    }
}
