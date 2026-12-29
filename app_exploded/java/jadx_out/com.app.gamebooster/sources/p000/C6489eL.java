package p000;

import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: eL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6489eL extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f44022i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC1023PL f44023j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6489eL(InterfaceC1023PL interfaceC1023PL, int i) {
        super(1);
        this.f44022i = i;
        this.f44023j = interfaceC1023PL;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f44022i) {
            case 0:
                int i = ((C0770LU) obj).f8702a;
                C1090QL c1090ql = (C1090QL) this.f44023j;
                Long m6003b = c1090ql.m6003b();
                if (m6003b != null) {
                    c1090ql.m6004c(c1090ql.f12410b.mo29856a(m6003b.longValue()).f50450e);
                }
                c1090ql.f12414f.setValue(new C0770LU(i));
                return Ti2.f14964a;
            case 1:
                Long l = (Long) obj;
                C1090QL c1090ql2 = (C1090QL) this.f44023j;
                C9433Ol1 c9433Ol1 = c1090ql2.f12413e;
                C8754Bx0 c8754Bx0 = c1090ql2.f12409a;
                if (l != null) {
                    C6525et m30134c = c1090ql2.f12410b.m30134c(l.longValue());
                    int i2 = m30134c.f44444a;
                    if (!c8754Bx0.m941h(i2)) {
                        throw new IllegalArgumentException(("The provided date's year (" + i2 + ") is out of the years range of " + c8754Bx0 + FilenameUtils.EXTENSION_SEPARATOR).toString());
                    }
                    c9433Ol1.setValue(m30134c);
                } else {
                    c9433Ol1.setValue(null);
                }
                return Ti2.f14964a;
            default:
                ((C1090QL) this.f44023j).m6004c(((Number) obj).longValue());
                return Ti2.f14964a;
        }
    }
}
