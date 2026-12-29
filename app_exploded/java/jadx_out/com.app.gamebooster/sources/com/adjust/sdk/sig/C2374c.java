package com.adjust.sdk.sig;

import java.util.List;
import java.util.RandomAccess;
import p000.GD0;

/* renamed from: com.adjust.sdk.sig.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2374c extends AbstractC2379d implements RandomAccess {

    /* renamed from: a */
    public final AbstractC2379d f22960a;

    /* renamed from: b */
    public final int f22961b;

    /* renamed from: c */
    public final int f22962c;

    public C2374c(AbstractC2379d abstractC2379d, int i, int i2) {
        this.f22960a = abstractC2379d;
        this.f22961b = i;
        int mo11385a = abstractC2379d.mo11385a();
        if (i < 0 || i2 > mo11385a) {
            StringBuilder m2533o = GD0.m2533o(i, "fromIndex: ", i2, ", toIndex: ", ", size: ");
            m2533o.append(mo11385a);
            throw new IndexOutOfBoundsException(m2533o.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "fromIndex: ", i2, " > toIndex: "));
        }
        this.f22962c = i2 - i;
    }

    @Override // com.adjust.sdk.sig.AbstractC2379d
    /* renamed from: a */
    public final int mo11385a() {
        return this.f22962c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.f22962c;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(GD0.m2524f(i, "index: ", i2, ", size: "));
        }
        return this.f22960a.get(this.f22961b + i);
    }

    @Override // com.adjust.sdk.sig.AbstractC2379d, java.util.List
    public final List subList(int i, int i2) {
        int i3 = this.f22962c;
        if (i < 0 || i2 > i3) {
            StringBuilder m2533o = GD0.m2533o(i, "fromIndex: ", i2, ", toIndex: ", ", size: ");
            m2533o.append(i3);
            throw new IndexOutOfBoundsException(m2533o.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "fromIndex: ", i2, " > toIndex: "));
        }
        AbstractC2379d abstractC2379d = this.f22960a;
        int i4 = this.f22961b;
        return new C2374c(abstractC2379d, i + i4, i4 + i2);
    }
}
