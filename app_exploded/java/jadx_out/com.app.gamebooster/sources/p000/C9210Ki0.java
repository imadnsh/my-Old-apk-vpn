package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Ki0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9210Ki0 extends AbstractC13114sl2 {

    /* renamed from: b */
    public float[] f8121b;

    /* renamed from: c */
    public final ArrayList f8122c = new ArrayList();

    /* renamed from: d */
    public boolean f8123d = true;

    /* renamed from: e */
    public long f8124e = C8604zz.f62154g;

    /* renamed from: f */
    public List f8125f;

    /* renamed from: g */
    public boolean f8126g;

    /* renamed from: h */
    public C6768ia f8127h;

    /* renamed from: i */
    public Function1 f8128i;

    /* renamed from: j */
    public final C8150t7 f8129j;

    /* renamed from: k */
    public String f8130k;

    /* renamed from: l */
    public float f8131l;

    /* renamed from: m */
    public float f8132m;

    /* renamed from: n */
    public float f8133n;

    /* renamed from: o */
    public float f8134o;

    /* renamed from: p */
    public float f8135p;

    /* renamed from: q */
    public float f8136q;

    /* renamed from: r */
    public float f8137r;

    /* renamed from: s */
    public boolean f8138s;

    public C9210Ki0() {
        int i = AbstractC11647jm2.f50361a;
        this.f8125f = C12994s00.f56619a;
        this.f8126g = true;
        this.f8129j = new C8150t7(this, 25);
        this.f8130k = "";
        this.f8134o = 1.0f;
        this.f8135p = 1.0f;
        this.f8138s = true;
    }

    @Override // p000.AbstractC13114sl2
    /* renamed from: a */
    public final void mo4163a(InterfaceC0562IW interfaceC0562IW) {
        if (this.f8138s) {
            float[] fArr = this.f8121b;
            if (fArr == null) {
                fArr = VW0.m7635a();
                this.f8121b = fArr;
            } else {
                VW0.m7638d(fArr);
            }
            VW0.m7640f(fArr, this.f8136q + this.f8132m, this.f8137r + this.f8133n);
            float f = this.f8131l;
            if (fArr.length >= 16) {
                double d = f * 0.017453292519943295d;
                float sin = (float) Math.sin(d);
                float cos = (float) Math.cos(d);
                float f2 = fArr[0];
                float f3 = fArr[4];
                float f4 = (sin * f3) + (cos * f2);
                float f5 = -sin;
                float f6 = (f3 * cos) + (f2 * f5);
                float f7 = fArr[1];
                float f8 = fArr[5];
                float f9 = (sin * f8) + (cos * f7);
                float f10 = (f8 * cos) + (f7 * f5);
                float f11 = fArr[2];
                float f12 = fArr[6];
                float f13 = (sin * f12) + (cos * f11);
                float f14 = (f12 * cos) + (f11 * f5);
                float f15 = fArr[3];
                float f16 = fArr[7];
                fArr[0] = f4;
                fArr[1] = f9;
                fArr[2] = f13;
                fArr[3] = (sin * f16) + (cos * f15);
                fArr[4] = f6;
                fArr[5] = f10;
                fArr[6] = f14;
                fArr[7] = (cos * f16) + (f5 * f15);
            }
            float f17 = this.f8134o;
            float f18 = this.f8135p;
            if (fArr.length >= 16) {
                fArr[0] = fArr[0] * f17;
                fArr[1] = fArr[1] * f17;
                fArr[2] = fArr[2] * f17;
                fArr[3] = fArr[3] * f17;
                fArr[4] = fArr[4] * f18;
                fArr[5] = fArr[5] * f18;
                fArr[6] = fArr[6] * f18;
                fArr[7] = fArr[7] * f18;
                fArr[8] = fArr[8] * 1.0f;
                fArr[9] = fArr[9] * 1.0f;
                fArr[10] = fArr[10] * 1.0f;
                fArr[11] = fArr[11] * 1.0f;
            }
            VW0.m7640f(fArr, -this.f8132m, -this.f8133n);
            this.f8138s = false;
        }
        if (this.f8126g) {
            if (!this.f8125f.isEmpty()) {
                C6768ia c6768ia = this.f8127h;
                if (c6768ia == null) {
                    c6768ia = AbstractC7544ka.m32011a();
                    this.f8127h = c6768ia;
                }
                C90.m1092i0(this.f8125f, c6768ia);
            }
            this.f8126g = false;
        }
        C0495HS mo3594h0 = interfaceC0562IW.mo3594h0();
        long m3158G = mo3594h0.m3158G();
        mo3594h0.m3155B().mo28761n();
        try {
            C0495HS c0495hs = (C0495HS) ((Q71) mo3594h0.f5793a).f12243a;
            float[] fArr2 = this.f8121b;
            if (fArr2 != null) {
                c0495hs.m3155B().mo28763p(fArr2);
            }
            C6768ia c6768ia2 = this.f8127h;
            if (!this.f8125f.isEmpty() && c6768ia2 != null) {
                c0495hs.m3155B().mo28749b(c6768ia2);
            }
            ArrayList arrayList = this.f8122c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((AbstractC13114sl2) arrayList.get(i)).mo4163a(interfaceC0562IW);
            }
        } finally {
            mo3594h0.m3155B().mo28755h();
            mo3594h0.m3172V(m3158G);
        }
    }

    @Override // p000.AbstractC13114sl2
    /* renamed from: b */
    public final Function1 mo4164b() {
        return this.f8128i;
    }

    @Override // p000.AbstractC13114sl2
    /* renamed from: d */
    public final void mo4165d(C8150t7 c8150t7) {
        this.f8128i = c8150t7;
    }

    /* renamed from: e */
    public final void m4166e(int i, AbstractC13114sl2 abstractC13114sl2) {
        ArrayList arrayList = this.f8122c;
        if (i < arrayList.size()) {
            arrayList.set(i, abstractC13114sl2);
        } else {
            arrayList.add(abstractC13114sl2);
        }
        m4168g(abstractC13114sl2);
        abstractC13114sl2.mo4165d(this.f8129j);
        m34414c();
    }

    /* renamed from: f */
    public final void m4167f(long j) {
        if (this.f8123d && j != 16) {
            long j2 = this.f8124e;
            if (j2 == 16) {
                this.f8124e = j;
                return;
            }
            int i = AbstractC11647jm2.f50361a;
            if (C8604zz.m36414h(j2) == C8604zz.m36414h(j) && C8604zz.m36413g(j2) == C8604zz.m36413g(j) && C8604zz.m36411e(j2) == C8604zz.m36411e(j)) {
                return;
            }
            this.f8123d = false;
            this.f8124e = C8604zz.f62154g;
        }
    }

    /* renamed from: g */
    public final void m4168g(AbstractC13114sl2 abstractC13114sl2) {
        if (!(abstractC13114sl2 instanceof C12135mm1)) {
            if (abstractC13114sl2 instanceof C9210Ki0) {
                C9210Ki0 c9210Ki0 = (C9210Ki0) abstractC13114sl2;
                if (c9210Ki0.f8123d && this.f8123d) {
                    m4167f(c9210Ki0.f8124e);
                    return;
                } else {
                    this.f8123d = false;
                    this.f8124e = C8604zz.f62154g;
                    return;
                }
            }
            return;
        }
        C12135mm1 c12135mm1 = (C12135mm1) abstractC13114sl2;
        AbstractC1191Rq abstractC1191Rq = c12135mm1.f52729b;
        if (this.f8123d && abstractC1191Rq != null) {
            if (abstractC1191Rq instanceof AX1) {
                m4167f(((AX1) abstractC1191Rq).f271a);
            } else {
                this.f8123d = false;
                this.f8124e = C8604zz.f62154g;
            }
        }
        AbstractC1191Rq abstractC1191Rq2 = c12135mm1.f52734g;
        if (this.f8123d && abstractC1191Rq2 != null) {
            if (abstractC1191Rq2 instanceof AX1) {
                m4167f(((AX1) abstractC1191Rq2).f271a);
            } else {
                this.f8123d = false;
                this.f8124e = C8604zz.f62154g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f8130k);
        ArrayList arrayList = this.f8122c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC13114sl2 abstractC13114sl2 = (AbstractC13114sl2) arrayList.get(i);
            sb.append("\t");
            sb.append(abstractC13114sl2.toString());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }
}
