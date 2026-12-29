package p000;

import android.content.Context;

/* renamed from: Kk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0722Kk extends AbstractC7879pH {

    /* renamed from: a */
    public final Context f8152a;

    /* renamed from: b */
    public final InterfaceC0128By f8153b;

    /* renamed from: c */
    public final InterfaceC0128By f8154c;

    /* renamed from: d */
    public final String f8155d;

    public C0722Kk(Context context, InterfaceC0128By interfaceC0128By, InterfaceC0128By interfaceC0128By2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f8152a = context;
        if (interfaceC0128By == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f8153b = interfaceC0128By;
        if (interfaceC0128By2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f8154c = interfaceC0128By2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f8155d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7879pH) {
            AbstractC7879pH abstractC7879pH = (AbstractC7879pH) obj;
            if (this.f8152a.equals(((C0722Kk) abstractC7879pH).f8152a)) {
                C0722Kk c0722Kk = (C0722Kk) abstractC7879pH;
                if (this.f8153b.equals(c0722Kk.f8153b) && this.f8154c.equals(c0722Kk.f8154c) && this.f8155d.equals(c0722Kk.f8155d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f8152a.hashCode() ^ 1000003) * 1000003) ^ this.f8153b.hashCode()) * 1000003) ^ this.f8154c.hashCode()) * 1000003) ^ this.f8155d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f8152a);
        sb.append(", wallClock=");
        sb.append(this.f8153b);
        sb.append(", monotonicClock=");
        sb.append(this.f8154c);
        sb.append(", backendName=");
        return AbstractC0804Lz.m4595l(this.f8155d, "}", sb);
    }
}
