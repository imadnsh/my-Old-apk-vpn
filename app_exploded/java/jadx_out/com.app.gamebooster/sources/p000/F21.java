package p000;

import android.net.Uri;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F21 implements InterfaceC0993Os {

    /* renamed from: a */
    public final ArrayList f3924a;

    public F21(ArrayList arrayList) {
        this.f3924a = arrayList;
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: a */
    public final String mo2003a() {
        return ((InterfaceC0993Os) this.f3924a.get(0)).mo2003a();
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: b */
    public final boolean mo2004b(Uri uri) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3924a;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((InterfaceC0993Os) arrayList.get(i)).mo2004b(uri)) {
                return true;
            }
            i++;
        }
    }

    @Override // p000.InterfaceC0993Os
    /* renamed from: c */
    public final boolean mo2005c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F21) {
            return this.f3924a.equals(((F21) obj).f3924a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3924a.hashCode();
    }

    public final String toString() {
        return "MultiCacheKey:" + this.f3924a.toString();
    }
}
