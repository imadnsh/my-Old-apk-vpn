package p000;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: TY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1299TY {

    /* renamed from: a */
    public final Context f14776a;

    /* renamed from: b */
    public final int f14777b;

    /* renamed from: c */
    public long f14778c = 0;

    /* renamed from: d */
    public EdgeEffect f14779d;

    /* renamed from: e */
    public EdgeEffect f14780e;

    /* renamed from: f */
    public EdgeEffect f14781f;

    /* renamed from: g */
    public EdgeEffect f14782g;

    /* renamed from: h */
    public EdgeEffect f14783h;

    /* renamed from: i */
    public EdgeEffect f14784i;

    /* renamed from: j */
    public EdgeEffect f14785j;

    /* renamed from: k */
    public EdgeEffect f14786k;

    public C1299TY(Context context, int i) {
        this.f14776a = context;
        this.f14777b = i;
    }

    /* renamed from: f */
    public static boolean m7016f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* renamed from: g */
    public static boolean m7017g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? AbstractC8381we.m35487c(edgeEffect) : 0.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: a */
    public final EdgeEffect m7018a(EnumC8937Fg1 enumC8937Fg1) {
        int i = Build.VERSION.SDK_INT;
        Context context = this.f14776a;
        EdgeEffect m35485a = i >= 31 ? AbstractC8381we.m35485a(context) : new C9370Nh0(context);
        m35485a.setColor(this.f14777b);
        if (!C9024Gx0.m2832a(this.f14778c, 0L)) {
            if (enumC8937Fg1 == EnumC8937Fg1.f4454a) {
                long j = this.f14778c;
                m35485a.setSize((int) (j >> 32), (int) (j & 4294967295L));
                return m35485a;
            }
            long j2 = this.f14778c;
            m35485a.setSize((int) (j2 & 4294967295L), (int) (j2 >> 32));
        }
        return m35485a;
    }

    /* renamed from: b */
    public final EdgeEffect m7019b() {
        EdgeEffect edgeEffect = this.f14780e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m7018a = m7018a(EnumC8937Fg1.f4454a);
        this.f14780e = m7018a;
        return m7018a;
    }

    /* renamed from: c */
    public final EdgeEffect m7020c() {
        EdgeEffect edgeEffect = this.f14781f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m7018a = m7018a(EnumC8937Fg1.f4455b);
        this.f14781f = m7018a;
        return m7018a;
    }

    /* renamed from: d */
    public final EdgeEffect m7021d() {
        EdgeEffect edgeEffect = this.f14782g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m7018a = m7018a(EnumC8937Fg1.f4455b);
        this.f14782g = m7018a;
        return m7018a;
    }

    /* renamed from: e */
    public final EdgeEffect m7022e() {
        EdgeEffect edgeEffect = this.f14779d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect m7018a = m7018a(EnumC8937Fg1.f4454a);
        this.f14779d = m7018a;
        return m7018a;
    }
}
