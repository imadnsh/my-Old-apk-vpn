package p000;

import androidx.fragment.app.AbstractComponentCallbacksC1822o;

/* renamed from: Tp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1317Tp {

    /* renamed from: a */
    public final /* synthetic */ int f14996a;

    /* renamed from: b */
    public boolean f14997b;

    /* renamed from: c */
    public boolean f14998c;

    public C1317Tp(int i) {
        this.f14996a = i;
        switch (i) {
            case 2:
                this.f14997b = false;
                this.f14998c = false;
                break;
        }
    }

    /* renamed from: a */
    public void m7105a(DM1 dm1) {
        if (this.f14997b && this.f14998c) {
            if (!dm1.f2627z) {
                dm1.f2600B = true;
            }
            if (dm1.f2600B) {
                dm1.f2600B = false;
                AbstractComponentCallbacksC1822o fragment = dm1.getFragment();
                if (fragment != null) {
                    fragment.startPostponedEnterTransition();
                }
            }
        }
    }

    public String toString() {
        switch (this.f14996a) {
            case 2:
                StringBuilder sb = new StringBuilder("PMMode{isAggressiveLocationRequest=");
                sb.append(this.f14997b);
                sb.append(", reachMaxCollectionTime=");
                return GD0.m2532n(sb, this.f14998c, '}');
            default:
                return super.toString();
        }
    }

    public C1317Tp(boolean z, boolean z2) {
        this.f14996a = 1;
        this.f14997b = z;
        this.f14998c = z2;
    }
}
