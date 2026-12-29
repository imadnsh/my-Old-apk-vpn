package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YT1 {

    /* renamed from: a */
    public final String f18591a;

    /* renamed from: b */
    public final ArrayList f18592b = new ArrayList();

    /* renamed from: c */
    public Pair f18593c = new Pair("V", null);

    public YT1(C11250hJ1 c11250hJ1, String str, String str2) {
        this.f18591a = str2;
    }

    /* renamed from: a */
    public final void m8623a(String str, RA0... ra0Arr) {
        C13262tg2 c13262tg2;
        AbstractC10379bz0.m10865q(str, "type");
        if (ra0Arr.length == 0) {
            c13262tg2 = null;
        } else {
            C7755ni c7755ni = new C7755ni(new C1399V7(ra0Arr, 19), 1);
            int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(c7755ni, 10));
            if (m29786e0 < 16) {
                m29786e0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
            Iterator it = c7755ni.iterator();
            while (true) {
                C0363FX c0363fx = (C0363FX) it;
                if (!c0363fx.f4295b.hasNext()) {
                    break;
                }
                C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
                linkedHashMap.put(Integer.valueOf(c9018Gu0.f5343a), (RA0) c9018Gu0.f5344b);
            }
            c13262tg2 = new C13262tg2(linkedHashMap);
        }
        this.f18592b.add(new Pair(str, c13262tg2));
    }

    /* renamed from: b */
    public final void m8624b(EnumC12215nD0 enumC12215nD0) {
        AbstractC10379bz0.m10865q(enumC12215nD0, "type");
        String m32650c = enumC12215nD0.m32650c();
        AbstractC10379bz0.m10864p(m32650c, "getDesc(...)");
        this.f18593c = new Pair(m32650c, null);
    }

    /* renamed from: c */
    public final void m8625c(String str, RA0... ra0Arr) {
        AbstractC10379bz0.m10865q(str, "type");
        C7755ni c7755ni = new C7755ni(new C1399V7(ra0Arr, 19), 1);
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(c7755ni, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = c7755ni.iterator();
        while (true) {
            C0363FX c0363fx = (C0363FX) it;
            if (!c0363fx.f4295b.hasNext()) {
                this.f18593c = new Pair(str, new C13262tg2(linkedHashMap));
                return;
            } else {
                C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
                linkedHashMap.put(Integer.valueOf(c9018Gu0.f5343a), (RA0) c9018Gu0.f5344b);
            }
        }
    }
}
