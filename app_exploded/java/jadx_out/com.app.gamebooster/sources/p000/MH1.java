package p000;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MH1 implements InterfaceC0591Iz {

    /* renamed from: a */
    public final int f9269a;

    public MH1(int i) {
        this.f9269a = i;
    }

    @Override // p000.InterfaceC0591Iz
    /* renamed from: a */
    public final long mo3714a(Context context) {
        return AbstractC14007yB2.m36028e(C0666Jz.f7541a.m3942a(context, this.f9269a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MH1) && this.f9269a == ((MH1) obj).f9269a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9269a);
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("ResourceColorProvider(resId="), this.f9269a, ')');
    }
}
