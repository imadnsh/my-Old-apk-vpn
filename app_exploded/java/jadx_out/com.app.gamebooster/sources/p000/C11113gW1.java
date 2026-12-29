package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: gW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11113gW1 implements InterfaceC0477HC, Iterable, InterfaceC13687wE0 {

    /* renamed from: b */
    public int f45628b;

    /* renamed from: d */
    public int f45630d;

    /* renamed from: e */
    public int f45631e;

    /* renamed from: g */
    public boolean f45633g;

    /* renamed from: h */
    public int f45634h;

    /* renamed from: j */
    public HashMap f45636j;

    /* renamed from: k */
    public C12515p31 f45637k;

    /* renamed from: a */
    public int[] f45627a = new int[0];

    /* renamed from: c */
    public Object[] f45629c = new Object[0];

    /* renamed from: f */
    public final Object f45632f = new Object();

    /* renamed from: i */
    public ArrayList f45635i = new ArrayList();

    /* renamed from: a */
    public final int m29789a(C1009P7 c1009p7) {
        if (this.f45633g) {
            AbstractC6613gC.m29747a("Use active SlotWriter to determine anchor location instead");
        }
        if (!c1009p7.m5540a()) {
            AbstractC9119Iq1.m3678a("Anchor refers to a group that was removed");
        }
        return c1009p7.f11348a;
    }

    /* renamed from: b */
    public final void m29790b() {
        this.f45636j = new HashMap();
    }

    /* renamed from: d */
    public final C10950fW1 m29791d() {
        if (this.f45633g) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f45631e++;
        return new C10950fW1(this);
    }

    /* renamed from: f */
    public final C11602jW1 m29792f() {
        if (this.f45633g) {
            AbstractC6613gC.m29747a("Cannot start a writer when another writer is pending");
        }
        if (this.f45631e > 0) {
            AbstractC6613gC.m29747a("Cannot start a writer when a reader is pending");
        }
        this.f45633g = true;
        this.f45634h++;
        return new C11602jW1(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C9318Mi0(this, 0, this.f45628b);
    }

    /* renamed from: j */
    public final boolean m29793j(C1009P7 c1009p7) {
        int m30313e;
        return c1009p7.m5540a() && (m30313e = AbstractC11439iW1.m30313e(this.f45635i, c1009p7.f11348a, this.f45628b)) >= 0 && AbstractC10379bz0.m10859k(this.f45635i.get(m30313e), c1009p7);
    }

    /* renamed from: l */
    public final AbstractC9372Ni0 m29794l(int i) {
        int i2;
        ArrayList arrayList;
        int m30313e;
        HashMap hashMap = this.f45636j;
        if (hashMap != null) {
            if (this.f45633g) {
                AbstractC6613gC.m29747a("use active SlotWriter to crate an anchor for location instead");
            }
            C1009P7 c1009p7 = (i < 0 || i >= (i2 = this.f45628b) || (m30313e = AbstractC11439iW1.m30313e((arrayList = this.f45635i), i, i2)) < 0) ? null : (C1009P7) arrayList.get(m30313e);
            if (c1009p7 != null) {
                return (AbstractC9372Ni0) hashMap.get(c1009p7);
            }
        }
        return null;
    }
}
