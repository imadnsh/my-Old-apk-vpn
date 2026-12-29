package p000;

import android.content.Context;
import android.os.Build;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Qu2 implements Runnable {

    /* renamed from: g */
    public static final String f12771g = C13996y80.m35990l("WorkForegroundRunnable");

    /* renamed from: a */
    public final C12246nS1 f12772a = new C12246nS1();

    /* renamed from: b */
    public final Context f12773b;

    /* renamed from: c */
    public final C12655pv2 f12774c;

    /* renamed from: d */
    public final BP0 f12775d;

    /* renamed from: e */
    public final Su2 f12776e;

    /* renamed from: f */
    public final InterfaceC13503v62 f12777f;

    public Qu2(Context context, C12655pv2 c12655pv2, BP0 bp0, Su2 su2, C10859ev2 c10859ev2) {
        this.f12773b = context;
        this.f12774c = c12655pv2;
        this.f12775d = bp0;
        this.f12776e = su2;
        this.f12777f = c10859ev2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f12774c.f55203q || Build.VERSION.SDK_INT >= 31) {
            this.f12772a.m32702h(null);
            return;
        }
        C12246nS1 c12246nS1 = new C12246nS1();
        C10859ev2 c10859ev2 = (C10859ev2) this.f12777f;
        c10859ev2.f44479d.execute(new RunnableC11336hr2(5, this, c12246nS1));
        c12246nS1.addListener(new RunnableC12529p80(19, this, c12246nS1), c10859ev2.f44479d);
    }
}
