package p000;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import org.apache.commons.net.telnet.TelnetCommand;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Ut1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9773Ut1 extends AbstractC9420Of0 {

    /* renamed from: L */
    public static final C9773Ut1 f15788L;

    /* renamed from: M */
    public static final C13196tD0 f15789M = new C13196tD0(8);

    /* renamed from: A */
    public int f15790A;

    /* renamed from: B */
    public List f15791B;

    /* renamed from: C */
    public List f15792C;

    /* renamed from: D */
    public int f15793D;

    /* renamed from: E */
    public List f15794E;

    /* renamed from: F */
    public C9127Iu1 f15795F;

    /* renamed from: G */
    public List f15796G;

    /* renamed from: H */
    public C9505Pu1 f15797H;

    /* renamed from: I */
    public List f15798I;

    /* renamed from: J */
    public byte f15799J;

    /* renamed from: K */
    public int f15800K;

    /* renamed from: b */
    public final AbstractC8331vs f15801b;

    /* renamed from: c */
    public int f15802c;

    /* renamed from: d */
    public int f15803d;

    /* renamed from: e */
    public int f15804e;

    /* renamed from: f */
    public int f15805f;

    /* renamed from: g */
    public List f15806g;

    /* renamed from: h */
    public List f15807h;

    /* renamed from: i */
    public List f15808i;

    /* renamed from: j */
    public int f15809j;

    /* renamed from: k */
    public List f15810k;

    /* renamed from: l */
    public int f15811l;

    /* renamed from: m */
    public List f15812m;

    /* renamed from: n */
    public List f15813n;

    /* renamed from: o */
    public int f15814o;

    /* renamed from: p */
    public List f15815p;

    /* renamed from: q */
    public List f15816q;

    /* renamed from: r */
    public List f15817r;

    /* renamed from: s */
    public List f15818s;

    /* renamed from: t */
    public List f15819t;

    /* renamed from: u */
    public List f15820u;

    /* renamed from: v */
    public int f15821v;

    /* renamed from: w */
    public int f15822w;

    /* renamed from: x */
    public C8803Cu1 f15823x;

    /* renamed from: y */
    public int f15824y;

    /* renamed from: z */
    public List f15825z;

    static {
        C9773Ut1 c9773Ut1 = new C9773Ut1();
        f15788L = c9773Ut1;
        c9773Ut1.m7446n();
    }

    public C9773Ut1(C9665St1 c9665St1) {
        super(c9665St1);
        this.f15809j = -1;
        this.f15811l = -1;
        this.f15814o = -1;
        this.f15821v = -1;
        this.f15790A = -1;
        this.f15793D = -1;
        this.f15799J = (byte) -1;
        this.f15800K = -1;
        this.f15801b = c9665St1.f6518a;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: a */
    public final int mo369a() {
        int i = this.f15800K;
        if (i != -1) {
            return i;
        }
        int m9315f = (this.f15802c & 1) == 1 ? C1774aj.m9315f(1, this.f15803d) : 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f15808i.size(); i3++) {
            i2 += C1774aj.m9316g(((Integer) this.f15808i.get(i3)).intValue());
        }
        int i4 = m9315f + i2;
        if (!this.f15808i.isEmpty()) {
            i4 = i4 + 1 + C1774aj.m9316g(i2);
        }
        this.f15809j = i2;
        if ((this.f15802c & 2) == 2) {
            i4 += C1774aj.m9315f(3, this.f15804e);
        }
        if ((this.f15802c & 4) == 4) {
            i4 += C1774aj.m9315f(4, this.f15805f);
        }
        for (int i5 = 0; i5 < this.f15806g.size(); i5++) {
            i4 += C1774aj.m9317h(5, (AbstractC0200D1) this.f15806g.get(i5));
        }
        for (int i6 = 0; i6 < this.f15807h.size(); i6++) {
            i4 += C1774aj.m9317h(6, (AbstractC0200D1) this.f15807h.get(i6));
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f15810k.size(); i8++) {
            i7 += C1774aj.m9316g(((Integer) this.f15810k.get(i8)).intValue());
        }
        int i9 = i4 + i7;
        if (!this.f15810k.isEmpty()) {
            i9 = i9 + 1 + C1774aj.m9316g(i7);
        }
        this.f15811l = i7;
        for (int i10 = 0; i10 < this.f15815p.size(); i10++) {
            i9 += C1774aj.m9317h(8, (AbstractC0200D1) this.f15815p.get(i10));
        }
        for (int i11 = 0; i11 < this.f15816q.size(); i11++) {
            i9 += C1774aj.m9317h(9, (AbstractC0200D1) this.f15816q.get(i11));
        }
        for (int i12 = 0; i12 < this.f15817r.size(); i12++) {
            i9 += C1774aj.m9317h(10, (AbstractC0200D1) this.f15817r.get(i12));
        }
        for (int i13 = 0; i13 < this.f15818s.size(); i13++) {
            i9 += C1774aj.m9317h(11, (AbstractC0200D1) this.f15818s.get(i13));
        }
        for (int i14 = 0; i14 < this.f15819t.size(); i14++) {
            i9 += C1774aj.m9317h(13, (AbstractC0200D1) this.f15819t.get(i14));
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.f15820u.size(); i16++) {
            i15 += C1774aj.m9316g(((Integer) this.f15820u.get(i16)).intValue());
        }
        int i17 = i9 + i15;
        if (!this.f15820u.isEmpty()) {
            i17 = i17 + 2 + C1774aj.m9316g(i15);
        }
        this.f15821v = i15;
        if ((this.f15802c & 8) == 8) {
            i17 += C1774aj.m9315f(17, this.f15822w);
        }
        if ((this.f15802c & 16) == 16) {
            i17 += C1774aj.m9317h(18, this.f15823x);
        }
        if ((this.f15802c & 32) == 32) {
            i17 += C1774aj.m9315f(19, this.f15824y);
        }
        for (int i18 = 0; i18 < this.f15812m.size(); i18++) {
            i17 += C1774aj.m9317h(20, (AbstractC0200D1) this.f15812m.get(i18));
        }
        int i19 = 0;
        for (int i20 = 0; i20 < this.f15813n.size(); i20++) {
            i19 += C1774aj.m9316g(((Integer) this.f15813n.get(i20)).intValue());
        }
        int i21 = i17 + i19;
        if (!this.f15813n.isEmpty()) {
            i21 = i21 + 2 + C1774aj.m9316g(i19);
        }
        this.f15814o = i19;
        int i22 = 0;
        for (int i23 = 0; i23 < this.f15825z.size(); i23++) {
            i22 += C1774aj.m9316g(((Integer) this.f15825z.get(i23)).intValue());
        }
        int i24 = i21 + i22;
        if (!this.f15825z.isEmpty()) {
            i24 = i24 + 2 + C1774aj.m9316g(i22);
        }
        this.f15790A = i22;
        for (int i25 = 0; i25 < this.f15791B.size(); i25++) {
            i24 += C1774aj.m9317h(23, (AbstractC0200D1) this.f15791B.get(i25));
        }
        int i26 = 0;
        for (int i27 = 0; i27 < this.f15792C.size(); i27++) {
            i26 += C1774aj.m9316g(((Integer) this.f15792C.get(i27)).intValue());
        }
        int i28 = i24 + i26;
        if (!this.f15792C.isEmpty()) {
            i28 = i28 + 2 + C1774aj.m9316g(i26);
        }
        this.f15793D = i26;
        for (int i29 = 0; i29 < this.f15794E.size(); i29++) {
            i28 += C1774aj.m9317h(25, (AbstractC0200D1) this.f15794E.get(i29));
        }
        if ((this.f15802c & 64) == 64) {
            i28 += C1774aj.m9317h(30, this.f15795F);
        }
        int i30 = 0;
        for (int i31 = 0; i31 < this.f15796G.size(); i31++) {
            i30 += C1774aj.m9316g(((Integer) this.f15796G.get(i31)).intValue());
        }
        int size = (this.f15796G.size() * 2) + i28 + i30;
        if ((this.f15802c & 128) == 128) {
            size += C1774aj.m9317h(32, this.f15797H);
        }
        for (int i32 = 0; i32 < this.f15798I.size(); i32++) {
            size += C1774aj.m9317h(33, (AbstractC0200D1) this.f15798I.get(i32));
        }
        int size2 = this.f15801b.size() + m5307h() + size;
        this.f15800K = size2;
        return size2;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: b */
    public final AbstractC9096If0 mo370b() {
        return C9665St1.m6801f();
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: c */
    public final AbstractC9096If0 mo371c() {
        C9665St1 m6801f = C9665St1.m6801f();
        m6801f.m6803g(this);
        return m6801f;
    }

    @Override // p000.AbstractC0200D1
    /* renamed from: d */
    public final void mo372d(C1774aj c1774aj) {
        mo369a();
        C11197gz2 c11197gz2 = new C11197gz2(this);
        if ((this.f15802c & 1) == 1) {
            c1774aj.m9323A(1, this.f15803d);
        }
        if (this.f15808i.size() > 0) {
            c1774aj.m9332J(18);
            c1774aj.m9332J(this.f15809j);
        }
        for (int i = 0; i < this.f15808i.size(); i++) {
            c1774aj.m9324B(((Integer) this.f15808i.get(i)).intValue());
        }
        if ((this.f15802c & 2) == 2) {
            c1774aj.m9323A(3, this.f15804e);
        }
        if ((this.f15802c & 4) == 4) {
            c1774aj.m9323A(4, this.f15805f);
        }
        for (int i2 = 0; i2 < this.f15806g.size(); i2++) {
            c1774aj.m9325C(5, (AbstractC0200D1) this.f15806g.get(i2));
        }
        for (int i3 = 0; i3 < this.f15807h.size(); i3++) {
            c1774aj.m9325C(6, (AbstractC0200D1) this.f15807h.get(i3));
        }
        if (this.f15810k.size() > 0) {
            c1774aj.m9332J(58);
            c1774aj.m9332J(this.f15811l);
        }
        for (int i4 = 0; i4 < this.f15810k.size(); i4++) {
            c1774aj.m9324B(((Integer) this.f15810k.get(i4)).intValue());
        }
        for (int i5 = 0; i5 < this.f15815p.size(); i5++) {
            c1774aj.m9325C(8, (AbstractC0200D1) this.f15815p.get(i5));
        }
        for (int i6 = 0; i6 < this.f15816q.size(); i6++) {
            c1774aj.m9325C(9, (AbstractC0200D1) this.f15816q.get(i6));
        }
        for (int i7 = 0; i7 < this.f15817r.size(); i7++) {
            c1774aj.m9325C(10, (AbstractC0200D1) this.f15817r.get(i7));
        }
        for (int i8 = 0; i8 < this.f15818s.size(); i8++) {
            c1774aj.m9325C(11, (AbstractC0200D1) this.f15818s.get(i8));
        }
        for (int i9 = 0; i9 < this.f15819t.size(); i9++) {
            c1774aj.m9325C(13, (AbstractC0200D1) this.f15819t.get(i9));
        }
        if (this.f15820u.size() > 0) {
            c1774aj.m9332J(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
            c1774aj.m9332J(this.f15821v);
        }
        for (int i10 = 0; i10 < this.f15820u.size(); i10++) {
            c1774aj.m9324B(((Integer) this.f15820u.get(i10)).intValue());
        }
        if ((this.f15802c & 8) == 8) {
            c1774aj.m9323A(17, this.f15822w);
        }
        if ((this.f15802c & 16) == 16) {
            c1774aj.m9325C(18, this.f15823x);
        }
        if ((this.f15802c & 32) == 32) {
            c1774aj.m9323A(19, this.f15824y);
        }
        for (int i11 = 0; i11 < this.f15812m.size(); i11++) {
            c1774aj.m9325C(20, (AbstractC0200D1) this.f15812m.get(i11));
        }
        if (this.f15813n.size() > 0) {
            c1774aj.m9332J(170);
            c1774aj.m9332J(this.f15814o);
        }
        for (int i12 = 0; i12 < this.f15813n.size(); i12++) {
            c1774aj.m9324B(((Integer) this.f15813n.get(i12)).intValue());
        }
        if (this.f15825z.size() > 0) {
            c1774aj.m9332J(178);
            c1774aj.m9332J(this.f15790A);
        }
        for (int i13 = 0; i13 < this.f15825z.size(); i13++) {
            c1774aj.m9324B(((Integer) this.f15825z.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f15791B.size(); i14++) {
            c1774aj.m9325C(23, (AbstractC0200D1) this.f15791B.get(i14));
        }
        if (this.f15792C.size() > 0) {
            c1774aj.m9332J(194);
            c1774aj.m9332J(this.f15793D);
        }
        for (int i15 = 0; i15 < this.f15792C.size(); i15++) {
            c1774aj.m9324B(((Integer) this.f15792C.get(i15)).intValue());
        }
        for (int i16 = 0; i16 < this.f15794E.size(); i16++) {
            c1774aj.m9325C(25, (AbstractC0200D1) this.f15794E.get(i16));
        }
        if ((this.f15802c & 64) == 64) {
            c1774aj.m9325C(30, this.f15795F);
        }
        for (int i17 = 0; i17 < this.f15796G.size(); i17++) {
            c1774aj.m9323A(31, ((Integer) this.f15796G.get(i17)).intValue());
        }
        if ((this.f15802c & 128) == 128) {
            c1774aj.m9325C(32, this.f15797H);
        }
        for (int i18 = 0; i18 < this.f15798I.size(); i18++) {
            c1774aj.m9325C(33, (AbstractC0200D1) this.f15798I.get(i18));
        }
        c11197gz2.m29972w(19000, c1774aj);
        c1774aj.m9328F(this.f15801b);
    }

    @Override // p000.InterfaceC10057a01
    public final AbstractC0200D1 getDefaultInstanceForType() {
        return f15788L;
    }

    @Override // p000.InterfaceC10057a01
    public final boolean isInitialized() {
        byte b = this.f15799J;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.f15802c & 2) != 2) {
            this.f15799J = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.f15806g.size(); i++) {
            if (!((C9073Hu1) this.f15806g.get(i)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i2 = 0; i2 < this.f15807h.size(); i2++) {
            if (!((C8803Cu1) this.f15807h.get(i2)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i3 = 0; i3 < this.f15812m.size(); i3++) {
            if (!((C8803Cu1) this.f15812m.get(i3)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i4 = 0; i4 < this.f15815p.size(); i4++) {
            if (!((C9935Xt1) this.f15815p.get(i4)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i5 = 0; i5 < this.f15816q.size(); i5++) {
            if (!((C11833ku1) this.f15816q.get(i5)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i6 = 0; i6 < this.f15817r.size(); i6++) {
            if (!((C13140su1) this.f15817r.get(i6)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i7 = 0; i7 < this.f15818s.size(); i7++) {
            if (!((C8911Eu1) this.f15818s.get(i7)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i8 = 0; i8 < this.f15819t.size(); i8++) {
            if (!((C11018fu1) this.f15819t.get(i8)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        if ((this.f15802c & 16) == 16 && !this.f15823x.isInitialized()) {
            this.f15799J = (byte) 0;
            return false;
        }
        for (int i9 = 0; i9 < this.f15791B.size(); i9++) {
            if (!((C8803Cu1) this.f15791B.get(i9)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        for (int i10 = 0; i10 < this.f15794E.size(); i10++) {
            if (!((C9611Rt1) this.f15794E.get(i10)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        if ((this.f15802c & 64) == 64 && !this.f15795F.isInitialized()) {
            this.f15799J = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f15798I.size(); i11++) {
            if (!((C9827Vt1) this.f15798I.get(i11)).isInitialized()) {
                this.f15799J = (byte) 0;
                return false;
            }
        }
        if (m5306g()) {
            this.f15799J = (byte) 1;
            return true;
        }
        this.f15799J = (byte) 0;
        return false;
    }

    /* renamed from: n */
    public final void m7446n() {
        this.f15803d = 6;
        this.f15804e = 0;
        this.f15805f = 0;
        List list = Collections.EMPTY_LIST;
        this.f15806g = list;
        this.f15807h = list;
        this.f15808i = list;
        this.f15810k = list;
        this.f15812m = list;
        this.f15813n = list;
        this.f15815p = list;
        this.f15816q = list;
        this.f15817r = list;
        this.f15818s = list;
        this.f15819t = list;
        this.f15820u = list;
        this.f15822w = 0;
        this.f15823x = C8803Cu1.f2269t;
        this.f15824y = 0;
        this.f15825z = list;
        this.f15791B = list;
        this.f15792C = list;
        this.f15794E = list;
        this.f15795F = C9127Iu1.f6678g;
        this.f15796G = list;
        this.f15797H = C9505Pu1.f12029e;
        this.f15798I = list;
    }

    public C9773Ut1() {
        this.f15809j = -1;
        this.f15811l = -1;
        this.f15814o = -1;
        this.f15821v = -1;
        this.f15790A = -1;
        this.f15793D = -1;
        this.f15799J = (byte) -1;
        this.f15800K = -1;
        this.f15801b = AbstractC8331vs.f59375a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public C9773Ut1(C6534ez c6534ez, X40 x40) {
        char c;
        char c2;
        this.f15809j = -1;
        this.f15811l = -1;
        this.f15814o = -1;
        this.f15821v = -1;
        this.f15790A = -1;
        this.f15793D = -1;
        this.f15799J = (byte) -1;
        this.f15800K = -1;
        m7446n();
        C8200ts m35227m = AbstractC8331vs.m35227m();
        boolean z = true;
        C1774aj m9322u = C1774aj.m9322u(m35227m, 1);
        boolean z2 = false;
        char c3 = 0;
        while (true) {
            boolean z3 = z;
            if (!z2) {
                try {
                    int m29267n = c6534ez.m29267n();
                    C9557Qt1 c9557Qt1 = null;
                    switch (m29267n) {
                        case 0:
                            z2 = z3;
                            z = z3;
                            c3 = c3;
                        case 8:
                            this.f15802c |= 1;
                            this.f15803d = c6534ez.m29259f();
                            z = z3;
                            c3 = c3;
                        case 16:
                            int i = (c3 == true ? 1 : 0) & 32;
                            c3 = c3;
                            if (i != 32) {
                                this.f15808i = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | ' ';
                            }
                            this.f15808i.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case 18:
                            int m29257d = c6534ez.m29257d(c6534ez.m29264k());
                            int i2 = (c3 == true ? 1 : 0) & 32;
                            c3 = c3;
                            if (i2 != 32) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15808i = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | ' ';
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15808i.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d);
                            z = z3;
                            c3 = c3;
                        case 24:
                            this.f15802c |= 2;
                            this.f15804e = c6534ez.m29259f();
                            z = z3;
                            c3 = c3;
                        case 32:
                            this.f15802c |= 4;
                            this.f15805f = c6534ez.m29259f();
                            z = z3;
                            c3 = c3;
                        case 42:
                            int i3 = (c3 == true ? 1 : 0) & 8;
                            c3 = c3;
                            if (i3 != 8) {
                                this.f15806g = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | '\b';
                            }
                            this.f15806g.add(c6534ez.m29260g(C9073Hu1.f6068n, x40));
                            z = z3;
                            c3 = c3;
                        case 50:
                            int i4 = (c3 == true ? 1 : 0) & 16;
                            c3 = c3;
                            if (i4 != 16) {
                                this.f15807h = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 16;
                            }
                            this.f15807h.add(c6534ez.m29260g(C8803Cu1.f2270u, x40));
                            z = z3;
                            c3 = c3;
                        case AD_VISIBILITY_VALUE:
                            int i5 = (c3 == true ? 1 : 0) & 64;
                            c3 = c3;
                            if (i5 != 64) {
                                this.f15810k = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | '@';
                            }
                            this.f15810k.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE:
                            int m29257d2 = c6534ez.m29257d(c6534ez.m29264k());
                            int i6 = (c3 == true ? 1 : 0) & 64;
                            c3 = c3;
                            if (i6 != 64) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15810k = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | '@';
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15810k.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d2);
                            z = z3;
                            c3 = c3;
                        case BLACK_SCREEN_IS_DETECTED_VALUE:
                            int i7 = (c3 == true ? 1 : 0) & 512;
                            c3 = c3;
                            if (i7 != 512) {
                                this.f15815p = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 512;
                            }
                            this.f15815p.add(c6534ez.m29260g(C9935Xt1.f18063l, x40));
                            z = z3;
                            c3 = c3;
                        case CREATIVE_TRIGGERED_REDIRECT_VALUE:
                            int i8 = (c3 == true ? 1 : 0) & 1024;
                            c3 = c3;
                            if (i8 != 1024) {
                                this.f15816q = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 1024;
                            }
                            this.f15816q.add(c6534ez.m29260g(C11833ku1.f51206z, x40));
                            z = z3;
                            c3 = c3;
                        case EMBEDDED_BROWSER_STORE_PRESENTED_VALUE:
                            int i9 = (c3 == true ? 1 : 0) & 2048;
                            c3 = c3;
                            if (i9 != 2048) {
                                this.f15817r = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 2048;
                            }
                            this.f15817r.add(c6534ez.m29260g(C13140su1.f57332D, x40));
                            z = z3;
                            c3 = c3;
                        case AD_UNCLOSED_INIT_GAP_DURATION_MS_VALUE:
                            int i10 = (c3 == true ? 1 : 0) & 4096;
                            c3 = c3;
                            if (i10 != 4096) {
                                this.f15818s = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 4096;
                            }
                            this.f15818s.add(c6534ez.m29260g(C8911Eu1.f3797q, x40));
                            z = z3;
                            c3 = c3;
                        case INVALID_REQUEST_BUILDER_ERROR_VALUE:
                            int i11 = (c3 == true ? 1 : 0) & 8192;
                            c3 = c3;
                            if (i11 != 8192) {
                                this.f15819t = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 8192;
                            }
                            this.f15819t.add(c6534ez.m29260g(C11018fu1.f45270i, x40));
                            z = z3;
                            c3 = c3;
                        case 128:
                            int i12 = (c3 == true ? 1 : 0) & 16384;
                            c3 = c3;
                            if (i12 != 16384) {
                                this.f15820u = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 16384;
                            }
                            this.f15820u.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                            int m29257d3 = c6534ez.m29257d(c6534ez.m29264k());
                            int i13 = (c3 == true ? 1 : 0) & 16384;
                            c3 = c3;
                            if (i13 != 16384) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15820u = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | 16384;
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15820u.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d3);
                            z = z3;
                            c3 = c3;
                        case PRIVACY_URL_ERROR_VALUE:
                            this.f15802c |= 8;
                            this.f15822w = c6534ez.m29259f();
                            z = z3;
                            c3 = c3;
                        case 146:
                            C8749Bu1 mo371c = (this.f15802c & 16) == 16 ? this.f15823x.mo371c() : null;
                            C8803Cu1 c8803Cu1 = (C8803Cu1) c6534ez.m29260g(C8803Cu1.f2270u, x40);
                            this.f15823x = c8803Cu1;
                            if (mo371c != null) {
                                mo371c.m924g(c8803Cu1);
                                this.f15823x = mo371c.m923e();
                            }
                            this.f15802c |= 16;
                            z = z3;
                            c3 = c3;
                        case 152:
                            this.f15802c |= 32;
                            this.f15824y = c6534ez.m29259f();
                            z = z3;
                            c3 = c3;
                        case 162:
                            int i14 = (c3 == true ? 1 : 0) & 128;
                            c3 = c3;
                            if (i14 != 128) {
                                this.f15812m = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 128;
                            }
                            this.f15812m.add(c6534ez.m29260g(C8803Cu1.f2270u, x40));
                            z = z3;
                            c3 = c3;
                        case 168:
                            int i15 = (c3 == true ? 1 : 0) & 256;
                            c3 = c3;
                            if (i15 != 256) {
                                this.f15813n = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | 256;
                            }
                            this.f15813n.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case 170:
                            int m29257d4 = c6534ez.m29257d(c6534ez.m29264k());
                            int i16 = (c3 == true ? 1 : 0) & 256;
                            c3 = c3;
                            if (i16 != 256) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15813n = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | 256;
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15813n.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d4);
                            z = z3;
                            c3 = c3;
                        case 176:
                            int i17 = (c3 == true ? 1 : 0) & 262144;
                            c3 = c3;
                            if (i17 != 262144) {
                                this.f15825z = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                            }
                            this.f15825z.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case 178:
                            int m29257d5 = c6534ez.m29257d(c6534ez.m29264k());
                            int i18 = (c3 == true ? 1 : 0) & 262144;
                            c3 = c3;
                            if (i18 != 262144) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15825z = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15825z.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d5);
                            z = z3;
                            c3 = c3;
                        case 186:
                            int i19 = (c3 == true ? 1 : 0) & 524288;
                            c3 = c3;
                            if (i19 != 524288) {
                                this.f15791B = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                            }
                            this.f15791B.add(c6534ez.m29260g(C8803Cu1.f2270u, x40));
                            z = z3;
                            c3 = c3;
                        case 192:
                            int i20 = (c3 == true ? 1 : 0) & 1048576;
                            c3 = c3;
                            if (i20 != 1048576) {
                                this.f15792C = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                            }
                            this.f15792C.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case 194:
                            int m29257d6 = c6534ez.m29257d(c6534ez.m29264k());
                            int i21 = (c3 == true ? 1 : 0) & 1048576;
                            c3 = c3;
                            if (i21 != 1048576) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15792C = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15792C.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d6);
                            z = z3;
                            c3 = c3;
                        case 202:
                            int i22 = (c3 == true ? 1 : 0) & 2097152;
                            c3 = c3;
                            if (i22 != 2097152) {
                                this.f15794E = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                            }
                            this.f15794E.add(c6534ez.m29260g(C9611Rt1.f13426h, x40));
                            z = z3;
                            c3 = c3;
                        case 242:
                            if ((this.f15802c & 64) == 64) {
                                C9127Iu1 c9127Iu1 = this.f15795F;
                                c9127Iu1.getClass();
                                c9557Qt1 = C9127Iu1.m3695g(c9127Iu1);
                            }
                            C9557Qt1 c9557Qt12 = c9557Qt1;
                            C9127Iu1 c9127Iu12 = (C9127Iu1) c6534ez.m29260g(C9127Iu1.f6679h, x40);
                            this.f15795F = c9127Iu12;
                            if (c9557Qt12 != null) {
                                c9557Qt12.m6111h(c9127Iu12);
                                this.f15795F = c9557Qt12.m6109e();
                            }
                            this.f15802c |= 64;
                            z = z3;
                            c3 = c3;
                        case TelnetCommand.f54356EL /* 248 */:
                            int i23 = (c3 == true ? 1 : 0) & 8388608;
                            c3 = c3;
                            if (i23 != 8388608) {
                                this.f15796G = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                            }
                            this.f15796G.add(Integer.valueOf(c6534ez.m29259f()));
                            z = z3;
                            c3 = c3;
                        case 250:
                            int m29257d7 = c6534ez.m29257d(c6534ez.m29264k());
                            int i24 = (c3 == true ? 1 : 0) & 8388608;
                            c3 = c3;
                            if (i24 != 8388608) {
                                c3 = c3;
                                if (c6534ez.m29255b() > 0) {
                                    this.f15796G = new ArrayList();
                                    c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                                }
                            }
                            while (c6534ez.m29255b() > 0) {
                                this.f15796G.add(Integer.valueOf(c6534ez.m29259f()));
                            }
                            c6534ez.m29256c(m29257d7);
                            z = z3;
                            c3 = c3;
                        case 258:
                            C9989Yt1 m5755g = (this.f15802c & 128) == 128 ? this.f15797H.m5755g() : null;
                            C9505Pu1 c9505Pu1 = (C9505Pu1) c6534ez.m29260g(C9505Pu1.f12030f, x40);
                            this.f15797H = c9505Pu1;
                            if (m5755g != null) {
                                m5755g.m8717k(c9505Pu1);
                                this.f15797H = m5755g.m8713g();
                            }
                            this.f15802c |= 128;
                            z = z3;
                            c3 = c3;
                        case 266:
                            int i25 = (c3 == true ? 1 : 0) & 33554432;
                            c3 = c3;
                            if (i25 != 33554432) {
                                this.f15798I = new ArrayList();
                                c3 = (c3 == true ? 1 : 0) | IOUtils.DIR_SEPARATOR;
                            }
                            c = 0;
                            try {
                                try {
                                    this.f15798I.add(c6534ez.m29260g(C9827Vt1.f16556h, x40));
                                    z = z3;
                                    c3 = c3;
                                } catch (Throwable th) {
                                    th = th;
                                    c2 = c3;
                                    if ((c2 & ' ') == 32) {
                                        this.f15808i = Collections.unmodifiableList(this.f15808i);
                                    }
                                    if ((c2 & '\b') == 8) {
                                        this.f15806g = Collections.unmodifiableList(this.f15806g);
                                    }
                                    if ((c2 & 16) == 16) {
                                        this.f15807h = Collections.unmodifiableList(this.f15807h);
                                    }
                                    if ((c2 & '@') == 64) {
                                        this.f15810k = Collections.unmodifiableList(this.f15810k);
                                    }
                                    if ((c2 & 512) == 512) {
                                        this.f15815p = Collections.unmodifiableList(this.f15815p);
                                    }
                                    if ((c2 & 1024) == 1024) {
                                        this.f15816q = Collections.unmodifiableList(this.f15816q);
                                    }
                                    if ((c2 & 2048) == 2048) {
                                        this.f15817r = Collections.unmodifiableList(this.f15817r);
                                    }
                                    if ((c2 & 4096) == 4096) {
                                        this.f15818s = Collections.unmodifiableList(this.f15818s);
                                    }
                                    if ((c2 & 8192) == 8192) {
                                        this.f15819t = Collections.unmodifiableList(this.f15819t);
                                    }
                                    if ((c2 & 16384) == 16384) {
                                        this.f15820u = Collections.unmodifiableList(this.f15820u);
                                    }
                                    if ((c2 & 128) == 128) {
                                        this.f15812m = Collections.unmodifiableList(this.f15812m);
                                    }
                                    if ((c2 & 256) == 256) {
                                        this.f15813n = Collections.unmodifiableList(this.f15813n);
                                    }
                                    if ((c2 & IOUtils.DIR_SEPARATOR) == 262144) {
                                        this.f15825z = Collections.unmodifiableList(this.f15825z);
                                    }
                                    if ((c2 & IOUtils.DIR_SEPARATOR) == 524288) {
                                        this.f15791B = Collections.unmodifiableList(this.f15791B);
                                    }
                                    if ((c2 & IOUtils.DIR_SEPARATOR) == 1048576) {
                                        this.f15792C = Collections.unmodifiableList(this.f15792C);
                                    }
                                    if ((c2 & IOUtils.DIR_SEPARATOR) == 2097152) {
                                        this.f15794E = Collections.unmodifiableList(this.f15794E);
                                    }
                                    if ((c2 & IOUtils.DIR_SEPARATOR) == 8388608) {
                                        this.f15796G = Collections.unmodifiableList(this.f15796G);
                                    }
                                    if ((c2 & c) == c) {
                                        this.f15798I = Collections.unmodifiableList(this.f15798I);
                                    }
                                    try {
                                        m9322u.m9336m();
                                    } catch (IOException unused) {
                                    } catch (Throwable th2) {
                                        this.f15801b = m35227m.m34760g();
                                        throw th2;
                                    }
                                    this.f15801b = m35227m.m34760g();
                                    m5310k();
                                    throw th;
                                }
                            } catch (InvalidProtocolBufferException e) {
                                e = e;
                                e.m32058a(this);
                                throw e;
                            } catch (IOException e2) {
                                e = e2;
                                InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e.getMessage());
                                invalidProtocolBufferException.m32058a(this);
                                throw invalidProtocolBufferException;
                            }
                        default:
                            if (m5311l(c6534ez, m9322u, x40, m29267n)) {
                                z = z3;
                                c3 = c3;
                            }
                            z2 = z3;
                            z = z3;
                            c3 = c3;
                    }
                } catch (InvalidProtocolBufferException e3) {
                    e = e3;
                } catch (IOException e4) {
                    e = e4;
                } catch (Throwable th3) {
                    th = th3;
                    c = 0;
                    c2 = c3;
                }
            } else {
                if (((c3 == true ? 1 : 0) & 32) == 32) {
                    this.f15808i = Collections.unmodifiableList(this.f15808i);
                }
                if (((c3 == true ? 1 : 0) & 8) == 8) {
                    this.f15806g = Collections.unmodifiableList(this.f15806g);
                }
                if (((c3 == true ? 1 : 0) & 16) == 16) {
                    this.f15807h = Collections.unmodifiableList(this.f15807h);
                }
                if (((c3 == true ? 1 : 0) & 64) == 64) {
                    this.f15810k = Collections.unmodifiableList(this.f15810k);
                }
                if (((c3 == true ? 1 : 0) & 512) == 512) {
                    this.f15815p = Collections.unmodifiableList(this.f15815p);
                }
                if (((c3 == true ? 1 : 0) & 1024) == 1024) {
                    this.f15816q = Collections.unmodifiableList(this.f15816q);
                }
                if (((c3 == true ? 1 : 0) & 2048) == 2048) {
                    this.f15817r = Collections.unmodifiableList(this.f15817r);
                }
                if (((c3 == true ? 1 : 0) & 4096) == 4096) {
                    this.f15818s = Collections.unmodifiableList(this.f15818s);
                }
                if (((c3 == true ? 1 : 0) & 8192) == 8192) {
                    this.f15819t = Collections.unmodifiableList(this.f15819t);
                }
                if (((c3 == true ? 1 : 0) & 16384) == 16384) {
                    this.f15820u = Collections.unmodifiableList(this.f15820u);
                }
                if (((c3 == true ? 1 : 0) & 128) == 128) {
                    this.f15812m = Collections.unmodifiableList(this.f15812m);
                }
                if (((c3 == true ? 1 : 0) & 256) == 256) {
                    this.f15813n = Collections.unmodifiableList(this.f15813n);
                }
                if (((c3 == true ? 1 : 0) & 262144) == 262144) {
                    this.f15825z = Collections.unmodifiableList(this.f15825z);
                }
                if (((c3 == true ? 1 : 0) & 524288) == 524288) {
                    this.f15791B = Collections.unmodifiableList(this.f15791B);
                }
                if (((c3 == true ? 1 : 0) & 1048576) == 1048576) {
                    this.f15792C = Collections.unmodifiableList(this.f15792C);
                }
                if (((c3 == true ? 1 : 0) & 2097152) == 2097152) {
                    this.f15794E = Collections.unmodifiableList(this.f15794E);
                }
                if (((c3 == true ? 1 : 0) & 8388608) == 8388608) {
                    this.f15796G = Collections.unmodifiableList(this.f15796G);
                }
                if (((c3 == true ? 1 : 0) & 33554432) == 33554432) {
                    this.f15798I = Collections.unmodifiableList(this.f15798I);
                }
                try {
                    m9322u.m9336m();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f15801b = m35227m.m34760g();
                    throw th4;
                }
                this.f15801b = m35227m.m34760g();
                m5310k();
                return;
            }
        }
    }
}
