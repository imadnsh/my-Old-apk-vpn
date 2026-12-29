package androidx.datastore.preferences.protobuf;

import p000.AbstractC9150Jf0;
import p000.C10234b50;
import p000.C13893xZ1;
import p000.C7440iz;
import p000.C8129ss;
import p000.GD0;
import p000.InterfaceC12563pM1;
import p000.Y40;

/* renamed from: androidx.datastore.preferences.protobuf.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1797h implements InterfaceC12563pM1 {

    /* renamed from: a */
    public final AbstractC1790a f20919a;

    /* renamed from: b */
    public final AbstractC1799j f20920b;

    /* renamed from: c */
    public final C10234b50 f20921c;

    public C1797h(AbstractC1799j abstractC1799j, C10234b50 c10234b50, AbstractC1790a abstractC1790a) {
        this.f20920b = abstractC1799j;
        c10234b50.getClass();
        this.f20921c = c10234b50;
        this.f20919a = abstractC1790a;
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: a */
    public final AbstractC1794e mo9714a() {
        AbstractC1790a abstractC1790a = this.f20919a;
        return abstractC1790a instanceof AbstractC1794e ? ((AbstractC1794e) abstractC1790a).m9691i() : ((AbstractC9150Jf0) ((AbstractC1794e) abstractC1790a).mo9688c(5)).m3863b();
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: b */
    public final void mo9715b(Object obj, Object obj2) {
        AbstractC1798i.m9745k(this.f20920b, obj, obj2);
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: c */
    public final void mo9716c(Object obj) {
        ((C1801l) this.f20920b).getClass();
        C1800k c1800k = ((AbstractC1794e) obj).unknownFields;
        if (c1800k.f20930e) {
            c1800k.f20930e = false;
        }
        this.f20921c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: d */
    public final boolean mo9717d(Object obj) {
        this.f20921c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: e */
    public final void mo9718e(Object obj, C1793d c1793d, Y40 y40) {
        this.f20920b.mo9761a(obj);
        this.f20921c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: f */
    public final int mo9719f(AbstractC1794e abstractC1794e) {
        ((C1801l) this.f20920b).getClass();
        C1800k c1800k = abstractC1794e.unknownFields;
        int i = c1800k.f20929d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < c1800k.f20926a; i3++) {
            int i4 = c1800k.f20927b[i3] >>> 3;
            i2 += C7440iz.m31359w0(3, (C8129ss) c1800k.f20928c[i3]) + C7440iz.m31357A0(i4) + C7440iz.m31362z0(2) + (C7440iz.m31362z0(1) * 2);
        }
        c1800k.f20929d = i2;
        return i2;
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: g */
    public final void mo9720g(Object obj, C13893xZ1 c13893xZ1) {
        this.f20921c.getClass();
        GD0.m2537s(obj);
        throw null;
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: h */
    public final int mo9721h(AbstractC1794e abstractC1794e) {
        ((C1801l) this.f20920b).getClass();
        return abstractC1794e.unknownFields.hashCode();
    }

    @Override // p000.InterfaceC12563pM1
    /* renamed from: i */
    public final boolean mo9722i(AbstractC1794e abstractC1794e, AbstractC1794e abstractC1794e2) {
        C1801l c1801l = (C1801l) this.f20920b;
        c1801l.getClass();
        C1800k c1800k = abstractC1794e.unknownFields;
        c1801l.getClass();
        return c1800k.equals(abstractC1794e2.unknownFields);
    }
}
