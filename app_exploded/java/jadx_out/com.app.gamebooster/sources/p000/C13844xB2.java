package p000;

import android.os.Bundle;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: xB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13844xB2 {

    /* renamed from: a */
    public int f60206a = 1;

    /* renamed from: b */
    public InterfaceC12786ql0 f60207b;

    /* renamed from: c */
    public final String f60208c;

    public C13844xB2(String str, InterfaceC12786ql0 interfaceC12786ql0) {
        this.f60208c = str;
        this.f60207b = interfaceC12786ql0;
    }

    /* renamed from: a */
    public final boolean m35668a(int i) {
        int i2 = this.f60206a;
        String str = this.f60208c;
        if (i2 == i) {
            AbstractC6925S.m30769z("HsdpOverlay", "targetPackage: " + str + " status was already set to " + i);
            return false;
        }
        if (i2 == 4) {
            AbstractC6925S.m30769z("HsdpOverlay", "targetPackage: " + str + " status was destroyed so cannot be updated");
            return false;
        }
        if (Log.isLoggable("HsdpOverlay", 4)) {
            StringBuilder m35206q = AbstractC8323vk.m35206q("targetPackage: ", str, " status: ", this.f60206a, "->");
            m35206q.append(i);
            Log.i("HsdpOverlay", m35206q.toString());
        }
        if (i == 2) {
            this.f60207b.onShown(MA2.m4658g("targetPackage", str));
        } else if (i == 3) {
            this.f60207b.onDismissed(MA2.m4658g("targetPackage", str));
        } else if (i != 4) {
            Bundle bundle = new Bundle();
            bundle.putString("targetPackage", str);
            bundle.putBoolean("dldpRedirect", true);
            this.f60207b.onDismissed(bundle);
        } else if (this.f60206a == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("targetPackage", str);
            bundle2.putString("errorMessage", "HSDP overlay destroyed");
            this.f60207b.onDismissed(bundle2);
        }
        this.f60206a = i;
        return true;
    }

    public final String toString() {
        int i = this.f60206a;
        String valueOf = String.valueOf(this.f60207b);
        StringBuilder sb = new StringBuilder("HsdpOverlay{'");
        AbstractC8323vk.m35208s(i, this.f60208c, "': ", ", ", sb);
        return AbstractC0804Lz.m4595l(valueOf, "}", sb);
    }
}
