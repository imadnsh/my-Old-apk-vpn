package p000;

import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: mm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12135mm1 extends AbstractC13114sl2 {

    /* renamed from: b */
    public AbstractC1191Rq f52729b;

    /* renamed from: c */
    public float f52730c = 1.0f;

    /* renamed from: d */
    public List f52731d;

    /* renamed from: e */
    public float f52732e;

    /* renamed from: f */
    public float f52733f;

    /* renamed from: g */
    public AbstractC1191Rq f52734g;

    /* renamed from: h */
    public int f52735h;

    /* renamed from: i */
    public int f52736i;

    /* renamed from: j */
    public float f52737j;

    /* renamed from: k */
    public float f52738k;

    /* renamed from: l */
    public float f52739l;

    /* renamed from: m */
    public float f52740m;

    /* renamed from: n */
    public boolean f52741n;

    /* renamed from: o */
    public boolean f52742o;

    /* renamed from: p */
    public boolean f52743p;

    /* renamed from: q */
    public F12 f52744q;

    /* renamed from: r */
    public final C6768ia f52745r;

    /* renamed from: s */
    public C6768ia f52746s;

    /* renamed from: t */
    public C6768ia f52747t;

    /* renamed from: u */
    public final Object f52748u;

    public C12135mm1() {
        int i = AbstractC11647jm2.f50361a;
        this.f52731d = C12994s00.f56619a;
        this.f52732e = 1.0f;
        this.f52735h = 0;
        this.f52736i = 0;
        this.f52737j = 4.0f;
        this.f52739l = 1.0f;
        this.f52741n = true;
        this.f52742o = true;
        C6768ia m32011a = AbstractC7544ka.m32011a();
        this.f52745r = m32011a;
        this.f52746s = m32011a;
        this.f52748u = AbstractC13019s81.m34079V(OM0.f10863c, C11972lm1.f51797j);
    }

    @Override // p000.AbstractC13114sl2
    /* renamed from: a */
    public final void mo4163a(InterfaceC0562IW interfaceC0562IW) {
        InterfaceC0562IW interfaceC0562IW2;
        F12 f12;
        if (this.f52741n) {
            C90.m1092i0(this.f52731d, this.f52745r);
            m32535e();
        } else if (this.f52743p) {
            m32535e();
        }
        this.f52741n = false;
        this.f52743p = false;
        AbstractC1191Rq abstractC1191Rq = this.f52729b;
        if (abstractC1191Rq != null) {
            interfaceC0562IW2 = interfaceC0562IW;
            InterfaceC0562IW.m3582c0(interfaceC0562IW2, this.f52746s, abstractC1191Rq, this.f52730c, null, 56);
        } else {
            interfaceC0562IW2 = interfaceC0562IW;
        }
        AbstractC1191Rq abstractC1191Rq2 = this.f52734g;
        if (abstractC1191Rq2 != null) {
            F12 f122 = this.f52744q;
            if (this.f52742o || f122 == null) {
                F12 f123 = new F12(this.f52733f, this.f52737j, this.f52735h, this.f52736i, 16);
                this.f52744q = f123;
                this.f52742o = false;
                f12 = f123;
            } else {
                f12 = f122;
            }
            InterfaceC0562IW.m3582c0(interfaceC0562IW2, this.f52746s, abstractC1191Rq2, this.f52732e, f12, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: e */
    public final void m32535e() {
        float f = this.f52738k;
        C6768ia c6768ia = this.f52745r;
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.f52739l == 1.0f) {
            this.f52746s = c6768ia;
            return;
        }
        if (AbstractC10379bz0.m10859k(this.f52746s, c6768ia)) {
            this.f52746s = AbstractC7544ka.m32011a();
        } else {
            Path.FillType fillType = this.f52746s.f47186a.getFillType();
            Path.FillType fillType2 = Path.FillType.EVEN_ODD;
            boolean z = fillType == fillType2;
            this.f52746s.f47186a.rewind();
            Path path = this.f52746s.f47186a;
            if (!z) {
                fillType2 = Path.FillType.WINDING;
            }
            path.setFillType(fillType2);
        }
        ?? r0 = this.f52748u;
        ((C7479ja) r0.getValue()).f50113a.setPath(c6768ia != null ? c6768ia.f47186a : null, false);
        float length = ((C7479ja) r0.getValue()).f50113a.getLength();
        float f2 = this.f52738k;
        float f3 = this.f52740m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.f52739l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((C7479ja) r0.getValue()).m31625a(f4, f5, this.f52746s);
            return;
        }
        C6768ia c6768ia2 = this.f52747t;
        if (c6768ia2 == null) {
            c6768ia2 = AbstractC7544ka.m32011a();
            this.f52747t = c6768ia2;
        }
        c6768ia2.m30348g();
        ((C7479ja) r0.getValue()).m31625a(f4, length, c6768ia2);
        InterfaceC11809km1.m32043b(this.f52746s, c6768ia2);
        c6768ia2.m30348g();
        ((C7479ja) r0.getValue()).m31625a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5, c6768ia2);
        InterfaceC11809km1.m32043b(this.f52746s, c6768ia2);
    }

    public final String toString() {
        return this.f52745r.toString();
    }
}
