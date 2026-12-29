package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: Sr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9660Sr0 {

    /* renamed from: a */
    public final String f14160a;

    /* renamed from: b */
    public final float f14161b;

    /* renamed from: c */
    public final float f14162c;

    /* renamed from: d */
    public final float f14163d;

    /* renamed from: e */
    public final float f14164e;

    /* renamed from: f */
    public final long f14165f;

    /* renamed from: g */
    public final int f14166g;

    /* renamed from: h */
    public final boolean f14167h;

    /* renamed from: i */
    public final ArrayList f14168i;

    /* renamed from: j */
    public final C9606Rr0 f14169j;

    /* renamed from: k */
    public boolean f14170k;

    public C9660Sr0(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? C8604zz.f62154g : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        this.f14160a = str;
        this.f14161b = f;
        this.f14162c = f2;
        this.f14163d = f3;
        this.f14164e = f4;
        this.f14165f = j2;
        this.f14166g = i3;
        this.f14167h = z;
        ArrayList arrayList = new ArrayList();
        this.f14168i = arrayList;
        C9606Rr0 c9606Rr0 = new C9606Rr0(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 1023);
        this.f14169j = c9606Rr0;
        arrayList.add(c9606Rr0);
    }

    /* renamed from: a */
    public static void m6796a(C9660Sr0 c9660Sr0, ArrayList arrayList, AX1 ax1) {
        if (c9660Sr0.f14170k) {
            AbstractC13145sw0.m34491b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((C9606Rr0) AbstractC8323vk.m35196g(1, c9660Sr0.f14168i)).f13397j.add(new C11973lm2("", arrayList, 0, ax1, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
    }

    /* renamed from: b */
    public final C9714Tr0 m6797b() {
        if (this.f14170k) {
            AbstractC13145sw0.m34491b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.f14168i;
            if (arrayList.size() <= 1) {
                C9606Rr0 c9606Rr0 = this.f14169j;
                C9714Tr0 c9714Tr0 = new C9714Tr0(this.f14160a, this.f14161b, this.f14162c, this.f14163d, this.f14164e, new C11484im2(c9606Rr0.f13388a, c9606Rr0.f13389b, c9606Rr0.f13390c, c9606Rr0.f13391d, c9606Rr0.f13392e, c9606Rr0.f13393f, c9606Rr0.f13394g, c9606Rr0.f13395h, c9606Rr0.f13396i, c9606Rr0.f13397j), this.f14165f, this.f14166g, this.f14167h);
                this.f14170k = true;
                return c9714Tr0;
            }
            if (this.f14170k) {
                AbstractC13145sw0.m34491b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            C9606Rr0 c9606Rr02 = (C9606Rr0) arrayList.remove(arrayList.size() - 1);
            ((C9606Rr0) AbstractC8323vk.m35196g(1, arrayList)).f13397j.add(new C11484im2(c9606Rr02.f13388a, c9606Rr02.f13389b, c9606Rr02.f13390c, c9606Rr02.f13391d, c9606Rr02.f13392e, c9606Rr02.f13393f, c9606Rr02.f13394g, c9606Rr02.f13395h, c9606Rr02.f13396i, c9606Rr02.f13397j));
        }
    }
}
