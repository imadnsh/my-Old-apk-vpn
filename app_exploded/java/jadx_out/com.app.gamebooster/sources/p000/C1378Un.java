package p000;

import java.util.Arrays;

/* renamed from: Un */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1378Un {

    /* renamed from: a */
    public final int f15721a;

    /* renamed from: b */
    public final CharSequence f15722b;

    public C1378Un(int i, CharSequence charSequence) {
        this.f15721a = i;
        this.f15722b = charSequence;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1378Un)) {
            return false;
        }
        C1378Un c1378Un = (C1378Un) obj;
        if (this.f15721a != c1378Un.f15721a) {
            return false;
        }
        CharSequence charSequence = c1378Un.f15722b;
        CharSequence charSequence2 = this.f15722b;
        String charSequence3 = charSequence2 != null ? charSequence2.toString() : null;
        String charSequence4 = charSequence != null ? charSequence.toString() : null;
        if (charSequence3 == null && charSequence4 == null) {
            return true;
        }
        return charSequence3 != null && charSequence3.equals(charSequence4);
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f15721a);
        CharSequence charSequence = this.f15722b;
        return Arrays.hashCode(new Object[]{valueOf, charSequence != null ? charSequence.toString() : null});
    }
}
