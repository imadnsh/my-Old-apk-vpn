package p000;

import android.view.autofill.AutofillValue;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: xG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8426xG implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f60247a;

    /* renamed from: b */
    public final /* synthetic */ C8558zG f60248b;

    public /* synthetic */ C8426xG(C8558zG c8558zG, int i) {
        this.f60247a = i;
        this.f60248b = c8558zG;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f60247a;
        boolean z = false;
        C8558zG c8558zG = this.f60248b;
        switch (i) {
            case 0:
                C9433Ol1 c9433Ol1 = c8558zG.f61727e.f44066t;
                Boolean bool = Boolean.TRUE;
                c9433Ol1.setValue(bool);
                c8558zG.f61727e.f44065s.setValue(bool);
                C10768eN0 c10768eN0 = c8558zG.f61727e;
                AutofillValue autofillValue = ((C8483y9) obj).f60947a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                AbstractC10379bz0.m10863o(textValue, "null cannot be cast to non-null type kotlin.String");
                C8558zG.m36301u0(c10768eN0, (String) textValue, c8558zG.f61728f);
                return bool;
            case 1:
                List list = (List) obj;
                if (c8558zG.f61727e.m29106d() != null) {
                    C10901f92 m29106d = c8558zG.f61727e.m29106d();
                    AbstractC10379bz0.m10862n(m29106d);
                    list.add(m29106d.f44681a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                C8558zG.m36301u0(c8558zG.f61727e, ((C8380wd) obj).f59823b, c8558zG.f61728f);
                return Boolean.TRUE;
            default:
                C8380wd c8380wd = (C8380wd) obj;
                if (c8558zG.f61728f) {
                    R82 r82 = c8558zG.f61727e.f44051e;
                    if (r82 != null) {
                        List m7484S = Uv2.m7484S(new C10733e80(), new C0078BA(c8380wd, 1));
                        C10768eN0 c10768eN02 = c8558zG.f61727e;
                        C11197gz2 c11197gz2 = c10768eN02.f44050d;
                        C7459jG c7459jG = c10768eN02.f44068v;
                        B82 m29961j = c11197gz2.m29961j(m7484S);
                        r82.m6251a(null, m29961j);
                        c7459jG.invoke(m29961j);
                    } else {
                        B82 b82 = c8558zG.f61726d;
                        String str = b82.f882a.f59823b;
                        long j = b82.f883b;
                        int i2 = C13512v92.f58876c;
                        String obj2 = AbstractC13814x12.m35609U0(str, (int) (j >> 32), (int) (j & 4294967295L), c8380wd).toString();
                        int length = c8380wd.f59823b.length() + ((int) (c8558zG.f61726d.f883b >> 32));
                        c8558zG.f61727e.f44068v.invoke(new B82(obj2, AbstractC10369bv2.m10785g(length, length), 4));
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ C8426xG(C8558zG c8558zG, YP1 yp1) {
        this.f60247a = 3;
        this.f60248b = c8558zG;
    }
}
