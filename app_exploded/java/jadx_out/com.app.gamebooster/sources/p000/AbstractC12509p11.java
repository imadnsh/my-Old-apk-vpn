package p000;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: p11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12509p11 {

    /* renamed from: a */
    public static final ConcurrentHashMap f54527a = new ConcurrentHashMap();

    /* renamed from: a */
    public static final C12885rK1 m33127a(Class cls) {
        InterfaceC7654m6 interfaceC7654m6;
        InterfaceC12633po1 interfaceC12633po1;
        AbstractC10379bz0.m10865q(cls, "<this>");
        ClassLoader m11014d = AbstractC10426cF1.m11014d(cls);
        C11499ir2 c11499ir2 = new C11499ir2(m11014d);
        ConcurrentHashMap concurrentHashMap = f54527a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(c11499ir2);
        if (weakReference != null) {
            C12885rK1 c12885rK1 = (C12885rK1) weakReference.get();
            if (c12885rK1 != null) {
                return c12885rK1;
            }
            concurrentHashMap.remove(c11499ir2, weakReference);
        }
        Z81 z81 = Z81.f19039h;
        C13316ty2 c13316ty2 = new C13316ty2(m11014d);
        ClassLoader classLoader = Ti2.class.getClassLoader();
        AbstractC10379bz0.m10864p(classLoader, "getClassLoader(...)");
        C13316ty2 c13316ty22 = new C13316ty2(classLoader);
        Ow2 ow2 = new Ow2(m11014d);
        String str = "runtime module for " + m11014d;
        C14046yV0 c14046yV0 = C14046yV0.f61213x;
        U81 u81 = U81.f15241k;
        AbstractC10379bz0.m10865q(str, "moduleName");
        C14038yR0 c14038yR0 = new C14038yR0("DeserializationComponentsForJava.ModuleData");
        OC0[] oc0Arr = OC0.f10725a;
        QC0 qc0 = new QC0(c14038yR0);
        C13161t11 c13161t11 = new C13161t11(C12352o41.m32910g("<" + str + '>'), c14038yR0, qc0, 56);
        DU1 du1 = c14038yR0.f61141a;
        du1.lock();
        try {
            if (qc0.f46209a != null) {
                throw new AssertionError("Built-ins module is already set: " + qc0.f46209a + " (attempting to reset to " + c13161t11 + ")");
            }
            qc0.f46209a = c13161t11;
            du1.unlock();
            qc0.f12325f = new NC0(c13161t11, 0);
            C1953bS c1953bS = new C1953bS();
            QU1 qu1 = new QU1();
            C1320Ts c1320Ts = new C1320Ts(c14038yR0, c13161t11);
            C14046yV0 c14046yV02 = C14046yV0.f61212w;
            AI0 ai0 = new AI0(1, 9, 0);
            C12698qA0 c12698qA0 = AbstractC12535pA0.f54627d;
            AI0 ai02 = c12698qA0.f55372b;
            EnumC11409iH1 enumC11409iH1 = (ai02 == null || ai02.f145d - ai0.f145d > 0) ? c12698qA0.f55371a : c12698qA0.f55373c;
            AbstractC10379bz0.m10865q(enumC11409iH1, "globalReportLevel");
            C11437iV1 c11437iV1 = new C11437iV1(new IC0(enumC11409iH1, enumC11409iH1 == EnumC11409iH1.f47026c ? null : enumC11409iH1), new C0463H(ai0, 15));
            C10381bz2 c10381bz2 = C10381bz2.f22197i;
            C8364wN c8364wN = C8364wN.f59685h;
            C9701Tk1 c9701Tk1 = new C9701Tk1(c14038yR0);
            V81 v81 = V81.f16071l;
            C14046yV0 c14046yV03 = C14046yV0.f61211v;
            QF1 qf1 = new QF1(c13161t11, c1320Ts);
            C0976Od c0976Od = new C0976Od(c11437iV1);
            C14046yV0 c14046yV04 = C14046yV0.f61210u;
            C9701Tk1 c9701Tk12 = new C9701Tk1(new X81(26));
            TA1 ta1 = TA1.f14523e;
            K81.f7695b.getClass();
            L81 l81 = J81.f6851b;
            C10274bL0 c10274bL0 = new C10274bL0(new C13024sA0(c14038yR0, ow2, c13316ty2, c1953bS, c10381bz2, c14046yV0, c8364wN, c9701Tk1, u81, qu1, c14046yV02, v81, c14046yV03, c13161t11, qf1, c0976Od, c9701Tk12, ta1, c14046yV04, l81, c11437iV1, new W81(19)));
            C12340o01 c12340o01 = C12340o01.f53693g;
            AbstractC10379bz0.m10865q(c12340o01, "metadataVersion");
            C9076Hw0 c9076Hw0 = new C9076Hw0(19, c13316ty2, c1953bS);
            Xx2 xx2 = new Xx2();
            xx2.f18148a = c13316ty2;
            xx2.f18149b = c14038yR0.m36093b(new C0463H(xx2, 0));
            xx2.f18150c = c13161t11;
            xx2.f18151d = c1320Ts;
            xx2.f18152e = new C9076Hw0(c13161t11, c1320Ts);
            xx2.f18153f = C12340o01.f53693g;
            xx2.f18153f = c12340o01;
            List m7483R = Uv2.m7483R(C8100sQ.f56984a);
            AbstractC11247hI0 abstractC11247hI0 = c13161t11.f57504e;
            QC0 qc02 = abstractC11247hI0 instanceof QC0 ? (QC0) abstractC11247hI0 : null;
            C10381bz2 c10381bz22 = C10381bz2.f22194f;
            if (qc02 == null || (interfaceC7654m6 = qc02.m5938K()) == null) {
                interfaceC7654m6 = C6505eZ.f44218b;
            }
            if (qc02 == null || (interfaceC12633po1 = qc02.m5938K()) == null) {
                interfaceC12633po1 = X81.f17443i;
            }
            C11499ir2 c11499ir22 = c11499ir2;
            C0834MR c0834mr = new C0834MR(c14038yR0, c13161t11, c9076Hw0, xx2, c10274bL0, c14046yV0, c10381bz22, C12994s00.f56619a, c1320Ts, interfaceC7654m6, interfaceC12633po1, FD0.f4107a, l81, new C9701Tk1(c14038yR0), m7483R, z81);
            c1953bS.f21799a = c0834mr;
            qu1.f12499a = new T41(c10274bL0, 16);
            TC0 m5938K = qc0.m5938K();
            TC0 m5938K2 = qc0.m5938K();
            C9701Tk1 c9701Tk13 = new C9701Tk1(c14038yR0);
            AbstractC10379bz0.m10865q(m5938K, "additionalClassPartsProvider");
            AbstractC10379bz0.m10865q(m5938K2, "platformDependentDeclarationFilter");
            VC0 vc0 = new VC0(c14038yR0, c13316ty22, c13161t11);
            C13132sr2 c13132sr2 = new C13132sr2(vc0, 14);
            C8263ur c8263ur = C8263ur.f58678m;
            vc0.f16125c = new C0834MR(c14038yR0, c13161t11, c13132sr2, new C10251bA2(c13161t11, c1320Ts, c8263ur), vc0, Uv2.m7484S(new C8199tr(c14038yR0, c13161t11), new MC0(c14038yR0, c13161t11)), c1320Ts, m5938K, m5938K2, c8263ur.f9322a, l81, c9701Tk13, 262144);
            c13161t11.f57507h = new C12835r11(AbstractC7626li.m32278P0(new C13161t11[]{c13161t11}));
            c13161t11.f57508i = new C7874pC(Uv2.m7484S(c10274bL0, vc0), "CompositeProvider@RuntimeModuleData for " + c13161t11);
            C12885rK1 c12885rK12 = new C12885rK1(c0834mr, new C7473jU(c1953bS, c13316ty2));
            while (true) {
                C11499ir2 c11499ir23 = c11499ir22;
                WeakReference weakReference2 = (WeakReference) concurrentHashMap.putIfAbsent(c11499ir23, new WeakReference(c12885rK12));
                if (weakReference2 == null) {
                    return c12885rK12;
                }
                C12885rK1 c12885rK13 = (C12885rK1) weakReference2.get();
                if (c12885rK13 != null) {
                    return c12885rK13;
                }
                concurrentHashMap.remove(c11499ir23, weakReference2);
                c11499ir22 = c11499ir23;
            }
        } finally {
        }
    }
}
