package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: Ls */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0797Ls implements InterfaceC8325vm {

    /* renamed from: c */
    public static final C0797Ls f8985c = new C0797Ls(new C0927Ns(Integer.MIN_VALUE, false), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: a */
    public float f8986a;

    /* renamed from: b */
    public final Object f8987b;

    public C0797Ls(C0927Ns c0927Ns, float f) {
        this.f8987b = c0927Ns;
        this.f8986a = f;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: e */
    public boolean mo4558e(float f) {
        if (this.f8986a == f) {
            return true;
        }
        this.f8986a = f;
        return false;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: f */
    public RG0 mo4559f() {
        return (RG0) this.f8987b;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: h */
    public boolean mo4560h(float f) {
        return !((RG0) this.f8987b).m6320c();
    }

    @Override // p000.InterfaceC8325vm
    public boolean isEmpty() {
        return false;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: l */
    public float mo4561l() {
        return ((RG0) this.f8987b).m6319b();
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: r */
    public float mo4562r() {
        return ((RG0) this.f8987b).m6318a();
    }

    public C0797Ls(List list) {
        this.f8986a = -1.0f;
        this.f8987b = (RG0) list.get(0);
    }
}
