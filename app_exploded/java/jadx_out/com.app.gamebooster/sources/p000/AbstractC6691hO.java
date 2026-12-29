package p000;

/* renamed from: hO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6691hO {

    /* renamed from: a */
    public static final InterfaceC0160CQ f46244a;

    static {
        String str;
        InterfaceC0160CQ interfaceC0160CQ;
        int i = U42.f15168a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            C12780qj0 c12780qj0 = AbstractC11925lV0.f51611a;
            C12780qj0 c12780qj02 = c12780qj0.f55730e;
            interfaceC0160CQ = c12780qj0;
            if (c12780qj0 == null) {
                interfaceC0160CQ = RunnableC6625gO.f45570i;
            }
        } else {
            interfaceC0160CQ = RunnableC6625gO.f45570i;
        }
        f46244a = interfaceC0160CQ;
    }
}
