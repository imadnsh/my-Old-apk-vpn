package p000;

import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: na2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12263na2 {

    /* renamed from: a */
    public final int f53325a;

    /* renamed from: b */
    public final C7835ol f53326b;

    /* renamed from: c */
    public final C1201S f53327c;

    /* renamed from: d */
    public C12263na2 f53328d;

    /* renamed from: e */
    public long f53329e;

    /* renamed from: f */
    public long f53330f;

    /* renamed from: g */
    public long f53331g = Long.MIN_VALUE;

    /* renamed from: h */
    public final /* synthetic */ C12428oa2 f53332h;

    public C12263na2(C12428oa2 c12428oa2, int i, C7835ol c7835ol, C1201S c1201s) {
        this.f53332h = c12428oa2;
        this.f53325a = i;
        this.f53326b = c7835ol;
        this.f53327c = c1201s;
    }

    /* renamed from: a */
    public final void m32762a(long j, long j2, long j3, long j4, float[] fArr) {
        C12714qG1 c12714qG1;
        C12714qG1 c12714qG12;
        long j5 = this.f53332h.f54075f;
        C7835ol c7835ol = this.f53326b;
        AbstractC11715k91 m3492q0 = IK1.m3492q0(c7835ol, 2);
        LayoutNode m3494s0 = IK1.m3494s0(c7835ol);
        if (m3494s0.m9470K()) {
            if (m3494s0.getOuterCoordinator$ui() != m3492q0) {
                long floatToRawIntBits = (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = m3492q0.f44411c;
                AbstractC11715k91 outerCoordinator$ui = m3494s0.getOuterCoordinator$ui();
                outerCoordinator$ui.getClass();
                c12714qG1 = new C12714qG1(FB1.m2126A0(outerCoordinator$ui.mo8545A(m3492q0, floatToRawIntBits)), (4294967295L & (((int) (r2 & 4294967295L)) + ((int) (j6 & 4294967295L)))) | ((((int) (r2 >> 32)) + ((int) (j6 >> 32))) << 32), j3, j4, j5, fArr, c7835ol);
            } else {
                c12714qG1 = new C12714qG1(j, j2, j3, j4, j5, fArr, c7835ol);
            }
            c12714qG12 = c12714qG1;
        } else {
            c12714qG12 = null;
        }
        if (c12714qG12 == null) {
            return;
        }
        this.f53327c.invoke(c12714qG12);
    }

    /* renamed from: b */
    public final void m32763b() {
        C12428oa2 c12428oa2 = this.f53332h;
        C12515p31 c12515p31 = c12428oa2.f54070a;
        int i = this.f53325a;
        C12263na2 c12263na2 = (C12263na2) c12515p31.m33135g(i);
        if (c12263na2 != null) {
            if (c12263na2.equals(this)) {
                C12263na2 c12263na22 = this.f53328d;
                this.f53328d = null;
                if (c12263na22 == null) {
                    LayoutNode m3494s0 = IK1.m3494s0(this.f53326b.getNode());
                    if (m3494s0.f20670h) {
                        AbstractC13860xJ0.m35710a(m3494s0).getRectManager().f50700a.m3004w(m3494s0.f20664b, false);
                        return;
                    }
                    return;
                }
                int m33132d = c12515p31.m33132d(i);
                Object[] objArr = c12515p31.f60033c;
                Object obj = objArr[m33132d];
                c12515p31.f60032b[m33132d] = i;
                objArr[m33132d] = c12263na22;
                return;
            }
            int m33132d2 = c12515p31.m33132d(i);
            Object[] objArr2 = c12515p31.f60033c;
            Object obj2 = objArr2[m33132d2];
            c12515p31.f60032b[m33132d2] = i;
            objArr2[m33132d2] = c12263na2;
            while (true) {
                C12263na2 c12263na23 = c12263na2.f53328d;
                if (c12263na23 == null) {
                    break;
                }
                if (c12263na23 == this) {
                    c12263na2.f53328d = this.f53328d;
                    this.f53328d = null;
                    return;
                }
                c12263na2 = c12263na23;
            }
        }
        C12263na2 c12263na24 = c12428oa2.f54071b;
        if (c12263na24 == this) {
            c12428oa2.f54071b = c12263na24.f53328d;
            this.f53328d = null;
            return;
        }
        C12263na2 c12263na25 = c12263na24 != null ? c12263na24.f53328d : null;
        while (true) {
            C12263na2 c12263na26 = c12263na24;
            c12263na24 = c12263na25;
            if (c12263na24 == null) {
                return;
            }
            if (c12263na24 == this) {
                if (c12263na26 != null) {
                    c12263na26.f53328d = c12263na24.f53328d;
                }
                this.f53328d = null;
                return;
            }
            c12263na25 = c12263na24.f53328d;
        }
    }
}
