package p000;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: p32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12516p32 implements InterfaceC11861l32, Serializable {

    /* renamed from: a */
    public final Object f54544a;

    public C12516p32(Object obj) {
        this.f54544a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12516p32) {
            return AbstractC0492HP.m3139w(this.f54544a, ((C12516p32) obj).f54544a);
        }
        return false;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        return this.f54544a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f54544a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f54544a + ")";
    }
}
