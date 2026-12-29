package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: vC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C13519vC0 extends AbstractC6404d1 {

    /* renamed from: f */
    public final C10908fC0 f58896f;

    /* renamed from: g */
    public final AQ1 f58897g;

    /* renamed from: h */
    public int f58898h;

    /* renamed from: i */
    public boolean f58899i;

    public /* synthetic */ C13519vC0(AbstractC13190tB0 abstractC13190tB0, C10908fC0 c10908fC0, String str, int i) {
        this(abstractC13190tB0, c10908fC0, (i & 4) != 0 ? null : str, (AQ1) null);
    }

    @Override // p000.AbstractC6404d1, p000.InterfaceC0415GM
    /* renamed from: C */
    public final boolean mo2179C() {
        return !this.f58899i && super.mo2179C();
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: R */
    public String mo28643R(AQ1 aq1, int i) {
        Object obj;
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC13190tB0 abstractC13190tB0 = this.f42976c;
        LV1.m4358N(abstractC13190tB0, aq1);
        String mo110f = aq1.mo110f(i);
        if (this.f42978e.f3198h && !mo28645T().f44791a.keySet().contains(mo110f)) {
            AbstractC10379bz0.m10865q(abstractC13190tB0, "<this>");
            C13893xZ1 c13893xZ1 = abstractC13190tB0.f57603c;
            C8364wN c8364wN = LV1.f8722h;
            C1401V9 c1401v9 = new C1401V9(15, aq1, abstractC13190tB0);
            c13893xZ1.getClass();
            Object m35802S = c13893xZ1.m35802S(aq1, c8364wN);
            if (m35802S == null) {
                m35802S = c1401v9.invoke();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c13893xZ1.f60442b;
                Object obj2 = concurrentHashMap.get(aq1);
                if (obj2 == null) {
                    obj2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(aq1, obj2);
                }
                ((Map) obj2).put(c8364wN, m35802S);
            }
            Map map = (Map) m35802S;
            Iterator it = mo28645T().f44791a.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer num = (Integer) map.get((String) obj);
                if (num != null && num.intValue() == i) {
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return mo110f;
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C10908fC0 mo28645T() {
        return this.f58896f;
    }

    @Override // p000.AbstractC6404d1, p000.InterfaceC7519kC
    /* renamed from: b */
    public void mo2186b(AQ1 aq1) {
        Set m32220t0;
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        EB0 eb0 = this.f42978e;
        if (eb0.f3192b || (aq1.mo106b() instanceof AbstractC11169gq1)) {
            return;
        }
        AbstractC13190tB0 abstractC13190tB0 = this.f42976c;
        LV1.m4358N(abstractC13190tB0, aq1);
        if (eb0.f3198h) {
            Set m7520o = Uv2.m7520o(aq1);
            AbstractC10379bz0.m10865q(abstractC13190tB0, "<this>");
            Map map = (Map) abstractC13190tB0.f57603c.m35802S(aq1, LV1.f8722h);
            Set keySet = map != null ? map.keySet() : null;
            if (keySet == null) {
                keySet = C13972y00.f60869a;
            }
            m32220t0 = AbstractC11920lS1.m32220t0(m7520o, keySet);
        } else {
            m32220t0 = Uv2.m7520o(aq1);
        }
        for (String str : mo28645T().f44791a.keySet()) {
            if (!m32220t0.contains(str) && !AbstractC10379bz0.m10859k(str, this.f42977d)) {
                String c10908fC0 = mo28645T().toString();
                AbstractC10379bz0.m10865q(str, "key");
                AbstractC10379bz0.m10865q(c10908fC0, "input");
                StringBuilder m4597n = AbstractC0804Lz.m4597n("Encountered an unknown key '", str, "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                m4597n.append((Object) C10987fk0.m29554a0(-1, c10908fC0));
                throw C10987fk0.m29561e(-1, m4597n.toString());
            }
        }
    }

    @Override // p000.AbstractC6404d1, p000.InterfaceC0415GM
    /* renamed from: c */
    public final InterfaceC7519kC mo2187c(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AQ1 aq12 = this.f58897g;
        if (aq1 != aq12) {
            return super.mo2187c(aq1);
        }
        OB0 m28632G = m28632G();
        String mo113i = aq12.mo113i();
        if (m28632G instanceof C10908fC0) {
            String str = this.f42977d;
            return new C13519vC0(this.f42976c, (C10908fC0) m28632G, str, aq12);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        JF1 jf1 = IF1.f6249a;
        sb.append(jf1.mo3768b(C10908fC0.class).mo8168i());
        sb.append(", but had ");
        sb.append(jf1.mo3768b(m28632G.getClass()).mo8168i());
        sb.append(" as the serialized body of ");
        sb.append(mo113i);
        sb.append(" at element: ");
        sb.append(m28647V());
        throw C10987fk0.m29563f(m28632G.toString(), sb.toString(), -1);
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: n */
    public OB0 mo28650n(String str) {
        AbstractC10379bz0.m10865q(str, "tag");
        return (OB0) AbstractC10949fW0.m29435h0(str, mo28645T());
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: x */
    public int mo4084x(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        while (this.f58898h < aq1.mo109e()) {
            int i = this.f58898h;
            this.f58898h = i + 1;
            String m28644S = m28644S(aq1, i);
            int i2 = this.f58898h - 1;
            this.f58899i = false;
            if (!mo28645T().containsKey(m28644S)) {
                boolean z = (this.f42976c.f57601a.f3195e || aq1.mo114j(i2) || !aq1.mo112h(i2).mo107c()) ? false : true;
                this.f58899i = z;
                if (z) {
                }
            }
            this.f42978e.getClass();
            return i2;
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13519vC0(AbstractC13190tB0 abstractC13190tB0, C10908fC0 c10908fC0, String str, AQ1 aq1) {
        super(abstractC13190tB0, str);
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10865q(c10908fC0, "value");
        this.f58896f = c10908fC0;
        this.f58897g = aq1;
    }
}
