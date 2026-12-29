package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: wm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8389wm implements InterfaceC8325vm, InterfaceC12335ny2, InterfaceC12172my2 {

    /* renamed from: f */
    public static C8389wm f59946f;

    /* renamed from: g */
    public static C8389wm f59947g;

    /* renamed from: a */
    public final /* synthetic */ int f59948a;

    /* renamed from: b */
    public float f59949b;

    /* renamed from: c */
    public final Object f59950c;

    /* renamed from: d */
    public Object f59951d;

    /* renamed from: e */
    public Object f59952e;

    public /* synthetic */ C8389wm(int i, Object obj, Object obj2) {
        this.f59948a = i;
        this.f59949b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f59950c = obj2;
    }

    /* renamed from: b */
    public static C8389wm m35504b() {
        if (f59946f == null) {
            int i = 2;
            f59946f = new C8389wm(i, new C10021Zi1(11), new C13916xh1());
        }
        return f59946f;
    }

    /* renamed from: c */
    public static C8389wm m35505c() {
        if (f59947g == null) {
            int i = 3;
            f59947g = new C8389wm(i, new C14084yj1(11), new C13750wg1());
        }
        return f59947g;
    }

    @Override // p000.InterfaceC12335ny2
    /* renamed from: a */
    public void mo1424a(boolean z) {
        switch (this.f59948a) {
            case 2:
                if (!z) {
                    Ee2.f3543g.getClass();
                    Handler handler = Ee2.f3545i;
                    if (handler != null) {
                        handler.removeCallbacks(Ee2.f3547k);
                        Ee2.f3545i = null;
                        break;
                    }
                } else {
                    Ee2.f3543g.getClass();
                    Ee2.m1934b();
                    break;
                }
                break;
            default:
                if (!z) {
                    Fe2.f4435g.getClass();
                    Handler handler2 = Fe2.f4437i;
                    if (handler2 != null) {
                        handler2.removeCallbacks(Fe2.f4439k);
                        Fe2.f4437i = null;
                        break;
                    }
                } else {
                    Fe2.f4435g.getClass();
                    Fe2.m2326b();
                    break;
                }
                break;
        }
    }

    /* renamed from: d */
    public RG0 m35506d(float f) {
        List list = (List) this.f59950c;
        RG0 rg0 = (RG0) AbstractC8323vk.m35197h(1, list);
        if (f >= rg0.m6319b()) {
            return rg0;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            RG0 rg02 = (RG0) list.get(size);
            if (((RG0) this.f59951d) != rg02 && f >= rg02.m6319b() && f < rg02.m6318a()) {
                return rg02;
            }
        }
        return (RG0) list.get(0);
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: e */
    public boolean mo4558e(float f) {
        RG0 rg0 = (RG0) this.f59952e;
        RG0 rg02 = (RG0) this.f59951d;
        if (rg0 == rg02 && this.f59949b == f) {
            return true;
        }
        this.f59952e = rg02;
        this.f59949b = f;
        return false;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: f */
    public RG0 mo4559f() {
        return (RG0) this.f59951d;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: h */
    public boolean mo4560h(float f) {
        RG0 rg0 = (RG0) this.f59951d;
        if (f >= rg0.m6319b() && f < rg0.m6318a()) {
            return !((RG0) this.f59951d).m6320c();
        }
        this.f59951d = m35506d(f);
        return true;
    }

    @Override // p000.InterfaceC8325vm
    public boolean isEmpty() {
        return false;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: l */
    public float mo4561l() {
        return ((RG0) ((List) this.f59950c).get(0)).m6319b();
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: r */
    public float mo4562r() {
        return ((RG0) AbstractC8323vk.m35197h(1, (List) this.f59950c)).m6318a();
    }

    public C8389wm(Context context) {
        this.f59948a = 1;
        this.f59949b = 1;
        this.f59950c = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f59951d = activityManager;
        this.f59952e = new C13316ty2(context.getResources().getDisplayMetrics());
        if (activityManager.isLowRamDevice()) {
            this.f59949b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }

    public C8389wm(List list) {
        this.f59948a = 0;
        this.f59952e = null;
        this.f59949b = -1.0f;
        this.f59950c = list;
        this.f59951d = m35506d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
