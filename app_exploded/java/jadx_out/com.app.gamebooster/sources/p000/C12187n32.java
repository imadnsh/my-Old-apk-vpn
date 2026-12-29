package p000;

import java.io.Serializable;

/* renamed from: n32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12187n32 implements InterfaceC11861l32, Serializable {

    /* renamed from: a */
    public final InterfaceC11861l32 f52904a;

    /* renamed from: b */
    public volatile transient boolean f52905b;

    /* renamed from: c */
    public transient Object f52906c;

    public C12187n32(InterfaceC11861l32 interfaceC11861l32) {
        interfaceC11861l32.getClass();
        this.f52904a = interfaceC11861l32;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        if (!this.f52905b) {
            synchronized (this) {
                try {
                    if (!this.f52905b) {
                        Object obj = this.f52904a.get();
                        this.f52906c = obj;
                        this.f52905b = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f52906c;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f52905b) {
            obj = "<supplier that returned " + this.f52906c + ">";
        } else {
            obj = this.f52904a;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
