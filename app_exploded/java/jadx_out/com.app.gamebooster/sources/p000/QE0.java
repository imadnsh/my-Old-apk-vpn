package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QE0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f12344a;

    /* renamed from: b */
    public final SE0 f12345b;

    public /* synthetic */ QE0(SE0 se0, int i) {
        this.f12344a = i;
        this.f12345b = se0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        ?? m7483R;
        switch (this.f12344a) {
            case 0:
                SE0 se0 = this.f12345b;
                HF1 hf1 = se0.f13757c;
                InterfaceC12711qF0 interfaceC12711qF0 = SE0.f13756g[0];
                EF1 ef1 = (EF1) hf1.invoke();
                if (ef1 == null) {
                    return ZY0.f19402b;
                }
                HF1 hf12 = se0.f53874a;
                InterfaceC12711qF0 interfaceC12711qF02 = AbstractC12382oE0.f53873b[0];
                Object invoke = hf12.invoke();
                AbstractC10379bz0.m10864p(invoke, "getValue(...)");
                C7473jU c7473jU = ((C12885rK1) invoke).f56069b;
                C1953bS c1953bS = (C1953bS) c7473jU.f50020b;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c7473jU.f50022d;
                Class cls = ef1.f3257a;
                C7576kx m11011a = AbstractC10426cF1.m11011a(cls);
                Object obj = concurrentHashMap.get(m11011a);
                if (obj == null) {
                    C9576Rc0 c9576Rc0 = AbstractC10426cF1.m11011a(cls).f51275a;
                    C11573jI0 c11573jI0 = ef1.f3258b;
                    EnumC11410iI0 enumC11410iI0 = c11573jI0.f49912a;
                    EnumC11410iI0 enumC11410iI02 = EnumC11410iI0.f47036h;
                    if (enumC11410iI0 == enumC11410iI02) {
                        String[] strArr = c11573jI0.f49914c;
                        if (enumC11410iI0 != enumC11410iI02) {
                            strArr = null;
                        }
                        List m32282a0 = strArr != null ? AbstractC7626li.m32282a0(strArr) : null;
                        if (m32282a0 == null) {
                            m32282a0 = C12994s00.f56619a;
                        }
                        m7483R = new ArrayList();
                        Iterator it = m32282a0.iterator();
                        while (it.hasNext()) {
                            C9576Rc0 c9576Rc02 = new C9576Rc0(YC0.m8476c((String) it.next()).f18348a.replace(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR));
                            C7576kx c7576kx = new C7576kx(c9576Rc02.m6439b(), c9576Rc02.f13237a.m6762f());
                            C13316ty2 c13316ty2 = (C13316ty2) c7473jU.f50021c;
                            ((TA1) c1953bS.m10653c().f9336c).getClass();
                            EF1 m1050B = C90.m1050B(c13316ty2, c7576kx, C12340o01.f53693g);
                            if (m1050B != null) {
                                m7483R.add(m1050B);
                            }
                        }
                    } else {
                        m7483R = Uv2.m7483R(ef1);
                    }
                    C13320u00 c13320u00 = new C13320u00((InterfaceC12998s11) c1953bS.m10653c().f9335b, c9576Rc0, 0);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((Iterable) m7483R).iterator();
                    while (it2.hasNext()) {
                        C6760iS m10651a = c1953bS.m10651a(c13320u00, (EF1) it2.next());
                        if (m10651a != null) {
                            arrayList.add(m10651a);
                        }
                    }
                    InterfaceC10139aZ0 m34376y = AbstractC13100sh0.m34376y(AbstractC8207tz.m34825u1(arrayList), "package " + c9576Rc0 + " (" + ef1 + ')');
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(m11011a, m34376y);
                    obj = putIfAbsent == null ? m34376y : putIfAbsent;
                }
                AbstractC10379bz0.m10864p(obj, "getOrPut(...)");
                return (InterfaceC10139aZ0) obj;
            default:
                HF1 hf13 = this.f12345b.f13757c;
                InterfaceC12711qF0 interfaceC12711qF03 = SE0.f13756g[0];
                EF1 ef12 = (EF1) hf13.invoke();
                if (ef12 != null) {
                    C11573jI0 c11573jI02 = ef12.f3258b;
                    String[] strArr2 = c11573jI02.f49914c;
                    String[] strArr3 = c11573jI02.f49916e;
                    if (strArr2 != null && strArr3 != null) {
                        Pair m2252h = FD0.m2252h(strArr2, strArr3);
                        return new Ue2((C11726kD0) m2252h.f51157a, (C12488ou1) m2252h.f51158b, c11573jI02.f49913b);
                    }
                }
                return null;
        }
    }
}
