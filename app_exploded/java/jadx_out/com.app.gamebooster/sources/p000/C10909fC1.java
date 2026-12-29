package p000;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: fC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C10909fC1 implements InterfaceC10746eC1 {

    /* renamed from: x */
    public static final Yv2 f44792x;

    /* renamed from: a */
    public int f44793a;

    /* renamed from: b */
    public String f44794b;

    /* renamed from: c */
    public int f44795c;

    /* renamed from: d */
    public S92 f44796d;

    /* renamed from: e */
    public boolean f44797e;

    /* renamed from: g */
    public ArrayList f44799g;

    /* renamed from: h */
    public C10909fC1 f44800h;

    /* renamed from: i */
    public AbstractC9783Uy1 f44801i;

    /* renamed from: j */
    public boolean f44802j;

    /* renamed from: l */
    public C10909fC1 f44804l;

    /* renamed from: m */
    public ArrayList f44805m;

    /* renamed from: n */
    public int f44806n;

    /* renamed from: o */
    public int f44807o;

    /* renamed from: p */
    public int f44808p;

    /* renamed from: q */
    public int f44809q;

    /* renamed from: s */
    public final float[] f44811s;

    /* renamed from: u */
    public final YogaNodeJNIBase f44813u;

    /* renamed from: v */
    public Integer f44814v;

    /* renamed from: w */
    public Integer f44815w;

    /* renamed from: f */
    public boolean f44798f = true;

    /* renamed from: k */
    public int f44803k = 0;

    /* renamed from: t */
    public final boolean[] f44812t = new boolean[9];

    /* renamed from: r */
    public final OX1 f44810r = new OX1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    static {
        Object value = AbstractC10259bD1.f21713a.getValue();
        AbstractC10379bz0.m10864p(value, "getValue(...)");
        f44792x = (Yv2) value;
        YM0[] ym0Arr = YM0.f18507a;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.Lazy] */
    public C10909fC1() {
        float[] fArr = new float[9];
        this.f44811s = fArr;
        if (mo7869e()) {
            this.f44813u = null;
            return;
        }
        YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) ((C0664Jx) AbstractC10699dw2.f43715a.getValue()).mo3940b();
        if (yogaNodeJNIBase == null) {
            Yv2 yv2 = f44792x;
            yogaNodeJNIBase = new C10536cw2(YogaNative.jni_YGNodeNewWithConfigJNI(yv2.f18914a));
            yogaNodeJNIBase.f26894b = yv2;
        }
        this.f44813u = yogaNodeJNIBase;
        Arrays.fill(fArr, Float.NaN);
    }

    /* renamed from: A */
    public final void m29378A(boolean z) {
        R81.m6235l(this.f44800h == null, "Must remove from no opt parent first");
        R81.m6235l(this.f44804l == null, "Must remove from native parent first");
        ArrayList arrayList = this.f44805m;
        R81.m6235l((arrayList == null ? 0 : arrayList.size()) == 0, "Must remove all native children first");
        this.f44802j = z;
    }

    /* renamed from: B */
    public final void m29379B(int i) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(i));
    }

    /* renamed from: C */
    public final void m29380C(float f, int i) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(AbstractC13186t92.m34583a(i)), f);
    }

    /* renamed from: D */
    public final void m29381D(InterfaceC10209aw2 interfaceC10209aw2) {
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        yogaNodeJNIBase.f26896d = interfaceC10209aw2;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(yogaNodeJNIBase.f26898f, true);
    }

    /* renamed from: E */
    public final void m29382E(int i) {
        if (m29389n() != Z51.f18989a) {
            for (C10909fC1 c10909fC1 = this.f44800h; c10909fC1 != null; c10909fC1 = c10909fC1.f44800h) {
                c10909fC1.f44803k += i;
                if (c10909fC1.m29389n() == Z51.f18989a) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29383F() {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = 8
            if (r0 > r1) goto Lb8
            OX1 r2 = r6.f44810r
            com.facebook.yoga.YogaNodeJNIBase r3 = r6.f44813u
            float[] r4 = r6.f44811s
            if (r0 == 0) goto L64
            r5 = 2
            if (r0 == r5) goto L64
            r5 = 4
            if (r0 == r5) goto L64
            r5 = 5
            if (r0 != r5) goto L17
            goto L64
        L17:
            r5 = 1
            if (r0 == r5) goto L39
            r5 = 3
            if (r0 != r5) goto L1e
            goto L39
        L1e:
            r1 = r4[r0]
            boolean r1 = p000.AbstractC10351bp2.m10731c(r1)
            if (r1 == 0) goto L8f
            int r1 = p000.AbstractC13186t92.m34583a(r0)
            float[] r2 = r2.f10932b
            r2 = r2[r0]
            long r3 = r3.f26898f
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetPaddingJNI(r3, r1, r2)
            goto Lb4
        L39:
            r5 = r4[r0]
            boolean r5 = p000.AbstractC10351bp2.m10731c(r5)
            if (r5 == 0) goto L8f
            r5 = 7
            r5 = r4[r5]
            boolean r5 = p000.AbstractC10351bp2.m10731c(r5)
            if (r5 == 0) goto L8f
            r1 = r4[r1]
            boolean r1 = p000.AbstractC10351bp2.m10731c(r1)
            if (r1 == 0) goto L8f
            int r1 = p000.AbstractC13186t92.m34583a(r0)
            float[] r2 = r2.f10932b
            r2 = r2[r0]
            long r3 = r3.f26898f
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetPaddingJNI(r3, r1, r2)
            goto Lb4
        L64:
            r5 = r4[r0]
            boolean r5 = p000.AbstractC10351bp2.m10731c(r5)
            if (r5 == 0) goto L8f
            r5 = 6
            r5 = r4[r5]
            boolean r5 = p000.AbstractC10351bp2.m10731c(r5)
            if (r5 == 0) goto L8f
            r1 = r4[r1]
            boolean r1 = p000.AbstractC10351bp2.m10731c(r1)
            if (r1 == 0) goto L8f
            int r1 = p000.AbstractC13186t92.m34583a(r0)
            float[] r2 = r2.f10932b
            r2 = r2[r0]
            long r3 = r3.f26898f
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetPaddingJNI(r3, r1, r2)
            goto Lb4
        L8f:
            boolean[] r1 = r6.f44812t
            boolean r1 = r1[r0]
            if (r1 == 0) goto La5
            int r1 = p000.AbstractC13186t92.m34583a(r0)
            r2 = r4[r0]
            long r3 = r3.f26898f
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(r3, r1, r2)
            goto Lb4
        La5:
            int r1 = p000.AbstractC13186t92.m34583a(r0)
            r2 = r4[r0]
            long r3 = r3.f26898f
            int r1 = p000.AbstractC0804Lz.m4582A(r1)
            com.facebook.yoga.YogaNative.jni_YGNodeStyleSetPaddingJNI(r3, r1, r2)
        Lb4:
            int r0 = r0 + 1
            goto L1
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10909fC1.m29383F():void");
    }

    /* renamed from: G */
    public final void m29384G(C11398iC1 c11398iC1) {
        Object[] objArr;
        HashMap hashMap = Yn2.f18820a;
        Wn2 m8682d = Yn2.m8682d(getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = c11398iC1.m30256d().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            String key = next.getKey();
            Object value = next.getValue();
            AbstractC10379bz0.m10865q(key, "name");
            AbstractC11979lo2 abstractC11979lo2 = (AbstractC11979lo2) m8682d.f17191a.get(key);
            if (abstractC11979lo2 != null) {
                String str = abstractC11979lo2.f51849a;
                Integer num = abstractC11979lo2.f51852d;
                if (num == null) {
                    try {
                        objArr = (Object[]) AbstractC11979lo2.f51847g.get();
                        S92 s92 = this.f44796d;
                        R81.m6236m(s92);
                        objArr[0] = abstractC11979lo2.mo29842a(s92, value);
                    } catch (Throwable th) {
                        AbstractC13498v50.m35060f(ViewManager.class, "Error while updating prop " + str, th);
                        StringBuilder m4597n = AbstractC0804Lz.m4597n("Error while updating property '", str, "' in shadow node of type: ");
                        String str2 = this.f44794b;
                        R81.m6236m(str2);
                        m4597n.append(str2);
                        throw new JSApplicationIllegalArgumentException(m4597n.toString(), th);
                    }
                } else {
                    Object[] objArr2 = (Object[]) AbstractC11979lo2.f51848h.get();
                    objArr2[0] = num;
                    S92 s922 = this.f44796d;
                    R81.m6236m(s922);
                    objArr2[1] = abstractC11979lo2.mo29842a(s922, value);
                    objArr = objArr2;
                }
                abstractC11979lo2.f51851c.invoke(this, objArr);
                Arrays.fill(objArr, (Object) null);
            }
        }
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: a */
    public void mo115a(S92 s92) {
        this.f44796d = s92;
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: b */
    public void mo116b(Object obj) {
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: c */
    public void mo117c(float f, int i) {
        this.f44811s[i] = f;
        this.f44812t[i] = false;
        m29383F();
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: d */
    public ArrayList mo1841d() {
        if (this instanceof AC1) {
            return null;
        }
        return this.f44799g;
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: e */
    public boolean mo7869e() {
        return this instanceof C14168zB1;
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: f */
    public void mo1842f(O61 o61) {
    }

    @Override // p000.InterfaceC10746eC1
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo4762h(C10909fC1 c10909fC1, int i) {
        if (this.f44799g == null) {
            this.f44799g = new ArrayList(4);
        }
        this.f44799g.add(i, c10909fC1);
        c10909fC1.f44800h = this;
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (yogaNodeJNIBase != null && !mo119s()) {
            YogaNodeJNIBase yogaNodeJNIBase2 = c10909fC1.f44813u;
            if (yogaNodeJNIBase2 == null) {
                throw new RuntimeException("Cannot add a child that doesn't have a YogaNode to a parent without a measure function! (Trying to add a '" + c10909fC1.toString() + "' to a '" + toString() + "')");
            }
            if (yogaNodeJNIBase2.f26893a != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (yogaNodeJNIBase.f26895c == null) {
                yogaNodeJNIBase.f26895c = new ArrayList(4);
            }
            yogaNodeJNIBase.f26895c.add(i, yogaNodeJNIBase2);
            yogaNodeJNIBase2.f26893a = yogaNodeJNIBase;
            YogaNative.jni_YGNodeInsertChildJNI(yogaNodeJNIBase.f26898f, yogaNodeJNIBase2.f26898f, i);
        }
        mo1843t();
        int m29392q = c10909fC1.m29392q();
        this.f44803k += m29392q;
        m29382E(m29392q);
    }

    /* renamed from: j */
    public final void m29385j(float f, float f2) {
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        yogaNodeJNIBase.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(yogaNodeJNIBase);
        for (int i = 0; i < arrayList.size(); i++) {
            ArrayList arrayList2 = ((YogaNodeJNIBase) arrayList.get(i)).f26895c;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    YogaNodeJNIBase yogaNodeJNIBase2 = (YogaNodeJNIBase) it.next();
                    yogaNodeJNIBase2.getClass();
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].f26898f;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(yogaNodeJNIBase.f26898f, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    /* renamed from: k */
    public final void m29386k() {
        if (!mo7869e()) {
            YogaNative.jni_YGNodeMarkDirtyJNI(this.f44813u.f26898f);
            return;
        }
        C10909fC1 c10909fC1 = this.f44800h;
        if (c10909fC1 != null) {
            c10909fC1.m29386k();
        }
    }

    /* renamed from: l */
    public final C10909fC1 m29387l(int i) {
        ArrayList arrayList = this.f44799g;
        if (arrayList != null) {
            return (C10909fC1) arrayList.get(i);
        }
        throw new ArrayIndexOutOfBoundsException(GD0.m2526h(i, "Index ", " out of bounds: node has no children"));
    }

    /* renamed from: m */
    public final int m29388m() {
        ArrayList arrayList = this.f44799g;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* renamed from: n */
    public final Z51 m29389n() {
        return (mo7869e() || this.f44802j) ? Z51.f18991c : this instanceof EC1 ? Z51.f18990b : Z51.f18989a;
    }

    /* renamed from: o */
    public final int m29390o(C10909fC1 c10909fC1) {
        int i = 0;
        for (int i2 = 0; i2 < m29388m(); i2++) {
            C10909fC1 m29387l = m29387l(i2);
            if (c10909fC1 == m29387l) {
                return i;
            }
            i += m29387l.m29392q();
        }
        throw new RuntimeException("Child " + c10909fC1.f44793a + " was not a child of " + this.f44793a);
    }

    /* renamed from: p */
    public final float m29391p(int i) {
        return this.f44813u.m16294c(AbstractC13186t92.m34583a(i));
    }

    /* renamed from: q */
    public final int m29392q() {
        Z51 m29389n = m29389n();
        if (m29389n == Z51.f18991c) {
            return this.f44803k;
        }
        if (m29389n == Z51.f18990b) {
            return this.f44803k + 1;
        }
        return 1;
    }

    /* renamed from: r */
    public final boolean m29393r() {
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        return yogaNodeJNIBase != null && yogaNodeJNIBase.m16298g();
    }

    /* renamed from: s */
    public boolean mo119s() {
        return this.f44813u.f26896d != null;
    }

    /* renamed from: t */
    public void mo1843t() {
        if (this.f44798f) {
            return;
        }
        this.f44798f = true;
        C10909fC1 c10909fC1 = this.f44800h;
        if (c10909fC1 != null) {
            c10909fC1.mo1843t();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        sb.append(this.f44794b);
        sb.append(" ");
        return AbstractC0804Lz.m4590g(this.f44793a, C5126m4.j.f36039e, sb);
    }

    /* renamed from: u */
    public void mo120u(C10820ei2 c10820ei2) {
    }

    /* renamed from: v */
    public final C10909fC1 m29394v(int i) {
        ArrayList arrayList = this.f44799g;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException(GD0.m2526h(i, "Index ", " out of bounds: node has no children"));
        }
        C10909fC1 c10909fC1 = (C10909fC1) arrayList.remove(i);
        c10909fC1.f44800h = null;
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        if (yogaNodeJNIBase != null && !mo119s()) {
            yogaNodeJNIBase.m16300i(i);
        }
        mo1843t();
        int m29392q = c10909fC1.m29392q();
        this.f44803k -= m29392q;
        m29382E(-m29392q);
        return c10909fC1;
    }

    /* renamed from: w */
    public final void m29395w(int i) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(i));
    }

    /* renamed from: x */
    public final void m29396x(int i) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(i));
    }

    /* renamed from: y */
    public final void m29397y(int i) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(i));
    }

    /* renamed from: z */
    public final void m29398z(int i) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f44813u.f26898f, AbstractC0804Lz.m4582A(i));
    }
}
