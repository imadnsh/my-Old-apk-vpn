package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: h70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11219h70 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C10567d70 f46067f;

    /* renamed from: g */
    public final /* synthetic */ long f46068g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11219h70(C10567d70 c10567d70, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46067f = c10567d70;
        this.f46068g = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11219h70(this.f46067f, this.f46068g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11219h70) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i;
        Throwable th;
        long j;
        C10567d70 c10567d70 = this.f46067f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Throwable th2 = null;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = C10567d70.f43099c;
            File m28735e = c10567d70.m28735e();
            C7665mH c7665mH = c10567d70.f43101b;
            List m28733f = C10567d70.m28733f(m28735e);
            Set m28731b = C10567d70.m28731b(c10567d70, m28733f, currentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m28733f) {
                if (!m28731b.contains(((C6618gH) obj2).f45494a)) {
                    arrayList.add(obj2);
                }
            }
            Set m28732c = C10567d70.m28732c(c10567d70, arrayList, currentTimeMillis);
            LinkedHashSet m32220t0 = AbstractC11920lS1.m32220t0(m28731b, m28732c);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : m28733f) {
                C6618gH c6618gH = (C6618gH) obj3;
                C7597lH c7597lH = C7597lH.f51452a;
                String str = c6618gH.f45494a;
                c7597lH.getClass();
                if (C7597lH.m32188c(str, c7665mH) && !m32220t0.contains(c6618gH.f45494a)) {
                    arrayList2.add(obj3);
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C6618gH c6618gH2 = (C6618gH) it.next();
                C7597lH.f51452a.getClass();
                arrayList3.add(new Pair(c6618gH2, C7597lH.m32186a(c6618gH2, c7665mH)));
            }
            int i3 = 0;
            if (arrayList3.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = arrayList3.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((Long) ((Pair) it2.next()).f51158b) == null && (i = i + 1) < 0) {
                        Uv2.m7521o0();
                        throw null;
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (true) {
                boolean hasNext = it3.hasNext();
                th = th2;
                long j2 = currentTimeMillis;
                j = this.f46068g;
                if (!hasNext) {
                    break;
                }
                Object next = it3.next();
                Long l = (Long) ((Pair) next).f51158b;
                if (l != null && j2 - l.longValue() >= j) {
                    arrayList4.add(next);
                }
                th2 = th;
                currentTimeMillis = j2;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                C10061a12 m28730a = C10567d70.m28730a(c10567d70, new File(c10567d70.m28735e(), ((C6618gH) ((Pair) it4.next()).f51157a).f45494a));
                if (m28730a != null) {
                    arrayList5.add(m28730a);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("FileLogStore: listReadable minAgeMs=");
            sb.append(j);
            sb.append(" total=");
            sb.append(m28733f.size());
            sb.append(" suffix=");
            sb.append(arrayList2.size());
            sb.append(" readable=");
            sb.append(arrayList5.size());
            sb.append(" expired=");
            sb.append(m28731b.size());
            sb.append(" overCap=");
            sb.append(m28732c.size());
            sb.append(" undatable=");
            sb.append(i);
            sb.append(" legacy=");
            List<C6618gH> list = m28733f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (C6618gH c6618gH3 : list) {
                    C7597lH c7597lH2 = C7597lH.f51452a;
                    String str2 = c6618gH3.f45494a;
                    c7597lH2.getClass();
                    if (!C7597lH.m32188c(str2, c7665mH) && (i3 = i3 + 1) < 0) {
                        Uv2.m7521o0();
                        throw th;
                    }
                }
            }
            sb.append(i3);
            PS0.m5634a(sb.toString(), th);
            return arrayList5;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th3) {
            GD0.m2539u(th3, new StringBuilder("FileLogStore: listReadable failed: "), null);
            return C12994s00.f56619a;
        }
    }
}
