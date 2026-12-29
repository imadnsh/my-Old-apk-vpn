package p000;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fg2 extends AbstractC7864p2 {

    /* renamed from: l */
    public final ArrayList f4457l;

    /* renamed from: m */
    public boolean f4458m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Fg2(p000.InterfaceC7602lM r11, p000.InterfaceC1368Ud r12, boolean r13, p000.Rl2 r14, p000.C12352o41 r15, int r16, p000.V02 r17) {
        /*
            r10 = this;
            V81 r8 = p000.V81.f16071l
            r9 = 0
            if (r11 == 0) goto L3e
            if (r12 == 0) goto L38
            if (r14 == 0) goto L32
            if (r15 == 0) goto L2c
            if (r17 == 0) goto L26
            r0 = r10
            r2 = r11
            r3 = r12
            r6 = r13
            r5 = r14
            r4 = r15
            r7 = r16
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 1
            r11.<init>(r12)
            r10.f4457l = r11
            r11 = 0
            r10.f4458m = r11
            return
        L26:
            r11 = 25
            m2334t0(r11)
            throw r9
        L2c:
            r11 = 22
            m2334t0(r11)
            throw r9
        L32:
            r11 = 21
            m2334t0(r11)
            throw r9
        L38:
            r11 = 20
            m2334t0(r11)
            throw r9
        L3e:
            r11 = 19
            m2334t0(r11)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Fg2.<init>(lM, Ud, boolean, Rl2, o41, int, V02):void");
    }

    /* renamed from: J0 */
    public static Fg2 m2332J0(InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, boolean z, Rl2 rl2, C12352o41 c12352o41, int i, V02 v02) {
        if (interfaceC7602lM == null) {
            m2334t0(6);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m2334t0(7);
            throw null;
        }
        if (rl2 == null) {
            m2334t0(8);
            throw null;
        }
        if (c12352o41 == null) {
            m2334t0(9);
            throw null;
        }
        if (v02 != null) {
            return new Fg2(interfaceC7602lM, interfaceC1368Ud, z, rl2, c12352o41, i, v02);
        }
        m2334t0(11);
        throw null;
    }

    /* renamed from: K0 */
    public static Fg2 m2333K0(AbstractC0935O abstractC0935O, Rl2 rl2, C12352o41 c12352o41, int i, V02 v02) {
        C1305Td c1305Td = W81.f16751c;
        if (v02 == null) {
            m2334t0(4);
            throw null;
        }
        Fg2 m2332J0 = m2332J0(abstractC0935O, c1305Td, false, rl2, c12352o41, i, v02);
        KU1 m30017n = AbstractC0557IR.m3544e(abstractC0935O).m30017n();
        if (m2332J0.f4458m) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m2332J0.m2336L0());
        }
        if (!AbstractC12602pe0.m33328C(m30017n)) {
            m2332J0.f4457l.add(m30017n);
        }
        if (!m2332J0.f4458m) {
            m2332J0.f4458m = true;
            return m2332J0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + m2332J0.m2336L0());
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m2334t0(int i) {
        String str = (i == 5 || i == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 28) ? 2 : 3];
        switch (i) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 5 && i != 28) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.AbstractC7864p2
    /* renamed from: I0 */
    public final List mo2335I0() {
        if (!this.f4458m) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + m2336L0());
        }
        ArrayList arrayList = this.f4457l;
        if (arrayList != null) {
            return arrayList;
        }
        m2334t0(28);
        throw null;
    }

    /* renamed from: L0 */
    public final String m2336L0() {
        return getName() + " declared in " + AbstractC0420GR.m2605g(mo521f());
    }
}
