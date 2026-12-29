package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: im2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11484im2 extends AbstractC11810km2 implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final String f47306a;

    /* renamed from: b */
    public final float f47307b;

    /* renamed from: c */
    public final float f47308c;

    /* renamed from: d */
    public final float f47309d;

    /* renamed from: e */
    public final float f47310e;

    /* renamed from: f */
    public final float f47311f;

    /* renamed from: g */
    public final float f47312g;

    /* renamed from: h */
    public final float f47313h;

    /* renamed from: i */
    public final List f47314i;

    /* renamed from: j */
    public final List f47315j;

    public C11484im2(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.f47306a = str;
        this.f47307b = f;
        this.f47308c = f2;
        this.f47309d = f3;
        this.f47310e = f4;
        this.f47311f = f5;
        this.f47312g = f6;
        this.f47313h = f7;
        this.f47314i = list;
        this.f47315j = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C11484im2)) {
            C11484im2 c11484im2 = (C11484im2) obj;
            return AbstractC10379bz0.m10859k(this.f47306a, c11484im2.f47306a) && this.f47307b == c11484im2.f47307b && this.f47308c == c11484im2.f47308c && this.f47309d == c11484im2.f47309d && this.f47310e == c11484im2.f47310e && this.f47311f == c11484im2.f47311f && this.f47312g == c11484im2.f47312g && this.f47313h == c11484im2.f47313h && AbstractC10379bz0.m10859k(this.f47314i, c11484im2.f47314i) && AbstractC10379bz0.m10859k(this.f47315j, c11484im2.f47315j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47315j.hashCode() + AbstractC13186t92.m34586d(AbstractC8432xM.m35716b(this.f47313h, AbstractC8432xM.m35716b(this.f47312g, AbstractC8432xM.m35716b(this.f47311f, AbstractC8432xM.m35716b(this.f47310e, AbstractC8432xM.m35716b(this.f47309d, AbstractC8432xM.m35716b(this.f47308c, AbstractC8432xM.m35716b(this.f47307b, this.f47306a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f47314i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C13271tj2(this);
    }
}
