package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: dM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C10603dM0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f43316a;

    /* renamed from: b */
    public final /* synthetic */ C11092gM0 f43317b;

    public /* synthetic */ C10603dM0(C11092gM0 c11092gM0, int i) {
        this.f43316a = i;
        this.f43317b = c11092gM0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f43316a) {
            case 0:
                EL0 el0 = (EL0) this.f43317b.f45552a.invoke();
                int mo1852a = el0.mo1852a();
                int i = 0;
                while (true) {
                    if (i >= mo1852a) {
                        i = -1;
                    } else if (!el0.mo1856e(i).equals(obj)) {
                        i++;
                    }
                }
                return Integer.valueOf(i);
            default:
                int intValue = ((Integer) obj).intValue();
                C11092gM0 c11092gM0 = this.f43317b;
                EL0 el02 = (EL0) c11092gM0.f45552a.invoke();
                if (intValue < 0 || intValue >= el02.mo1852a()) {
                    StringBuilder m4814u = AbstractC9327Mm1.m4814u(intValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    m4814u.append(el02.mo1852a());
                    m4814u.append(')');
                    AbstractC13634vw0.m35244a(m4814u.toString());
                }
                AbstractC13263th0.m34687G(c11092gM0.getCoroutineScope(), null, null, new C10929fM0(c11092gM0, intValue, null), 3);
                return Boolean.TRUE;
        }
    }
}
