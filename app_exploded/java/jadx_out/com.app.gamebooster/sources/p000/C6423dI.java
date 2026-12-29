package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: dI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6423dI {

    /* renamed from: a */
    public final boolean f43300a;

    /* renamed from: b */
    public final AtomicReference f43301b = new AtomicReference(null);

    /* renamed from: c */
    public final C9217Kl1 f43302c = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    public C6423dI(boolean z) {
        this.f43300a = z;
    }
}
