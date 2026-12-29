package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* renamed from: oU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC12414oU0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f54025a;

    /* renamed from: b */
    public final /* synthetic */ C11923lU0 f54026b;

    public /* synthetic */ RunnableC12414oU0(C11923lU0 c11923lU0, int i) {
        this.f54025a = i;
        this.f54026b = c11923lU0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f54025a;
        EnumC11597jU0 enumC11597jU0 = EnumC11597jU0.f50028f;
        C11923lU0 c11923lU0 = this.f54026b;
        switch (i) {
            case 0:
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                if (c11923lU0.isAttachedToWindow()) {
                    c11923lU0.f51601l = false;
                    c11923lU0.f51603n.add(enumC11597jU0);
                    IU0 iu0 = c11923lU0.f51597h;
                    iu0.f6404f.clear();
                    iu0.f6400b.cancel();
                    if (!iu0.isVisible()) {
                        iu0.f6398R = 1;
                    }
                    c11923lU0.setProgress(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    break;
                }
                break;
            case 1:
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                if (c11923lU0.isAttachedToWindow()) {
                    c11923lU0.f51603n.add(enumC11597jU0);
                    c11923lU0.f51597h.m3571o();
                    break;
                }
                break;
            default:
                WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
                if (c11923lU0.isAttachedToWindow()) {
                    c11923lU0.f51601l = false;
                    c11923lU0.f51597h.m3568l();
                    break;
                }
                break;
        }
    }
}
