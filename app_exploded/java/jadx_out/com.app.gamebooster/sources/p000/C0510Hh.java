package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Hh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0510Hh implements InterfaceC0573Ih, InterfaceC0719Kh {

    /* renamed from: a */
    public final /* synthetic */ int f5936a;

    /* renamed from: b */
    public float f5937b;

    public C0510Hh(int i) {
        this.f5936a = i;
        switch (i) {
            case 1:
                this.f5937b = 0;
                break;
            case 2:
                this.f5937b = 0;
                break;
            case 3:
                this.f5937b = 0;
                break;
            case 4:
                this.f5937b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                break;
            default:
                this.f5937b = 0;
                break;
        }
    }

    /* renamed from: a */
    public float mo3272a() {
        return this.f5937b;
    }

    /* renamed from: b */
    public void mo3273b(float f) {
        this.f5937b = f;
    }

    @Override // p000.InterfaceC0573Ih, p000.InterfaceC0719Kh
    /* renamed from: d */
    public float mo3274d() {
        switch (this.f5936a) {
        }
        return this.f5937b;
    }

    @Override // p000.InterfaceC0573Ih
    /* renamed from: e */
    public void mo3275e(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, EnumC10270bJ0 enumC10270bJ0, int[] iArr2) {
        switch (this.f5936a) {
            case 0:
                if (enumC10270bJ0 != EnumC10270bJ0.f21742a) {
                    AbstractC0785Lh.m4466a(i, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0785Lh.m4466a(i, iArr, iArr2, false);
                    break;
                }
            case 1:
                if (enumC10270bJ0 != EnumC10270bJ0.f21742a) {
                    AbstractC0785Lh.m4469d(i, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0785Lh.m4469d(i, iArr, iArr2, false);
                    break;
                }
            case 2:
                if (enumC10270bJ0 != EnumC10270bJ0.f21742a) {
                    AbstractC0785Lh.m4470e(i, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0785Lh.m4470e(i, iArr, iArr2, false);
                    break;
                }
            default:
                if (enumC10270bJ0 != EnumC10270bJ0.f21742a) {
                    AbstractC0785Lh.m4471f(i, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0785Lh.m4471f(i, iArr, iArr2, false);
                    break;
                }
        }
    }

    @Override // p000.InterfaceC0719Kh
    /* renamed from: f */
    public void mo3276f(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, int[] iArr2) {
        switch (this.f5936a) {
            case 0:
                AbstractC0785Lh.m4466a(i, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0785Lh.m4469d(i, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0785Lh.m4470e(i, iArr, iArr2, false);
                break;
            default:
                AbstractC0785Lh.m4471f(i, iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f5936a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            case 3:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }
}
