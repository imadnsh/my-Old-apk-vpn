package p000;

import com.ironsource.C5126m4;

/* renamed from: mM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7670mM extends AbstractC0000A implements InterfaceC7602lM {

    /* renamed from: c */
    public final C12352o41 f52358c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7670mM(InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41) {
        super(interfaceC1368Ud);
        if (interfaceC1368Ud == null) {
            m32450t0(0);
            throw null;
        }
        if (c12352o41 == null) {
            m32450t0(1);
            throw null;
        }
        this.f52358c = c12352o41;
    }

    /* renamed from: F0 */
    public static String m32449F0(InterfaceC7602lM interfaceC7602lM) {
        try {
            String str = C0095BR.f1060e.m597w(interfaceC7602lM) + C5126m4.j.f36037d + interfaceC7602lM.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC7602lM)) + C5126m4.j.f36039e;
            if (str != null) {
                return str;
            }
            m32450t0(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC7602lM.getClass().getSimpleName() + " " + interfaceC7602lM.getName();
            if (str2 != null) {
                return str2;
            }
            m32450t0(6);
            throw null;
        }
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m32450t0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                objArr[2] = "toString";
            } else if (i != 5 && i != 6) {
                objArr[2] = "<init>";
            }
        }
        String format = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: a */
    public InterfaceC7602lM mo191a() {
        return this;
    }

    @Override // p000.InterfaceC7602lM
    public final C12352o41 getName() {
        C12352o41 c12352o41 = this.f52358c;
        if (c12352o41 != null) {
            return c12352o41;
        }
        m32450t0(2);
        throw null;
    }

    @Override // p000.AbstractC0000A
    public String toString() {
        return m32449F0(this);
    }
}
