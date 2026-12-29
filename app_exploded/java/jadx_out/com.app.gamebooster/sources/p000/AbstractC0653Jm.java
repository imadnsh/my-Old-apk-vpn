package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: Jm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0653Jm implements Cloneable {

    /* renamed from: a */
    public int f7403a;

    /* renamed from: h */
    public boolean f7410h;

    /* renamed from: l */
    public boolean f7414l;

    /* renamed from: m */
    public boolean f7415m;

    /* renamed from: o */
    public boolean f7417o;

    /* renamed from: b */
    public C7741nU f7404b = C7741nU.f53228d;

    /* renamed from: c */
    public EnumC10359bs1 f7405c = EnumC10359bs1.f22069c;

    /* renamed from: d */
    public boolean f7406d = true;

    /* renamed from: e */
    public int f7407e = -1;

    /* renamed from: f */
    public int f7408f = -1;

    /* renamed from: g */
    public KF0 f7409g = C14134z00.f61589b;

    /* renamed from: i */
    public C8721Bg1 f7411i = new C8721Bg1();

    /* renamed from: j */
    public C1452Vs f7412j = new C1452Vs(0);

    /* renamed from: k */
    public Class f7413k = Object.class;

    /* renamed from: n */
    public boolean f7416n = true;

    /* renamed from: f */
    public static boolean m3888f(int i, int i2) {
        return (i & i2) != 0;
    }

    /* renamed from: a */
    public AbstractC0653Jm mo3889a(AbstractC0653Jm abstractC0653Jm) {
        if (this.f7415m) {
            return clone().mo3889a(abstractC0653Jm);
        }
        int i = abstractC0653Jm.f7403a;
        if (m3888f(abstractC0653Jm.f7403a, 1048576)) {
            this.f7417o = abstractC0653Jm.f7417o;
        }
        if (m3888f(abstractC0653Jm.f7403a, 4)) {
            this.f7404b = abstractC0653Jm.f7404b;
        }
        if (m3888f(abstractC0653Jm.f7403a, 8)) {
            this.f7405c = abstractC0653Jm.f7405c;
        }
        if (m3888f(abstractC0653Jm.f7403a, 16)) {
            this.f7403a &= -33;
        }
        if (m3888f(abstractC0653Jm.f7403a, 32)) {
            this.f7403a &= -17;
        }
        if (m3888f(abstractC0653Jm.f7403a, 64)) {
            this.f7403a &= -129;
        }
        if (m3888f(abstractC0653Jm.f7403a, 128)) {
            this.f7403a &= -65;
        }
        if (m3888f(abstractC0653Jm.f7403a, 256)) {
            this.f7406d = abstractC0653Jm.f7406d;
        }
        if (m3888f(abstractC0653Jm.f7403a, 512)) {
            this.f7408f = abstractC0653Jm.f7408f;
            this.f7407e = abstractC0653Jm.f7407e;
        }
        if (m3888f(abstractC0653Jm.f7403a, 1024)) {
            this.f7409g = abstractC0653Jm.f7409g;
        }
        if (m3888f(abstractC0653Jm.f7403a, 4096)) {
            this.f7413k = abstractC0653Jm.f7413k;
        }
        if (m3888f(abstractC0653Jm.f7403a, 8192)) {
            this.f7403a &= -16385;
        }
        if (m3888f(abstractC0653Jm.f7403a, 16384)) {
            this.f7403a &= -8193;
        }
        if (m3888f(abstractC0653Jm.f7403a, 131072)) {
            this.f7410h = abstractC0653Jm.f7410h;
        }
        if (m3888f(abstractC0653Jm.f7403a, 2048)) {
            this.f7412j.putAll(abstractC0653Jm.f7412j);
            this.f7416n = abstractC0653Jm.f7416n;
        }
        this.f7403a |= abstractC0653Jm.f7403a;
        this.f7411i.f1209b.mo7766g(abstractC0653Jm.f7411i.f1209b);
        m3897j();
        return this;
    }

    @Override // 
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC0653Jm clone() {
        try {
            AbstractC0653Jm abstractC0653Jm = (AbstractC0653Jm) super.clone();
            C8721Bg1 c8721Bg1 = new C8721Bg1();
            abstractC0653Jm.f7411i = c8721Bg1;
            c8721Bg1.f1209b.mo7766g(this.f7411i.f1209b);
            C1452Vs c1452Vs = new C1452Vs(0);
            abstractC0653Jm.f7412j = c1452Vs;
            c1452Vs.putAll(this.f7412j);
            abstractC0653Jm.f7414l = false;
            abstractC0653Jm.f7415m = false;
            return abstractC0653Jm;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public final AbstractC0653Jm m3891c(Class cls) {
        if (this.f7415m) {
            return clone().m3891c(cls);
        }
        this.f7413k = cls;
        this.f7403a |= 4096;
        m3897j();
        return this;
    }

    /* renamed from: d */
    public final AbstractC0653Jm m3892d(C7741nU c7741nU) {
        if (this.f7415m) {
            return clone().m3892d(c7741nU);
        }
        this.f7404b = c7741nU;
        this.f7403a |= 4;
        m3897j();
        return this;
    }

    /* renamed from: e */
    public final boolean m3893e(AbstractC0653Jm abstractC0653Jm) {
        abstractC0653Jm.getClass();
        if (Float.compare(1.0f, 1.0f) != 0) {
            return false;
        }
        char[] cArr = AbstractC10992fl2.f45181a;
        return this.f7406d == abstractC0653Jm.f7406d && this.f7407e == abstractC0653Jm.f7407e && this.f7408f == abstractC0653Jm.f7408f && this.f7410h == abstractC0653Jm.f7410h && this.f7404b.equals(abstractC0653Jm.f7404b) && this.f7405c == abstractC0653Jm.f7405c && this.f7411i.equals(abstractC0653Jm.f7411i) && this.f7412j.equals(abstractC0653Jm.f7412j) && this.f7413k.equals(abstractC0653Jm.f7413k) && this.f7409g.equals(abstractC0653Jm.f7409g);
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC0653Jm) {
            return m3893e((AbstractC0653Jm) obj);
        }
        return false;
    }

    /* renamed from: g */
    public final AbstractC0653Jm m3894g(C0166CV c0166cv, AbstractC0792Lo abstractC0792Lo) {
        if (this.f7415m) {
            return clone().m3894g(c0166cv, abstractC0792Lo);
        }
        m3898k(C0166CV.f1946g, c0166cv);
        return m3901n(abstractC0792Lo, false);
    }

    /* renamed from: h */
    public final AbstractC0653Jm m3895h(int i, int i2) {
        if (this.f7415m) {
            return clone().m3895h(i, i2);
        }
        this.f7408f = i;
        this.f7407e = i2;
        this.f7403a |= 512;
        m3897j();
        return this;
    }

    public int hashCode() {
        char[] cArr = AbstractC10992fl2.f45181a;
        return AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29630h(AbstractC10992fl2.m29629g(0, AbstractC10992fl2.m29629g(0, AbstractC10992fl2.m29629g(1, AbstractC10992fl2.m29629g(this.f7410h ? 1 : 0, AbstractC10992fl2.m29629g(this.f7408f, AbstractC10992fl2.m29629g(this.f7407e, AbstractC10992fl2.m29629g(this.f7406d ? 1 : 0, AbstractC10992fl2.m29630h(AbstractC10992fl2.m29629g(0, AbstractC10992fl2.m29630h(AbstractC10992fl2.m29629g(0, AbstractC10992fl2.m29630h(AbstractC10992fl2.m29629g(0, AbstractC10992fl2.m29629g(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.f7404b), this.f7405c), this.f7411i), this.f7412j), this.f7413k), this.f7409g), null);
    }

    /* renamed from: i */
    public final AbstractC0653Jm m3896i() {
        if (this.f7415m) {
            return clone().m3896i();
        }
        this.f7405c = EnumC10359bs1.f22070d;
        this.f7403a |= 8;
        m3897j();
        return this;
    }

    /* renamed from: j */
    public final void m3897j() {
        if (this.f7414l) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    /* renamed from: k */
    public final AbstractC0653Jm m3898k(C14075yg1 c14075yg1, C0166CV c0166cv) {
        if (this.f7415m) {
            return clone().m3898k(c14075yg1, c0166cv);
        }
        H02.m2940o(c14075yg1);
        this.f7411i.f1209b.put(c14075yg1, c0166cv);
        m3897j();
        return this;
    }

    /* renamed from: l */
    public final AbstractC0653Jm m3899l(C9685Tc1 c9685Tc1) {
        if (this.f7415m) {
            return clone().m3899l(c9685Tc1);
        }
        this.f7409g = c9685Tc1;
        this.f7403a |= 1024;
        m3897j();
        return this;
    }

    /* renamed from: m */
    public final AbstractC0653Jm m3900m() {
        if (this.f7415m) {
            return clone().m3900m();
        }
        this.f7406d = false;
        this.f7403a |= 256;
        m3897j();
        return this;
    }

    /* renamed from: n */
    public final AbstractC0653Jm m3901n(Id2 id2, boolean z) {
        if (this.f7415m) {
            return clone().m3901n(id2, z);
        }
        C1169RW c1169rw = new C1169RW(id2, z);
        m3902o(Bitmap.class, id2, z);
        m3902o(Drawable.class, c1169rw, z);
        m3902o(BitmapDrawable.class, c1169rw, z);
        m3902o(C13260tg0.class, new C13586vg0(id2), z);
        m3897j();
        return this;
    }

    /* renamed from: o */
    public final AbstractC0653Jm m3902o(Class cls, Id2 id2, boolean z) {
        if (this.f7415m) {
            return clone().m3902o(cls, id2, z);
        }
        H02.m2940o(id2);
        this.f7412j.put(cls, id2);
        int i = this.f7403a;
        this.f7403a = 67584 | i;
        this.f7416n = false;
        if (z) {
            this.f7403a = i | 198656;
            this.f7410h = true;
        }
        m3897j();
        return this;
    }

    /* renamed from: p */
    public final AbstractC0653Jm m3903p() {
        if (this.f7415m) {
            return clone().m3903p();
        }
        this.f7417o = true;
        this.f7403a |= 1048576;
        m3897j();
        return this;
    }
}
