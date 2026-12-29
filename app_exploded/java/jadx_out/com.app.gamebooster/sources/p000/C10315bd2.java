package p000;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: bd2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10315bd2 {

    /* renamed from: a */
    public final InterfaceC10558d40[] f21898a;

    /* renamed from: b */
    public int f21899b;

    public C10315bd2(InterfaceC10558d40... interfaceC10558d40Arr) {
        this.f21898a = interfaceC10558d40Arr;
        int length = interfaceC10558d40Arr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10315bd2.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f21898a, ((C10315bd2) obj).f21898a);
    }

    public final int hashCode() {
        if (this.f21899b == 0) {
            this.f21899b = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Arrays.hashCode(this.f21898a);
        }
        return this.f21899b;
    }
}
