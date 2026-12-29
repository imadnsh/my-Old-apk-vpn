package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class JD1 implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f6961a;

    /* renamed from: b */
    public final /* synthetic */ C8668Ah0 f6962b;

    /* renamed from: c */
    public final /* synthetic */ List f6963c;

    /* renamed from: d */
    public final /* synthetic */ float f6964d;

    /* renamed from: e */
    public final /* synthetic */ Object f6965e;

    /* renamed from: f */
    public final /* synthetic */ String f6966f;

    public /* synthetic */ JD1(C8668Ah0 c8668Ah0, List list, float f, Map map, String str, int i) {
        this.f6961a = i;
        this.f6962b = c8668Ah0;
        this.f6963c = list;
        this.f6964d = f;
        this.f6965e = map;
        this.f6966f = str;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f6961a) {
            case 0:
                C1998cA c1998cA = (C1998cA) obj;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c1998cA, "$this$Column");
                C8668Ah0 c8668Ah0 = this.f6962b;
                String str = (String) c8668Ah0.f452a.get("gamesTitleShort");
                if (str == null) {
                    str = "Recent";
                }
                Rs2.m6481a(str, AbstractC14007yB2.m36001E(15), 32, interfaceC1537XB, 432, 0);
                AbstractC10379bz0.m10850d(c1998cA.m11002a(), interfaceC1537XB, 0);
                AbstractC13019s81.m34094f(AbstractC13032sC2.m34198v(C10652dh0.f43526a), 0, FB1.m2174x0(260519383, new JD1(this.f6963c, c8668Ah0, this.f6964d, (Map) this.f6965e, this.f6966f, 3), interfaceC1537XB), interfaceC1537XB, 3072, 2);
                AbstractC10379bz0.m10850d(c1998cA.m11002a(), interfaceC1537XB, 0);
                break;
            case 1:
                C1998cA c1998cA2 = (C1998cA) obj;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c1998cA2, "$this$Column");
                C8668Ah0 c8668Ah02 = this.f6962b;
                String str2 = (String) c8668Ah02.f452a.get("gamesTitle");
                if (str2 == null) {
                    str2 = "Recently optimized";
                }
                Rs2.m6481a(str2, AbstractC14007yB2.m36001E(16), 32, interfaceC1537XB2, 432, 0);
                AbstractC10379bz0.m10850d(c1998cA2.m11002a(), interfaceC1537XB2, 0);
                AbstractC13019s81.m34094f(AbstractC13032sC2.m34198v(C10652dh0.f43526a), 0, FB1.m2174x0(924505599, new JD1(this.f6963c, c8668Ah02, this.f6964d, (Map) this.f6965e, this.f6966f, 2), interfaceC1537XB2), interfaceC1537XB2, 3072, 2);
                AbstractC10379bz0.m10850d(c1998cA2.m11002a(), interfaceC1537XB2, 0);
                break;
            case 2:
                C11904lK1 c11904lK1 = (C11904lK1) obj;
                int intValue = ((Integer) obj3).intValue();
                AbstractC10379bz0.m10865q(c11904lK1, "$this$Row");
                C6548fC c6548fC = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC.m29337Y(-608348856);
                List list = this.f6963c;
                Iterator it = list.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    float f = this.f6964d;
                    String str3 = this.f6966f;
                    if (!hasNext) {
                        c6548fC.m29367p(false);
                        String str4 = (String) this.f6962b.f452a.get("addButton");
                        if (str4 == null) {
                            str4 = "Add";
                        }
                        LD1.m4316c(c11904lK1, str4, FB1.m2174x0(-2138057507, new GD1(f, str3, 1, (byte) 0), c6548fC), c6548fC, (intValue & 14) | 384);
                        int size = 3 - list.size();
                        if (size < 0) {
                            size = 0;
                        }
                        for (int i = 0; i < size; i++) {
                            AbstractC10379bz0.m10850d(c11904lK1.m32196a(), c6548fC, 0);
                        }
                        return Ti2.f14964a;
                    }
                    Ns2 ns2 = (Ns2) it.next();
                    LD1.m4316c(c11904lK1, ns2.f10502b, FB1.m2174x0(-1866812810, new FD1(ns2, f, (Map) this.f6965e, str3, 1), c6548fC), c6548fC, (intValue & 14) | 384);
                }
            default:
                C11904lK1 c11904lK12 = (C11904lK1) obj;
                int intValue2 = ((Integer) obj3).intValue();
                AbstractC10379bz0.m10865q(c11904lK12, "$this$Row");
                C6548fC c6548fC2 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC2.m29337Y(1251024672);
                List list2 = this.f6963c;
                Iterator it2 = list2.iterator();
                while (true) {
                    boolean hasNext2 = it2.hasNext();
                    float f2 = this.f6964d;
                    String str5 = this.f6966f;
                    if (!hasNext2) {
                        c6548fC2.m29367p(false);
                        if (list2.size() < 2) {
                            c6548fC2.m29337Y(127226570);
                            String str6 = (String) this.f6962b.f452a.get("addButton");
                            if (str6 == null) {
                                str6 = "Add";
                            }
                            LD1.m4316c(c11904lK12, str6, FB1.m2174x0(-1965118786, new GD1(f2, str5, 0, (byte) 0), c6548fC2), c6548fC2, (intValue2 & 14) | 384);
                        } else {
                            c6548fC2.m29337Y(120278571);
                        }
                        c6548fC2.m29367p(false);
                        int size2 = (2 - list2.size()) - (list2.size() < 2 ? 1 : 0);
                        if (size2 < 0) {
                            size2 = 0;
                        }
                        for (int i2 = 0; i2 < size2; i2++) {
                            AbstractC10379bz0.m10850d(c11904lK12.m32196a(), c6548fC2, 0);
                        }
                        return Ti2.f14964a;
                    }
                    Ns2 ns22 = (Ns2) it2.next();
                    LD1.m4316c(c11904lK12, ns22.f10502b, FB1.m2174x0(-1630638464, new FD1(ns22, f2, (Map) this.f6965e, str5, 0), c6548fC2), c6548fC2, (intValue2 & 14) | 384);
                }
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ JD1(List list, C8668Ah0 c8668Ah0, float f, Map map, String str, int i) {
        this.f6961a = i;
        this.f6963c = list;
        this.f6962b = c8668Ah0;
        this.f6964d = f;
        this.f6965e = map;
        this.f6966f = str;
    }
}
