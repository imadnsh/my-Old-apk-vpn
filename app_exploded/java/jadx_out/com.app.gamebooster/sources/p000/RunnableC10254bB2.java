package p000;

import com.applovin.impl.AbstractC2858y1;

/* renamed from: bB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC10254bB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21697a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2858y1 f21698b;

    /* renamed from: c */
    public final /* synthetic */ String f21699c;

    public /* synthetic */ RunnableC10254bB2(AbstractC2858y1 abstractC2858y1, String str, int i) {
        this.f21697a = i;
        this.f21698b = abstractC2858y1;
        this.f21699c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21697a) {
            case 0:
                this.f21698b.m15716b(this.f21699c);
                break;
            default:
                this.f21698b.m15722c(this.f21699c);
                break;
        }
    }
}
