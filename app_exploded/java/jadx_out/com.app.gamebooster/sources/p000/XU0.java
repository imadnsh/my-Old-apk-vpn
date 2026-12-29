package p000;

import androidx.media3.common.C1848C;
import io.sentry.android.core.anr.C6941f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class XU0 implements InterfaceC12136mm2 {

    /* renamed from: a */
    public final long f17696a;

    /* renamed from: b */
    public long f17697b;

    /* renamed from: c */
    public final Object f17698c;

    public XU0(List list) {
        this.f17698c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6941f c6941f = (C6941f) it.next();
            if (c6941f != null) {
                ((ArrayList) this.f17698c).add(c6941f);
            }
        }
        Collections.sort((ArrayList) this.f17698c);
        if (((ArrayList) this.f17698c).isEmpty()) {
            this.f17696a = 0L;
            this.f17697b = 0L;
        } else {
            this.f17696a = ((C6941f) ((ArrayList) this.f17698c).get(0)).f47903b;
            this.f17697b = ((C6941f) AbstractC8323vk.m35196g(1, (ArrayList) this.f17698c)).f47903b + 10000;
        }
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: a */
    public boolean mo5002a() {
        return true;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: b */
    public long mo5003b(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return Long.MAX_VALUE;
    }

    /* renamed from: c */
    public synchronized Object m8214c(Object obj) {
        WU0 wu0;
        wu0 = (WU0) ((LinkedHashMap) this.f17698c).get(obj);
        return wu0 != null ? wu0.f16959a : null;
    }

    /* renamed from: d */
    public int mo8215d(Object obj) {
        return 1;
    }

    /* renamed from: e */
    public void mo6157e(Object obj, Object obj2) {
    }

    /* renamed from: f */
    public synchronized Object m8216f(Object obj, Object obj2) {
        int mo8215d = mo8215d(obj2);
        long j = mo8215d;
        if (j >= this.f17696a) {
            mo6157e(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f17697b += j;
        }
        WU0 wu0 = (WU0) ((LinkedHashMap) this.f17698c).put(obj, obj2 == null ? null : new WU0(obj2, mo8215d));
        if (wu0 != null) {
            this.f17697b -= wu0.f16960b;
            if (!wu0.f16959a.equals(obj2)) {
                mo6157e(obj, wu0.f16959a);
            }
        }
        m8219j(this.f17696a);
        return wu0 != null ? wu0.f16959a : null;
    }

    /* renamed from: g */
    public long m8217g(long j) {
        long j2 = j + this.f17697b;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.f17696a;
        EnumC10104aH1 enumC10104aH1 = EnumC10104aH1.f19924a;
        return j2 - ((j2 / j3) * j3);
    }

    /* renamed from: h */
    public AbstractC7902pd m8218h(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        long j2 = this.f17697b;
        long j3 = j + j2;
        long j4 = this.f17696a;
        return j3 > j4 ? ((InterfaceC12465om2) this.f17698c).mo251q(j4 - j2, abstractC7902pd, abstractC7902pd3, abstractC7902pd2) : abstractC7902pd2;
    }

    /* renamed from: j */
    public synchronized void m8219j(long j) {
        while (this.f17697b > j) {
            Iterator it = ((LinkedHashMap) this.f17698c).entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            WU0 wu0 = (WU0) entry.getValue();
            this.f17697b -= wu0.f16960b;
            Object key = entry.getKey();
            it.remove();
            mo6157e(key, wu0.f16959a);
        }
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((InterfaceC12465om2) this.f17698c).mo251q(m8217g(j), abstractC7902pd, abstractC7902pd2, m8218h(j, abstractC7902pd, abstractC7902pd3, abstractC7902pd2));
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        return ((InterfaceC12465om2) this.f17698c).mo254t(m8217g(j), abstractC7902pd, abstractC7902pd2, m8218h(j, abstractC7902pd, abstractC7902pd3, abstractC7902pd2));
    }

    public XU0(long j) {
        this.f17698c = new LinkedHashMap(100, 0.75f, true);
        this.f17696a = j;
    }

    public XU0(long j, long j2, Date date) {
        this.f17696a = j;
        this.f17697b = j2;
        this.f17698c = date;
    }

    public XU0(InterfaceC12465om2 interfaceC12465om2, long j) {
        EnumC10104aH1 enumC10104aH1 = EnumC10104aH1.f19924a;
        this.f17698c = interfaceC12465om2;
        this.f17696a = (interfaceC12465om2.mo246k() + interfaceC12465om2.mo244i()) * C1848C.MICROS_PER_SECOND;
        this.f17697b = j * C1848C.MICROS_PER_SECOND;
    }
}
