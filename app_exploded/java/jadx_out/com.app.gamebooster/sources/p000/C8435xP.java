package p000;

import android.content.Context;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;

/* renamed from: xP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8435xP implements InterfaceC10914fE1 {

    /* renamed from: a */
    public final Context f60356a;

    /* renamed from: b */
    public final C6454dm f60357b;

    /* renamed from: c */
    public final int f60358c;

    public C8435xP(Context context, int i) {
        this.f60356a = context;
        this.f60358c = i;
        C6454dm c6454dm = new C6454dm(0);
        this.f60357b = c6454dm;
        c6454dm.m28889C(context.getApplicationInfo().sourceDir);
    }

    /* renamed from: a */
    public C6454dm m35749a() {
        Context context = this.f60356a;
        C6454dm c6454dm = this.f60357b;
        C8435xP c8435xP = new C8435xP(context, c6454dm);
        C9076Hw0 c9076Hw0 = new C9076Hw0(8, context, c6454dm);
        C13916xh1 c13916xh1 = new C13916xh1();
        C7437iw c7437iw = new C7437iw(context);
        C13996y80 c13996y80 = new C13996y80(10);
        c13996y80.f60941b = this.f60358c;
        return new C6454dm(new InterfaceC10914fE1[]{c8435xP, c9076Hw0, c13916xh1, c7437iw, c13996y80, new V81(15), new C10021Zi1(3), new C13916xh1()});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    public boolean mo3364o(UnsatisfiedLinkError unsatisfiedLinkError, AbstractC13237tX1[] abstractC13237tX1Arr) {
        int i;
        C6454dm c6454dm = this.f60357b;
        Context context = this.f60356a;
        String str = context.getApplicationInfo().sourceDir;
        if (new File(str).exists() && c6454dm.m28889C(str)) {
            for (int i2 = 0; i2 < abstractC13237tX1Arr.length; i2++) {
                Object[] objArr = abstractC13237tX1Arr[i2];
                if (objArr instanceof InterfaceC10751eE1) {
                    abstractC13237tX1Arr[i2] = ((InterfaceC10751eE1) objArr).mo4173a(context);
                }
            }
            return true;
        }
        int i3 = this.f60358c;
        synchronized (c6454dm) {
            i = c6454dm.f43601b;
        }
        if (i3 == i) {
            return false;
        }
        AbstractC6925S.m30769z("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }

    public C8435xP(Context context, C6454dm c6454dm) {
        int i;
        this.f60356a = context;
        this.f60357b = c6454dm;
        synchronized (c6454dm) {
            i = c6454dm.f43601b;
        }
        this.f60358c = i;
    }
}
