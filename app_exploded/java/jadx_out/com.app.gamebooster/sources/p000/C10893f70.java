package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: f70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10893f70 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C10567d70 f44656f;

    /* renamed from: g */
    public final /* synthetic */ long f44657g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10893f70(C10567d70 c10567d70, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44656f = c10567d70;
        this.f44657g = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10893f70(this.f44656f, this.f44657g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10893f70) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ArrayList m32192g;
        C10567d70 c10567d70 = this.f44656f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        int i = 0;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = C10567d70.f43099c;
            List m28733f = C10567d70.m28733f(c10567d70.m28735e());
            Set m28731b = C10567d70.m28731b(c10567d70, m28733f, currentTimeMillis);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m28733f) {
                if (!m28731b.contains(((C6618gH) obj2).f45494a)) {
                    arrayList.add(obj2);
                }
            }
            C10567d70.m28732c(c10567d70, arrayList, currentTimeMillis);
            C7597lH c7597lH = C7597lH.f51452a;
            long j = this.f44657g;
            C7665mH c7665mH = c10567d70.f43101b;
            c7597lH.getClass();
            m32192g = C7597lH.m32192g(m28733f, currentTimeMillis, j, c7665mH);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            GD0.m2539u(th, new StringBuilder("FileLogStore: deleteUnrecognizedEntries failed: "), null);
        }
        if (m32192g.isEmpty()) {
            PS0.m5634a("FileLogStore: no unrecognized files to purge in " + c10567d70.m28735e().getPath(), null);
            return new Integer(0);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = m32192g.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            C6618gH c6618gH = (C6618gH) it.next();
            File m28735e = c10567d70.m28735e();
            String str = c6618gH.f45494a;
            if (new File(m28735e, str).delete()) {
                i3++;
                arrayList2.add(str);
            } else {
                PS0.m5640g("FileLogStore: failed to purge unrecognized file " + str, null);
            }
        }
        PS0.m5636c("FileLogStore: purged " + i3 + " unrecognized file(s) in " + c10567d70.m28735e().getPath() + ": " + arrayList2, null);
        i = i3;
        return new Integer(i);
    }
}
