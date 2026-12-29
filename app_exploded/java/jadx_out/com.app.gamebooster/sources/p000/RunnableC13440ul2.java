package p000;

import com.ironsource.C3674Va;
import com.ironsource.C4929c3;

/* renamed from: ul2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC13440ul2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f58643a;

    /* renamed from: b */
    public final /* synthetic */ C3674Va f58644b;

    /* renamed from: c */
    public final /* synthetic */ C4929c3 f58645c;

    /* renamed from: d */
    public final /* synthetic */ Long f58646d;

    public /* synthetic */ RunnableC13440ul2(C3674Va c3674Va, C4929c3 c4929c3, Long l, int i) {
        this.f58643a = i;
        this.f58644b = c3674Va;
        this.f58645c = c4929c3;
        this.f58646d = l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f58643a) {
            case 0:
                C3674Va.m19930a(this.f58644b, this.f58645c, this.f58646d);
                break;
            default:
                C3674Va.d.m19962a(this.f58644b, this.f58645c, this.f58646d);
                break;
        }
    }
}
