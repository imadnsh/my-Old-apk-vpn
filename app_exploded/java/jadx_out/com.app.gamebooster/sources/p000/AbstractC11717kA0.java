package p000;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;

/* renamed from: kA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11717kA0 {

    /* renamed from: a */
    public static final C0621JR f50671a;

    /* renamed from: b */
    public static final C0621JR f50672b;

    /* renamed from: c */
    public static final C0621JR f50673c;

    /* renamed from: d */
    public static final HashMap f50674d;

    static {
        WA0 wa0 = WA0.f16778d;
        C0621JR c0621jr = new C0621JR(wa0, 9);
        f50671a = c0621jr;
        YA0 ya0 = YA0.f18320d;
        C0621JR c0621jr2 = new C0621JR(ya0, 10);
        f50672b = c0621jr2;
        XA0 xa0 = XA0.f17492d;
        C0621JR c0621jr3 = new C0621JR(xa0, 11);
        f50673c = c0621jr3;
        HashMap hashMap = new HashMap();
        f50674d = hashMap;
        hashMap.put(wa0, c0621jr);
        hashMap.put(ya0, c0621jr2);
        hashMap.put(xa0, c0621jr3);
    }

    /* renamed from: a */
    public static /* synthetic */ void m31886a(int i) {
        String str = (i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = Constants.MessagePayloadKeys.FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i == 5 || i == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i == 2 || i == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i != 5 && i != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String format = String.format(str, objArr);
        if (i != 5 && i != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: b */
    public static boolean m31887b(DD1 dd1, InterfaceC7953qM interfaceC7953qM, InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM == null) {
            m31886a(1);
            throw null;
        }
        int i = AbstractC0420GR.f4973a;
        if (m31888c(interfaceC7953qM instanceof InterfaceC7703mt ? AbstractC0420GR.m2617s((InterfaceC7703mt) interfaceC7953qM) : interfaceC7953qM, interfaceC7602lM)) {
            return true;
        }
        return AbstractC0696KR.f7908c.m3796a(dd1, interfaceC7953qM, interfaceC7602lM);
    }

    /* renamed from: c */
    public static boolean m31888c(InterfaceC7953qM interfaceC7953qM, InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7953qM == null) {
            m31886a(2);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m31886a(3);
            throw null;
        }
        InterfaceC9753Uj1 interfaceC9753Uj1 = (InterfaceC9753Uj1) AbstractC0420GR.m2607i(interfaceC7953qM, InterfaceC9753Uj1.class, false);
        InterfaceC9753Uj1 interfaceC9753Uj12 = (InterfaceC9753Uj1) AbstractC0420GR.m2607i(interfaceC7602lM, InterfaceC9753Uj1.class, false);
        return (interfaceC9753Uj12 == null || interfaceC9753Uj1 == null || !((AbstractC9807Vj1) interfaceC9753Uj1).f16453f.equals(((AbstractC9807Vj1) interfaceC9753Uj12).f16453f)) ? false : true;
    }
}
