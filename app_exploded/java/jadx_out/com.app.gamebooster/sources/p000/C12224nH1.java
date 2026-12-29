package p000;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: nH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12224nH1 extends AbstractC0653Jm {

    /* renamed from: A */
    public boolean f53091A;

    /* renamed from: p */
    public final Context f53092p;

    /* renamed from: q */
    public final ComponentCallbacks2C13368uH1 f53093q;

    /* renamed from: r */
    public final Class f53094r;

    /* renamed from: s */
    public final C13589vh0 f53095s;

    /* renamed from: t */
    public C10812eg0 f53096t;

    /* renamed from: u */
    public Object f53097u;

    /* renamed from: v */
    public ArrayList f53098v;

    /* renamed from: w */
    public C12224nH1 f53099w;

    /* renamed from: x */
    public C12224nH1 f53100x;

    /* renamed from: y */
    public final boolean f53101y = true;

    /* renamed from: z */
    public boolean f53102z;

    static {
    }

    public C12224nH1(ComponentCallbacks2C2920a componentCallbacks2C2920a, ComponentCallbacks2C13368uH1 componentCallbacks2C13368uH1, Class cls, Context context) {
        C13857xH1 c13857xH1;
        this.f53093q = componentCallbacks2C13368uH1;
        this.f53094r = cls;
        this.f53092p = context;
        C1969bi c1969bi = componentCallbacks2C13368uH1.f58336a.f26587c.f59278f;
        C10812eg0 c10812eg0 = (C10812eg0) c1969bi.get(cls);
        if (c10812eg0 == null) {
            Iterator it = ((C1438Vh) c1969bi.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    c10812eg0 = (C10812eg0) entry.getValue();
                }
            }
        }
        this.f53096t = c10812eg0 == null ? C13589vh0.f59272k : c10812eg0;
        this.f53095s = componentCallbacks2C2920a.f26587c;
        Iterator it2 = componentCallbacks2C13368uH1.f58344i.iterator();
        while (it2.hasNext()) {
            if (it2.next() != null) {
                throw new ClassCastException();
            }
            m32668q();
        }
        synchronized (componentCallbacks2C13368uH1) {
            c13857xH1 = componentCallbacks2C13368uH1.f58345j;
        }
        mo3889a(c13857xH1);
    }

    @Override // p000.AbstractC0653Jm
    public final boolean equals(Object obj) {
        if (!(obj instanceof C12224nH1)) {
            return false;
        }
        C12224nH1 c12224nH1 = (C12224nH1) obj;
        return super.equals(c12224nH1) && Objects.equals(this.f53094r, c12224nH1.f53094r) && this.f53096t.equals(c12224nH1.f53096t) && Objects.equals(this.f53097u, c12224nH1.f53097u) && Objects.equals(this.f53098v, c12224nH1.f53098v) && Objects.equals(this.f53099w, c12224nH1.f53099w) && Objects.equals(this.f53100x, c12224nH1.f53100x) && this.f53101y == c12224nH1.f53101y && this.f53102z == c12224nH1.f53102z;
    }

    @Override // p000.AbstractC0653Jm
    public final int hashCode() {
        return AbstractC10992fl2.m29629g(this.f53102z ? 1 : 0, AbstractC10992fl2.m29629g(this.f53101y ? 1 : 0, AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(super.hashCode(), this.f53094r), this.f53096t), this.f53097u), this.f53098v), this.f53099w), this.f53100x), null)));
    }

    /* renamed from: q */
    public final C12224nH1 m32668q() {
        if (this.f7415m) {
            return clone().m32668q();
        }
        m3897j();
        return this;
    }

    @Override // p000.AbstractC0653Jm
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final C12224nH1 mo3889a(AbstractC0653Jm abstractC0653Jm) {
        H02.m2940o(abstractC0653Jm);
        return (C12224nH1) super.mo3889a(abstractC0653Jm);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final InterfaceC11572jH1 m32670s(Object obj, InterfaceC11218h62 interfaceC11218h62, InterfaceC12389oH1 interfaceC12389oH1, C10812eg0 c10812eg0, EnumC10359bs1 enumC10359bs1, int i, int i2, AbstractC0653Jm abstractC0653Jm) {
        InterfaceC12389oH1 interfaceC12389oH12;
        InterfaceC12389oH1 interfaceC12389oH13;
        AbstractC0653Jm abstractC0653Jm2;
        WU1 wu1;
        EnumC10359bs1 enumC10359bs12;
        if (this.f53100x != null) {
            interfaceC12389oH13 = new P10(obj, interfaceC12389oH1);
            interfaceC12389oH12 = interfaceC12389oH13;
        } else {
            interfaceC12389oH12 = null;
            interfaceC12389oH13 = interfaceC12389oH1;
        }
        C12224nH1 c12224nH1 = this.f53099w;
        if (c12224nH1 == null) {
            Context context = this.f53092p;
            C13589vh0 c13589vh0 = this.f53095s;
            abstractC0653Jm2 = abstractC0653Jm;
            wu1 = new WU1(context, c13589vh0, obj, this.f53097u, this.f53094r, abstractC0653Jm2, i, i2, enumC10359bs1, interfaceC11218h62, this.f53098v, interfaceC12389oH13, c13589vh0.f59279g, c10812eg0.f44301a);
        } else {
            if (this.f53091A) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            C10812eg0 c10812eg02 = c12224nH1.f53101y ? c10812eg0 : c12224nH1.f53096t;
            if (AbstractC0653Jm.m3888f(c12224nH1.f7403a, 8)) {
                enumC10359bs12 = this.f53099w.f7405c;
            } else {
                int ordinal = enumC10359bs1.ordinal();
                if (ordinal == 0 || ordinal == 1) {
                    enumC10359bs12 = EnumC10359bs1.f22067a;
                } else if (ordinal == 2) {
                    enumC10359bs12 = EnumC10359bs1.f22068b;
                } else {
                    if (ordinal != 3) {
                        throw new IllegalArgumentException("unknown priority: " + this.f7405c);
                    }
                    enumC10359bs12 = EnumC10359bs1.f22069c;
                }
            }
            EnumC10359bs1 enumC10359bs13 = enumC10359bs12;
            C12224nH1 c12224nH12 = this.f53099w;
            int i3 = c12224nH12.f7408f;
            int i4 = c12224nH12.f7407e;
            if (AbstractC10992fl2.m29631i(i, i2)) {
                C12224nH1 c12224nH13 = this.f53099w;
                if (!AbstractC10992fl2.m29631i(c12224nH13.f7408f, c12224nH13.f7407e)) {
                    i3 = abstractC0653Jm.f7408f;
                    i4 = abstractC0653Jm.f7407e;
                }
            }
            int i5 = i4;
            C8816Da2 c8816Da2 = new C8816Da2(obj, interfaceC12389oH13);
            Context context2 = this.f53092p;
            C8816Da2 c8816Da22 = c8816Da2;
            C13589vh0 c13589vh02 = this.f53095s;
            WU1 wu12 = new WU1(context2, c13589vh02, obj, this.f53097u, this.f53094r, abstractC0653Jm, i, i2, enumC10359bs1, interfaceC11218h62, this.f53098v, c8816Da22, c13589vh02.f59279g, c10812eg0.f44301a);
            this.f53091A = true;
            C12224nH1 c12224nH14 = this.f53099w;
            InterfaceC11572jH1 m32670s = c12224nH14.m32670s(obj, interfaceC11218h62, c8816Da22, c10812eg02, enumC10359bs13, i3, i5, c12224nH14);
            this.f53091A = false;
            c8816Da22.f2766c = wu12;
            c8816Da22.f2767d = m32670s;
            abstractC0653Jm2 = abstractC0653Jm;
            wu1 = c8816Da22;
        }
        if (interfaceC12389oH12 == null) {
            return wu1;
        }
        C12224nH1 c12224nH15 = this.f53100x;
        int i6 = c12224nH15.f7408f;
        int i7 = c12224nH15.f7407e;
        if (AbstractC10992fl2.m29631i(i, i2)) {
            C12224nH1 c12224nH16 = this.f53100x;
            if (!AbstractC10992fl2.m29631i(c12224nH16.f7408f, c12224nH16.f7407e)) {
                i6 = abstractC0653Jm2.f7408f;
                i7 = abstractC0653Jm2.f7407e;
            }
        }
        int i8 = i7;
        C12224nH1 c12224nH17 = this.f53100x;
        P10 p10 = interfaceC12389oH12;
        InterfaceC11572jH1 m32670s2 = c12224nH17.m32670s(obj, interfaceC11218h62, p10, c12224nH17.f53096t, c12224nH17.f7405c, i6, i8, c12224nH17);
        p10.f11311c = wu1;
        p10.f11312d = m32670s2;
        return p10;
    }

    @Override // p000.AbstractC0653Jm
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C12224nH1 clone() {
        C12224nH1 c12224nH1 = (C12224nH1) super.clone();
        c12224nH1.f53096t = c12224nH1.f53096t.clone();
        if (c12224nH1.f53098v != null) {
            c12224nH1.f53098v = new ArrayList(c12224nH1.f53098v);
        }
        C12224nH1 c12224nH12 = c12224nH1.f53099w;
        if (c12224nH12 != null) {
            c12224nH1.f53099w = c12224nH12.clone();
        }
        C12224nH1 c12224nH13 = c12224nH1.f53100x;
        if (c12224nH13 != null) {
            c12224nH1.f53100x = c12224nH13.clone();
        }
        return c12224nH1;
    }

    /* renamed from: u */
    public final void m32672u(InterfaceC11218h62 interfaceC11218h62, AbstractC0653Jm abstractC0653Jm) {
        H02.m2940o(interfaceC11218h62);
        if (!this.f53102z) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC11572jH1 m32670s = m32670s(new Object(), interfaceC11218h62, null, this.f53096t, abstractC0653Jm.f7405c, abstractC0653Jm.f7408f, abstractC0653Jm.f7407e, abstractC0653Jm);
        InterfaceC11572jH1 mo1394a = interfaceC11218h62.mo1394a();
        if (m32670s.mo1541e(mo1394a) && (abstractC0653Jm.f7406d || !mo1394a.mo1538b())) {
            H02.m2941p(mo1394a, "Argument must not be null");
            if (mo1394a.isRunning()) {
                return;
            }
            mo1394a.mo1546j();
            return;
        }
        this.f53093q.m34870i(interfaceC11218h62);
        interfaceC11218h62.mo1400g(m32670s);
        ComponentCallbacks2C13368uH1 componentCallbacks2C13368uH1 = this.f53093q;
        synchronized (componentCallbacks2C13368uH1) {
            componentCallbacks2C13368uH1.f58341f.f51370a.add(interfaceC11218h62);
            C11437iV1 c11437iV1 = componentCallbacks2C13368uH1.f58339d;
            ((Set) c11437iV1.f47148c).add(m32670s);
            if (c11437iV1.f47147b) {
                m32670s.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) c11437iV1.f47149d).add(m32670s);
            } else {
                m32670s.mo1546j();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32673v(android.widget.ImageView r5) {
        /*
            r4 = this;
            p000.AbstractC10992fl2.m29623a()
            p000.H02.m2940o(r5)
            r0 = 2048(0x800, float:2.87E-42)
            int r1 = r4.f7403a
            boolean r0 = p000.AbstractC0653Jm.m3888f(r1, r0)
            if (r0 != 0) goto L6d
            android.widget.ImageView$ScaleType r0 = r5.getScaleType()
            if (r0 == 0) goto L6d
            int[] r0 = p000.AbstractC12061mH1.f52311a
            android.widget.ImageView$ScaleType r1 = r5.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            switch(r0) {
                case 1: goto L5d;
                case 2: goto L4b;
                case 3: goto L39;
                case 4: goto L39;
                case 5: goto L39;
                case 6: goto L27;
                default: goto L26;
            }
        L26:
            goto L6d
        L27:
            nH1 r0 = r4.clone()
            CV r2 = p000.C0166CV.f1942c
            ev r3 = new ev
            r3.<init>()
            Jm r0 = r0.m3894g(r2, r3)
            r0.f7416n = r1
            goto L6e
        L39:
            nH1 r0 = r4.clone()
            CV r2 = p000.C0166CV.f1941b
            s80 r3 = new s80
            r3.<init>()
            Jm r0 = r0.m3894g(r2, r3)
            r0.f7416n = r1
            goto L6e
        L4b:
            nH1 r0 = r4.clone()
            CV r2 = p000.C0166CV.f1942c
            ev r3 = new ev
            r3.<init>()
            Jm r0 = r0.m3894g(r2, r3)
            r0.f7416n = r1
            goto L6e
        L5d:
            nH1 r0 = r4.clone()
            CV r1 = p000.C0166CV.f1943d
            dv r2 = new dv
            r2.<init>()
            Jm r0 = r0.m3894g(r1, r2)
            goto L6e
        L6d:
            r0 = r4
        L6e:
            vh0 r1 = r4.f53095s
            TA1 r1 = r1.f59275c
            r1.getClass()
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            java.lang.Class r2 = r4.f53094r
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L86
            Co r1 = new Co
            r2 = 0
            r1.<init>(r5, r2)
            goto L94
        L86:
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L98
            Co r1 = new Co
            r2 = 1
            r1.<init>(r5, r2)
        L94:
            r4.m32672u(r1, r0)
            return
        L98:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unhandled class: "
            java.lang.String r1 = ", try .as*(Class).transcode(ResourceTranscoder)"
            java.lang.String r0 = p000.AbstractC9327Mm1.m4811r(r0, r1, r2)
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12224nH1.m32673v(android.widget.ImageView):void");
    }

    /* renamed from: w */
    public final C12224nH1 m32674w(Object obj) {
        if (this.f7415m) {
            return clone().m32674w(obj);
        }
        this.f53097u = obj;
        this.f53102z = true;
        m3897j();
        return this;
    }
}
