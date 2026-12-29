package p000;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import androidx.media3.common.util.ParsableByteArray;
import com.ironsource.C4933c7;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlinx.serialization.SerializationException;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class IK1 implements I00, InterfaceC7592lC {

    /* renamed from: a */
    public static final C8352wB f6312a = new C8352wB(new C0307Eg(20), false, 954879418);

    /* renamed from: b */
    public static final C8352wB f6313b = new C8352wB(new C0307Eg(21), false, 1918065384);

    /* renamed from: c */
    public static final boolean[] f6314c = new boolean[3];

    /* renamed from: d */
    public static final int[] f6315d = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: e */
    public static C9714Tr0 f6316e;

    /* renamed from: G */
    public static final void m3459G(N30 n30, String str, int i, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i2) {
        int i3;
        String str2;
        InterfaceC13254te0 interfaceC13254te02;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1507404195);
        if ((i2 & 6) == 0) {
            i3 = (c6548fC.m29349f(n30) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i3 |= c6548fC.m29349f(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            i3 |= c6548fC.m29345d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            interfaceC13254te02 = interfaceC13254te0;
            i3 |= c6548fC.m29353h(interfaceC13254te02) ? 2048 : 1024;
        } else {
            interfaceC13254te02 = interfaceC13254te0;
        }
        if (c6548fC.m29327O(i3 & 1, (i3 & 1171) != 1170)) {
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC8323vk.m35193d(c6548fC);
            }
            InterfaceC11202h11 m2910I = H02.m2910I(AbstractC13019s81.m34114p(m9425d, (InterfaceC13004s31) m29325L, null, false, null, interfaceC13254te02, 28), AbstractC13492v30.f58822e, AbstractC13492v30.f58820c);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8816f, C14046yV0.f61201l, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2910I);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            F92 m10821D = AbstractC10379bz0.m10821D(n30, O30.f10614c);
            long j = AbstractC11370i30.f46824g;
            V82.m7584b(str2, null, j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10821D, c6548fC, ((i3 >> 3) & 14) | 384, 0, 65530);
            c6548fC = c6548fC;
            AbstractC13453uq0.m34996b(AbstractC1609YI.m8497F(i, c6548fC, (i3 >> 6) & 14), null, AbstractC13100sh0.m34366n(AbstractC1783b.m9433l(c10713e11, AbstractC13492v30.f58823f), 0.5f), j, c6548fC, 3512);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7431iq(n30, str, i, interfaceC13254te0, i2);
        }
    }

    /* renamed from: H */
    public static final void m3460H(InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC13254te0 interfaceC13254te03, InterfaceC13254te0 interfaceC13254te04, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        String m7515l0;
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onExpandClick");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "onOpacityClick");
        AbstractC10379bz0.m10865q(interfaceC13254te03, "onLockClick");
        AbstractC10379bz0.m10865q(interfaceC13254te04, "onConfigClick");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-709595768);
        int i2 = i | (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2) | (c6548fC.m29353h(interfaceC13254te02) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te03) ? 256 : 128) | (c6548fC.m29353h(interfaceC13254te04) ? 2048 : 1024) | (c6548fC.m29351g(z) ? 16384 : 8192);
        if (c6548fC.m29327O(i2 & 1, (i2 & 9363) != 9362)) {
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(AbstractC1783b.m9426e(AbstractC1783b.m9437p(c10713e11, 178), 144), C8604zz.m36408b(0.5f, AbstractC11370i30.f46819b), AbstractC12840r30.f55920e);
            float f = AbstractC13492v30.f58818a;
            float f2 = AbstractC13492v30.f58820c;
            InterfaceC11202h11 m2912K = H02.m2912K(m2901z, f, f2, f, f2);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2912K);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            InterfaceC11202h11 m9424c = AbstractC1783b.m9424c(c10713e11, 1.0f);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8815e, C14046yV0.f61203n, c6548fC, 6);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m9424c);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m8779a, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            m3459G(m10839V, Uv2.m7515l0(c6548fC, 2131952177), 2131231113, interfaceC13254te0, c6548fC, (i2 << 9) & 7168);
            m3459G(m10839V, Uv2.m7515l0(c6548fC, 2131952176), 2131231139, interfaceC13254te02, c6548fC, (i2 << 6) & 7168);
            if (z) {
                c6548fC.m29337Y(1090243508);
                m7515l0 = Uv2.m7515l0(c6548fC, 2131952182);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(1090346614);
                m7515l0 = Uv2.m7515l0(c6548fC, 2131952178);
                c6548fC.m29367p(false);
            }
            m3459G(m10839V, m7515l0, z ? 2131231148 : 2131231122, interfaceC13254te03, c6548fC, (i2 << 3) & 7168);
            m3459G(m10839V, Uv2.m7515l0(c6548fC, 2131952180), 2131231091, interfaceC13254te04, c6548fC, i2 & 7168);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11210h40(interfaceC13254te0, interfaceC13254te02, interfaceC13254te03, interfaceC13254te04, z, i);
        }
    }

    /* renamed from: I */
    public static final void m3461I(EL0 el0, Object obj, int i, Object obj2, InterfaceC1537XB interfaceC1537XB, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1439843069);
        int i3 = (c6548fC.m29349f(el0) ? 4 : 2) | i2 | (c6548fC.m29349f(obj) ? 32 : 16) | (c6548fC.m29345d(i) ? 256 : 128) | (c6548fC.m29349f(obj2) ? 2048 : 1024);
        if (c6548fC.m29327O(i3 & 1, (i3 & 1171) != 1170)) {
            ((InterfaceC12724qL1) obj).mo1165b(obj2, FB1.m2174x0(980966366, new C8517yd(el0, i, obj2, 7), c6548fC), c6548fC, 48);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(el0, obj, i, obj2, i2);
        }
    }

    /* renamed from: J */
    public static final long m3462J(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: K */
    public static final void m3463K(X31 x31, AbstractC11039g11 abstractC11039g11) {
        X31 m9461B = m3494s0(abstractC11039g11).m9461B();
        int i = m9461B.f17380c - 1;
        Object[] objArr = m9461B.f17378a;
        if (i < objArr.length) {
            while (i >= 0) {
                x31.m8107b((AbstractC11039g11) ((LayoutNode) objArr[i]).f20651G.f55492g);
                i--;
            }
        }
    }

    /* renamed from: L */
    public static final String m3464L(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        AbstractC10379bz0.m10864p(parameterTypes, "getParameterTypes(...)");
        sb.append(AbstractC7626li.m32268F0(parameterTypes, "", "(", ")", OF1.f10748g, 24));
        Class<?> returnType = method.getReturnType();
        AbstractC10379bz0.m10864p(returnType, "getReturnType(...)");
        sb.append(AbstractC10426cF1.m11012b(returnType));
        return sb.toString();
    }

    /* renamed from: M */
    public static final AbstractC11039g11 m3465M(X31 x31) {
        int i;
        if (x31 == null || (i = x31.f17380c) == 0) {
            return null;
        }
        return (AbstractC11039g11) x31.m8116l(i - 1);
    }

    /* renamed from: O */
    public static void m3467O(C9745Uf1 c9745Uf1, AbstractC9637Sf1 abstractC9637Sf1) {
        Object obj;
        AbstractC10379bz0.m10865q(abstractC9637Sf1, C4933c7.f34604B);
        synchronized (c9745Uf1.f22226d) {
            try {
                Iterator it = c9745Uf1.f22226d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (AbstractC10379bz0.m10859k(((Q01) obj).getId(), abstractC9637Sf1.getId())) {
                            break;
                        }
                    }
                }
                Q01 q01 = (Q01) obj;
                if (q01 != null) {
                    c9745Uf1.m10935l(q01, "NORMAL");
                }
                c9745Uf1.m10928b(abstractC9637Sf1, "NORMAL", 0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P */
    public static final InterfaceC12227nJ0 m3468P(AbstractC11039g11 abstractC11039g11) {
        if ((abstractC11039g11.getKindSet$ui() & 2) != 0) {
            if (abstractC11039g11 instanceof InterfaceC12227nJ0) {
                return (InterfaceC12227nJ0) abstractC11039g11;
            }
            if (abstractC11039g11 instanceof AbstractC0766LQ) {
                AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b;
                while (abstractC11039g112 != 0) {
                    if (abstractC11039g112 instanceof InterfaceC12227nJ0) {
                        return (InterfaceC12227nJ0) abstractC11039g112;
                    }
                    abstractC11039g112 = (!(abstractC11039g112 instanceof AbstractC0766LQ) || (abstractC11039g112.getKindSet$ui() & 2) == 0) ? abstractC11039g112.getChild$ui() : ((AbstractC0766LQ) abstractC11039g112).f8682b;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m3469R(android.content.Context r5, android.net.Uri r6, p000.AbstractC0017AF r7) {
        /*
            boolean r0 = r7 instanceof p000.C6663gy
            if (r0 == 0) goto L13
            r0 = r7
            gy r0 = (p000.C6663gy) r0
            int r1 = r0.f45954g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45954g = r1
            goto L18
        L13:
            gy r0 = new gy
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f45953f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f45954g
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            AP r7 = p000.AbstractC0624JU.f7176a
            IO r7 = p000.ExecutorC0554IO.f6345b
            V9 r2 = new V9
            r4 = 6
            r2.<init>(r4, r5, r6)
            r0.f45954g = r3
            Ey0 r5 = new Ey0
            r6 = 0
            r5.<init>(r2, r6)
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r7, r5, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            java.lang.String r5 = "runInterruptible(...)"
            p000.AbstractC10379bz0.m10864p(r7, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.IK1.m3469R(android.content.Context, android.net.Uri, AF):java.lang.Object");
    }

    /* renamed from: S */
    public static void m3470S(C7725nE c7725nE, GO0 go0, C7662mE c7662mE) {
        c7662mE.f52264o = -1;
        C1150RD c1150rd = c7662mE.f52222M;
        int[] iArr = c7662mE.f52267p0;
        C1150RD c1150rd2 = c7662mE.f52221L;
        C1150RD c1150rd3 = c7662mE.f52219J;
        C1150RD c1150rd4 = c7662mE.f52220K;
        C1150RD c1150rd5 = c7662mE.f52218I;
        c7662mE.f52266p = -1;
        if (c7725nE.f52267p0[0] != 2 && iArr[0] == 4) {
            int i = c1150rd5.f12953g;
            int m32431q = c7725nE.m32431q() - c1150rd4.f12953g;
            c1150rd5.f12955i = go0.m2586k(c1150rd5);
            c1150rd4.f12955i = go0.m2586k(c1150rd4);
            go0.m2579d(c1150rd5.f12955i, i);
            go0.m2579d(c1150rd4.f12955i, m32431q);
            c7662mE.f52264o = 2;
            c7662mE.f52234Y = i;
            int i2 = m32431q - i;
            c7662mE.f52230U = i2;
            int i3 = c7662mE.f52239b0;
            if (i2 < i3) {
                c7662mE.f52230U = i3;
            }
        }
        if (c7725nE.f52267p0[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = c1150rd3.f12953g;
        int m32427k = c7725nE.m32427k() - c1150rd2.f12953g;
        c1150rd3.f12955i = go0.m2586k(c1150rd3);
        c1150rd2.f12955i = go0.m2586k(c1150rd2);
        go0.m2579d(c1150rd3.f12955i, i4);
        go0.m2579d(c1150rd2.f12955i, m32427k);
        if (c7662mE.f52237a0 > 0 || c7662mE.f52249g0 == 8) {
            CX1 m2586k = go0.m2586k(c1150rd);
            c1150rd.f12955i = m2586k;
            go0.m2579d(m2586k, c7662mE.f52237a0 + i4);
        }
        c7662mE.f52266p = 2;
        c7662mE.f52235Z = i4;
        int i5 = m32427k - i4;
        c7662mE.f52231V = i5;
        int i6 = c7662mE.f52241c0;
        if (i5 < i6) {
            c7662mE.f52231V = i6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.util.Map$Entry] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r1v37, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v30, types: [android.content.Context] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m3471T(com.facebook.react.bridge.ReactApplicationContext r19, java.lang.String r20, java.io.File r21, p000.AbstractC0017AF r22) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.IK1.m3471T(com.facebook.react.bridge.ReactApplicationContext, java.lang.String, java.io.File, AF):java.lang.Object");
    }

    /* renamed from: U */
    public static final void m3472U(AutoCloseable autoCloseable, Throwable th) {
        boolean isTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    AbstractC13186t92.m34599q(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    C90.m1089h(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) autoCloseable).release();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: V */
    public static boolean m3473V(File file) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                m3473V(file2);
            }
        }
        return file.delete();
    }

    /* renamed from: W */
    public static final void m3474W(S21 s21, InterfaceC8202tu interfaceC8202tu, AbstractC1191Rq abstractC1191Rq, float f, C13064sS1 c13064sS1, C13506v72 c13506v72, AbstractC0626JW abstractC0626JW) {
        ArrayList arrayList = s21.f13604h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i);
            c12132ml1.f52690a.m28833g(interfaceC8202tu, abstractC1191Rq, f, c13064sS1, c13506v72, abstractC0626JW);
            interfaceC8202tu.mo28753f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c12132ml1.f52690a.m28828b());
        }
    }

    /* renamed from: X */
    public static final boolean m3475X(int i, int i2) {
        return (i & i2) == i2;
    }

    /* renamed from: a0 */
    public static String m3476a0(C8129ss c8129ss) {
        StringBuilder sb = new StringBuilder(c8129ss.size());
        for (int i = 0; i < c8129ss.size(); i++) {
            byte mo32836a = c8129ss.mo32836a(i);
            if (mo32836a == 34) {
                sb.append("\\\"");
            } else if (mo32836a == 39) {
                sb.append("\\'");
            } else if (mo32836a != 92) {
                switch (mo32836a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (mo32836a < 32 || mo32836a > 126) {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append((char) (((mo32836a >>> 6) & 3) + 48));
                            sb.append((char) (((mo32836a >>> 3) & 7) + 48));
                            sb.append((char) ((mo32836a & 7) + 48));
                            break;
                        } else {
                            sb.append((char) mo32836a);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* renamed from: b0 */
    public static final InterfaceC11202h11 m3477b0(InterfaceC11202h11 interfaceC11202h11, boolean z, InterfaceC13004s31 interfaceC13004s31) {
        return interfaceC11202h11.then(z ? new C12264nb0(interfaceC13004s31) : C10713e11.f43760a);
    }

    /* renamed from: c0 */
    public static final String m3478c0(InterfaceC12681q41 interfaceC12681q41, int i) {
        AbstractC10379bz0.m10865q(interfaceC12681q41, "<this>");
        String mo10614r = interfaceC12681q41.mo10614r(i);
        return interfaceC12681q41.mo10613o(i) ? AbstractC8323vk.m35202m(".", mo10614r) : mo10614r;
    }

    /* renamed from: d0 */
    public static final Point m3479d0(Context context) {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        AbstractC10379bz0.m10865q(context, "<this>");
        Point point = new Point();
        if (Build.VERSION.SDK_INT < 30) {
            Object systemService = context.getSystemService("window");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            AbstractC10379bz0.m10864p(defaultDisplay, "getDefaultDisplay(...)");
            defaultDisplay.getRealSize(point);
            return point;
        }
        currentWindowMetrics = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
        AbstractC10379bz0.m10864p(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        bounds = currentWindowMetrics.getBounds();
        AbstractC10379bz0.m10864p(bounds, "getBounds(...)");
        point.x = bounds.width();
        point.y = bounds.height();
        return point;
    }

    /* renamed from: e0 */
    public static final N11 m3480e0(InterfaceC0481HG interfaceC0481HG) {
        N11 n11 = (N11) interfaceC0481HG.get(V81.f16068i);
        if (n11 != null) {
            return n11;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    /* renamed from: f0 */
    public static C10479ce0 m3481f0(Ow2 ow2, SQLiteDatabase sQLiteDatabase) {
        AbstractC10379bz0.m10865q(ow2, "refHolder");
        C10479ce0 c10479ce0 = (C10479ce0) ow2.f11278a;
        if (c10479ce0 != null && c10479ce0.f22659a.equals(sQLiteDatabase)) {
            return c10479ce0;
        }
        C10479ce0 c10479ce02 = new C10479ce0(sQLiteDatabase);
        ow2.f11278a = c10479ce02;
        return c10479ce02;
    }

    /* renamed from: g0 */
    public static int m3482g0(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (r9 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m3483h0(com.facebook.react.bridge.ReactApplicationContext r6, android.net.Uri r7, expo.modules.clipboard.GetImageOptions r8, p000.AbstractC0017AF r9) {
        /*
            boolean r0 = r9 instanceof p000.C7439iy
            if (r0 == 0) goto L13
            r0 = r9
            iy r0 = (p000.C7439iy) r0
            int r1 = r0.f49659j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49659j = r1
            goto L18
        L13:
            iy r0 = new iy
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f49658i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f49659j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.io.ByteArrayOutputStream r6 = r0.f49657h
            expo.modules.clipboard.ImageFormat r7 = r0.f49656g
            java.lang.Object r8 = r0.f49655f
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            p000.AbstractC13426uh0.m34954S(r9)
            goto L7e
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.f49655f
            r8 = r6
            expo.modules.clipboard.GetImageOptions r8 = (expo.modules.clipboard.GetImageOptions) r8
            p000.AbstractC13426uh0.m34954S(r9)
            goto L51
        L43:
            p000.AbstractC13426uh0.m34954S(r9)
            r0.f49655f = r8
            r0.f49659j = r4
            java.lang.Object r9 = m3469R(r6, r7, r0)
            if (r9 != r1) goto L51
            goto L7b
        L51:
            r6 = r9
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            expo.modules.clipboard.ImageFormat r7 = r8.getImageFormat()
            double r8 = r8.getJpegQuality()
            r2 = 100
            double r4 = (double) r2
            double r8 = r8 * r4
            int r8 = (int) r8
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            android.graphics.Bitmap$CompressFormat r2 = r7.getCompressFormat()
            r6.compress(r2, r8, r9)
            r0.f49655f = r6
            r0.f49656g = r7
            r0.f49657h = r9
            r0.f49659j = r3
            java.lang.Object r8 = p000.AbstractC10188ap2.m10474c(r0)
            if (r8 != r1) goto L7c
        L7b:
            return r1
        L7c:
            r8 = r6
            r6 = r9
        L7e:
            byte[] r6 = r6.toByteArray()
            r9 = 0
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r7 = r7.getMimeType()
            java.lang.String r0 = "data:"
            java.lang.String r1 = ";base64,"
            java.lang.String r7 = p000.AbstractC8323vk.m35203n(r0, r7, r1)
            r9.<init>(r7)
            r9.append(r6)
            Lr0 r6 = new Lr0
            java.lang.String r7 = r9.toString()
            java.lang.String r9 = "toString(...)"
            p000.AbstractC10379bz0.m10864p(r7, r9)
            int r9 = r8.getWidth()
            int r8 = r8.getHeight()
            r6.<init>(r7, r9, r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.IK1.m3483h0(com.facebook.react.bridge.ReactApplicationContext, android.net.Uri, expo.modules.clipboard.GetImageOptions, AF):java.lang.Object");
    }

    /* renamed from: i0 */
    public static boolean m3484i0(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 = 0; i2 < 29; i2++) {
            if (f6315d[i2] == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j0 */
    public static final boolean m3485j0(Context context) {
        AbstractC10379bz0.m10865q(context, "<this>");
        if (Build.VERSION.SDK_INT >= 29) {
            Object systemService = context.getSystemService("uimode");
            UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
            if (uiModeManager != null && uiModeManager.getNightMode() == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0395 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02dc  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3486k0(android.view.ViewStructure r39, androidx.compose.p003ui.node.LayoutNode r40, android.view.autofill.AutofillId r41, java.lang.String r42, p000.C11729kE1 r43) {
        /*
            Method dump skipped, instructions count: 1037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.IK1.m3486k0(android.view.ViewStructure, androidx.compose.ui.node.LayoutNode, android.view.autofill.AutofillId, java.lang.String, kE1):void");
    }

    /* renamed from: l0 */
    public static final C10429cH0 m3487l0(C9611Rt1 c9611Rt1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c9611Rt1, "<this>");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "strings");
        String m3478c0 = m3478c0(interfaceC12681q41, c9611Rt1.f13429c);
        List<C9503Pt1> list = c9611Rt1.f13430d;
        AbstractC10379bz0.m10864p(list, "getArgumentList(...)");
        ArrayList arrayList = new ArrayList();
        for (C9503Pt1 c9503Pt1 : list) {
            C9449Ot1 c9449Ot1 = c9503Pt1.f11996d;
            AbstractC10379bz0.m10864p(c9449Ot1, "getValue(...)");
            AbstractC13693wH0 m3488m0 = m3488m0(c9449Ot1, interfaceC12681q41);
            Pair pair = m3488m0 != null ? new Pair(interfaceC12681q41.getString(c9503Pt1.f11995c), m3488m0) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new C10429cH0(m3478c0, AbstractC10949fW0.m29447t0(arrayList));
    }

    /* renamed from: m0 */
    public static final AbstractC13693wH0 m3488m0(C9449Ot1 c9449Ot1, InterfaceC12681q41 interfaceC12681q41) {
        AbstractC10379bz0.m10865q(c9449Ot1, "<this>");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "strings");
        if (T80.f14464P.mo5911d(c9449Ot1.f11207m).booleanValue()) {
            EnumC9395Nt1 enumC9395Nt1 = c9449Ot1.f11197c;
            int i = enumC9395Nt1 != null ? AbstractC11401iD1.f46997a[enumC9395Nt1.ordinal()] : -1;
            if (i == 1) {
                return new C13041sH0((byte) c9449Ot1.f11198d);
            }
            if (i == 2) {
                return new C13530vH0((short) c9449Ot1.f11198d);
            }
            if (i == 3) {
                return new C13204tH0((int) c9449Ot1.f11198d);
            }
            if (i == 4) {
                return new C13367uH0(c9449Ot1.f11198d);
            }
            throw new IllegalStateException(("Cannot read value of unsigned type: " + c9449Ot1.f11197c).toString());
        }
        EnumC9395Nt1 enumC9395Nt12 = c9449Ot1.f11197c;
        switch (enumC9395Nt12 != null ? AbstractC11401iD1.f46997a[enumC9395Nt12.ordinal()] : -1) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return new C11245hH0((byte) c9449Ot1.f11198d);
            case 2:
                return new C12715qH0((short) c9449Ot1.f11198d);
            case 3:
                return new C12060mH0((int) c9449Ot1.f11198d);
            case 4:
                return new C12552pH0(c9449Ot1.f11198d);
            case 5:
                return new C11408iH0((char) c9449Ot1.f11198d);
            case 6:
                return new C11897lH0(c9449Ot1.f11199e);
            case 7:
                return new C11571jH0(c9449Ot1.f11200f);
            case 8:
                return new C11082gH0(c9449Ot1.f11198d != 0);
            case 9:
                return new C12878rH0(interfaceC12681q41.getString(c9449Ot1.f11201g));
            case 10:
                String m3478c0 = m3478c0(interfaceC12681q41, c9449Ot1.f11202h);
                int i2 = c9449Ot1.f11206l;
                return i2 == 0 ? new C12223nH0(m3478c0) : new C10756eH0(m3478c0, i2);
            case 11:
                return new C11734kH0(m3478c0(interfaceC12681q41, c9449Ot1.f11202h), interfaceC12681q41.getString(c9449Ot1.f11203i));
            case 12:
                C9611Rt1 c9611Rt1 = c9449Ot1.f11204j;
                AbstractC10379bz0.m10864p(c9611Rt1, "getAnnotation(...)");
                return new C10593dH0(m3487l0(c9611Rt1, interfaceC12681q41));
            case 13:
                List<C9449Ot1> list = c9449Ot1.f11205k;
                AbstractC10379bz0.m10864p(list, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList();
                for (C9449Ot1 c9449Ot12 : list) {
                    AbstractC10379bz0.m10862n(c9449Ot12);
                    AbstractC13693wH0 m3488m0 = m3488m0(c9449Ot12, interfaceC12681q41);
                    if (m3488m0 != null) {
                        arrayList.add(m3488m0);
                    }
                }
                return new C10919fH0(arrayList);
        }
    }

    /* renamed from: n0 */
    public static final int m3489n0(InputStream inputStream, int i, boolean z) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int read = inputStream.read();
            if (read == -1) {
                throw new IOException("no more bytes");
            }
            if (z) {
                i2 = (read & 255) << (i4 * 8);
            } else {
                i3 <<= 8;
                i2 = read & 255;
            }
            i3 |= i2;
        }
        return i3;
    }

    /* renamed from: p0 */
    public static final void m3491p0(InterfaceC0620JQ interfaceC0620JQ) {
        C1732a8 c1732a8;
        LayoutNode m3494s0 = m3494s0(interfaceC0620JQ);
        if (m3494s0.f20683u || (c1732a8 = ((AndroidComposeView) AbstractC13860xJ0.m35710a(m3494s0))._autofillManager) == null) {
            return;
        }
        c1732a8.f19830d.f50700a.m3006y(m3494s0.f20664b, new C1664Z7(c1732a8, m3494s0));
    }

    /* renamed from: q0 */
    public static final AbstractC11715k91 m3492q0(InterfaceC0620JQ interfaceC0620JQ, int i) {
        AbstractC11715k91 coordinator$ui = interfaceC0620JQ.getNode().getCoordinator$ui();
        AbstractC10379bz0.m10862n(coordinator$ui);
        if (coordinator$ui.mo1420U0() != interfaceC0620JQ || !AbstractC12041m91.m32398h(i)) {
            return coordinator$ui;
        }
        AbstractC11715k91 abstractC11715k91 = coordinator$ui.f50654p;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        return abstractC11715k91;
    }

    /* renamed from: r0 */
    public static final AbstractC11715k91 m3493r0(InterfaceC0620JQ interfaceC0620JQ) {
        if (!interfaceC0620JQ.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        AbstractC11715k91 m3492q0 = m3492q0(interfaceC0620JQ, 2);
        if (!m3492q0.mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinates is not attached.");
        }
        return m3492q0;
    }

    /* renamed from: s0 */
    public static final LayoutNode m3494s0(InterfaceC0620JQ interfaceC0620JQ) {
        AbstractC11715k91 coordinator$ui = interfaceC0620JQ.getNode().getCoordinator$ui();
        if (coordinator$ui != null) {
            return coordinator$ui.f50653o;
        }
        throw AbstractC0804Lz.m4600q("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    /* renamed from: t0 */
    public static final InterfaceC9159Jj1 m3495t0(InterfaceC0620JQ interfaceC0620JQ) {
        InterfaceC9159Jj1 interfaceC9159Jj1 = m3494s0(interfaceC0620JQ).f20677o;
        if (interfaceC9159Jj1 != null) {
            return interfaceC9159Jj1;
        }
        throw AbstractC0804Lz.m4600q("This node does not have an owner.");
    }

    /* renamed from: u0 */
    public static final C8808Cx0 m3496u0(C11403iE1 c11403iE1) {
        return new C8808Cx0(Math.round(c11403iE1.f47005a), Math.round(c11403iE1.f47006b), Math.round(c11403iE1.f47007c), Math.round(c11403iE1.f47008d));
    }

    /* renamed from: v0 */
    public static final Object m3497v0(Set set, Enum r2, Enum r3, Enum r4, boolean z) {
        if (!z) {
            if (r4 != null) {
                set = AbstractC8207tz.m34829y1(AbstractC11920lS1.m32221u0(set, r4));
            }
            return AbstractC8207tz.m34815k1(set);
        }
        Enum r1 = set.contains(r2) ? r2 : set.contains(r3) ? r3 : null;
        if (AbstractC10379bz0.m10859k(r1, r2) && AbstractC10379bz0.m10859k(r4, r3)) {
            return null;
        }
        return r4 == null ? r1 : r4;
    }

    /* renamed from: w0 */
    public static InterfaceC11202h11 m3498w0(InterfaceC11202h11 interfaceC11202h11, float f, AS1 as1) {
        boolean z = C0432GV.m2635a(f, (float) 0) > 0;
        long j = AbstractC13755wi0.f59897a;
        return (C0432GV.m2635a(f, (float) 0) > 0 || z) ? interfaceC11202h11.then(new C13227tS1(f, as1, z, j, j)) : interfaceC11202h11;
    }

    /* renamed from: x0 */
    public static InterfaceC12421oX1 m3499x0(InterfaceC12520p50 interfaceC12520p50, boolean z, boolean z2) {
        InterfaceC12421oX1 interfaceC12421oX1;
        int i;
        long j;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        long length = interfaceC12520p50.getLength();
        long j2 = -1;
        int i5 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j3 = 4096;
        if (i5 != 0 && length <= 4096) {
            j3 = length;
        }
        int i6 = (int) j3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i7 = 0;
        int i8 = 0;
        boolean z3 = false;
        while (i8 < i6) {
            parsableByteArray.reset(8);
            if (!interfaceC12520p50.mo5271a(parsableByteArray.getData(), i7, 8, true)) {
                break;
            }
            long readUnsignedInt = parsableByteArray.readUnsignedInt();
            int readInt = parsableByteArray.readInt();
            if (readUnsignedInt == 1) {
                j = j2;
                interfaceC12520p50.mo5274d(8, parsableByteArray.getData(), 8);
                i3 = 16;
                parsableByteArray.setLimit(16);
                readUnsignedInt = parsableByteArray.readLong();
                i2 = i8;
            } else {
                j = j2;
                if (readUnsignedInt == 0) {
                    long length2 = interfaceC12520p50.getLength();
                    if (length2 != j) {
                        i2 = i8;
                        readUnsignedInt = (length2 - interfaceC12520p50.mo5275e()) + 8;
                        i3 = 8;
                    }
                }
                i2 = i8;
                i3 = 8;
            }
            long j4 = readUnsignedInt;
            long j5 = i3;
            interfaceC12421oX1 = null;
            int i9 = 12;
            if (j4 < j5) {
                return new X81(i9);
            }
            int i10 = i2 + i3;
            if (readInt == 1836019574) {
                i6 += (int) j4;
                if (i5 != 0 && i6 > length) {
                    i6 = (int) length;
                }
                i8 = i10;
                j2 = j;
                i7 = 0;
            } else {
                if (readInt == 1836019558 || readInt == 1836475768) {
                    i = 1;
                    break;
                }
                if (readInt == 1835295092) {
                    z3 = true;
                }
                int i11 = i5;
                long j6 = length;
                if ((i10 + j4) - j5 >= i6) {
                    i = 0;
                    break;
                }
                int i12 = (int) (j4 - j5);
                i8 = i10 + i12;
                if (readInt != 1718909296) {
                    i4 = 0;
                    if (i12 != 0) {
                        interfaceC12520p50.mo5276f(i12);
                    }
                } else {
                    if (i12 < 8) {
                        return new X81(12);
                    }
                    parsableByteArray.reset(i12);
                    i4 = 0;
                    interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), i12);
                    if (m3484i0(parsableByteArray.readInt(), z2)) {
                        z3 = true;
                    }
                    parsableByteArray.skipBytes(4);
                    int bytesLeft = parsableByteArray.bytesLeft() / 4;
                    if (!z3 && bytesLeft > 0) {
                        iArr = new int[bytesLeft];
                        int i13 = 0;
                        while (true) {
                            if (i13 >= bytesLeft) {
                                break;
                            }
                            int readInt2 = parsableByteArray.readInt();
                            iArr[i13] = readInt2;
                            if (m3484i0(readInt2, z2)) {
                                z3 = true;
                                break;
                            }
                            i13++;
                        }
                    } else {
                        iArr = null;
                    }
                    if (!z3) {
                        C10900f91 c10900f91 = new C10900f91();
                        if (iArr == null) {
                            int i14 = C11337hs0.f46635c;
                            return c10900f91;
                        }
                        int i15 = C11337hs0.f46635c;
                        if (iArr.length == 0) {
                            return c10900f91;
                        }
                        new C11337hs0(Arrays.copyOf(iArr, iArr.length));
                        return c10900f91;
                    }
                }
                i7 = i4;
                i5 = i11;
                j2 = j;
                length = j6;
            }
        }
        interfaceC12421oX1 = null;
        i = i7;
        return !z3 ? Z81.f19040i : z != i ? i != 0 ? U81.f15236f : U81.f15237g : interfaceC12421oX1;
    }

    /* renamed from: y0 */
    public static long m3500y0(int i, byte[] bArr, int i2) {
        long j = 0;
        while (i < i2) {
            j = (j << 8) | (bArr[i] & 255);
            i++;
        }
        return j;
    }

    /* renamed from: z0 */
    public static void m3501z0(File file, InterfaceC13341u70 interfaceC13341u70) {
        interfaceC13341u70.mo5393h(file);
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m3501z0(file2, interfaceC13341u70);
                } else {
                    interfaceC13341u70.mo5391f(file2);
                }
            }
        }
        interfaceC13341u70.mo5389d(file);
    }

    @Override // p000.I00
    /* renamed from: A */
    public void mo3393A(char c) {
        m3507Z(Character.valueOf(c));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: B */
    public void mo3502B(int i, int i2, AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo3506Y(aq1, i);
        mo3394D(i2);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: C */
    public void mo3503C(C9445Or1 c9445Or1, int i, char c) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo3506Y(c9445Or1, i);
        mo3393A(c);
    }

    @Override // p000.I00
    /* renamed from: D */
    public void mo3394D(int i) {
        m3507Z(Integer.valueOf(i));
    }

    @Override // p000.I00
    /* renamed from: E */
    public void mo3395E(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        m3507Z(str);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: F */
    public void mo3504F(AQ1 aq1, int i, float f) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo3506Y(aq1, i);
        mo3408z(f);
    }

    /* renamed from: Q */
    public abstract String mo3505Q();

    /* renamed from: Y */
    public void mo3506Y(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
    }

    /* renamed from: Z */
    public void m3507Z(Object obj) {
        AbstractC10379bz0.m10865q(obj, "value");
        StringBuilder sb = new StringBuilder("Non-serializable ");
        Class<?> cls = obj.getClass();
        JF1 jf1 = IF1.f6249a;
        sb.append(jf1.mo3768b(cls));
        sb.append(" is not supported by ");
        sb.append(jf1.mo3768b(getClass()));
        sb.append(" encoder");
        throw new SerializationException(sb.toString());
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: b */
    public void mo3508b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
    }

    @Override // p000.I00
    /* renamed from: c */
    public InterfaceC7592lC mo3397c(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return this;
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: e */
    public boolean mo3509e(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return true;
    }

    @Override // p000.I00
    /* renamed from: f */
    public void mo3398f(double d) {
        m3507Z(Double.valueOf(d));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: g */
    public void mo3510g(AQ1 aq1, int i, long j) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo3506Y(aq1, i);
        mo3402r(j);
    }

    @Override // p000.I00
    /* renamed from: h */
    public void mo3399h(byte b) {
        m3507Z(Byte.valueOf(b));
    }

    @Override // p000.I00
    /* renamed from: i */
    public I00 mo3400i(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return this;
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: j */
    public void mo3511j(AQ1 aq1, int i, boolean z) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo3506Y(aq1, i);
        mo3407x(z);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: k */
    public void mo3512k(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        mo3506Y(aq1, i);
        mo3405v(interfaceC14014yF0, obj);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: l */
    public void mo3513l(AQ1 aq1, int i, double d) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo3506Y(aq1, i);
        mo3398f(d);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: m */
    public void mo3514m(C9445Or1 c9445Or1, int i, byte b) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo3506Y(c9445Or1, i);
        mo3399h(b);
    }

    @Override // p000.I00
    /* renamed from: n */
    public void mo3401n(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "enumDescriptor");
        m3507Z(Integer.valueOf(i));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: o */
    public void mo3515o(C9445Or1 c9445Or1, int i, short s) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo3506Y(c9445Or1, i);
        mo3406w(s);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: p */
    public void mo3516p(AQ1 aq1, int i, String str) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(str, "value");
        mo3506Y(aq1, i);
        mo3395E(str);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: q */
    public void mo3517q(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        mo3506Y(aq1, i);
        AbstractC14007yB2.m36040q(this, interfaceC14014yF0, obj);
    }

    @Override // p000.I00
    /* renamed from: r */
    public void mo3402r(long j) {
        m3507Z(Long.valueOf(j));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: s */
    public I00 mo3518s(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo3506Y(c9445Or1, i);
        return mo3400i(c9445Or1.mo112h(i));
    }

    @Override // p000.I00
    /* renamed from: t */
    public InterfaceC7592lC mo3403t(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo3397c(aq1);
    }

    @Override // p000.I00
    /* renamed from: u */
    public void mo3404u() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // p000.I00
    /* renamed from: v */
    public void mo3405v(InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        interfaceC14014yF0.serialize(this, obj);
    }

    @Override // p000.I00
    /* renamed from: w */
    public void mo3406w(short s) {
        m3507Z(Short.valueOf(s));
    }

    @Override // p000.I00
    /* renamed from: x */
    public void mo3407x(boolean z) {
        m3507Z(Boolean.valueOf(z));
    }

    @Override // p000.I00
    /* renamed from: z */
    public void mo3408z(float f) {
        m3507Z(Float.valueOf(f));
    }
}
