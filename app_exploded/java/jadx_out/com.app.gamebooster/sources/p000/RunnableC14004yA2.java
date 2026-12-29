package p000;

import com.ironsource.C4908b1;
import com.ironsource.C5191n3;

/* renamed from: yA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC14004yA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f60952a;

    /* renamed from: b */
    public final /* synthetic */ C4908b1 f60953b;

    /* renamed from: c */
    public final /* synthetic */ long f60954c;

    public /* synthetic */ RunnableC14004yA2(C4908b1 c4908b1, long j, int i) {
        this.f60952a = i;
        this.f60953b = c4908b1;
        this.f60954c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f60952a) {
            case 0:
                C5191n3.a.m23098d(this.f60953b, this.f60954c);
                break;
            case 1:
                C5191n3.a.m23094a(this.f60953b, this.f60954c);
                break;
            case 2:
                C5191n3.a.m23096b(this.f60953b, this.f60954c);
                break;
            default:
                C5191n3.a.m23097c(this.f60953b, this.f60954c);
                break;
        }
    }
}
