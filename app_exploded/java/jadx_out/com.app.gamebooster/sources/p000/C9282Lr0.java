package p000;

import android.os.Bundle;
import kotlin.Pair;

/* renamed from: Lr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9282Lr0 {

    /* renamed from: a */
    public final String f8982a;

    /* renamed from: b */
    public final int f8983b;

    /* renamed from: c */
    public final int f8984c;

    public C9282Lr0(String str, int i, int i2) {
        this.f8982a = str;
        this.f8983b = i;
        this.f8984c = i2;
    }

    /* renamed from: a */
    public final Bundle m4557a() {
        return C10987fk0.m29569i(new Pair("data", this.f8982a), new Pair("size", C10987fk0.m29569i(new Pair("width", Integer.valueOf(this.f8983b)), new Pair("height", Integer.valueOf(this.f8984c)))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9282Lr0)) {
            return false;
        }
        C9282Lr0 c9282Lr0 = (C9282Lr0) obj;
        return AbstractC10379bz0.m10859k(this.f8982a, c9282Lr0.f8982a) && this.f8983b == c9282Lr0.f8983b && this.f8984c == c9282Lr0.f8984c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8984c) + GD0.m2519a(this.f8983b, this.f8982a.hashCode() * 31, 31);
    }

    public final String toString() {
        return AbstractC0804Lz.m4590g(this.f8984c, ")", AbstractC8323vk.m35206q("ImageResult(base64Image=", this.f8982a, ", width=", this.f8983b, ", height="));
    }
}
