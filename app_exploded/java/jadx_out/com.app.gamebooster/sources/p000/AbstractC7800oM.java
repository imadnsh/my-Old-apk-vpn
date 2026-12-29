package p000;

/* renamed from: oM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7800oM extends AbstractC7670mM implements InterfaceC7733nM {

    /* renamed from: d */
    public final InterfaceC7602lM f53929d;

    /* renamed from: e */
    public final IX1 f53930e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7800oM(InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, IX1 ix1) {
        super(interfaceC1368Ud, c12352o41);
        if (interfaceC7602lM == null) {
            m32962t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m32962t0(1);
            throw null;
        }
        if (c12352o41 == null) {
            m32962t0(2);
            throw null;
        }
        if (ix1 == null) {
            m32962t0(3);
            throw null;
        }
        this.f53929d = interfaceC7602lM;
        this.f53930e = ix1;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m32962t0(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: G0 */
    public InterfaceC7733nM mo191a() {
        return this;
    }

    /* renamed from: f */
    public InterfaceC7602lM mo521f() {
        InterfaceC7602lM interfaceC7602lM = this.f53929d;
        if (interfaceC7602lM != null) {
            return interfaceC7602lM;
        }
        m32962t0(5);
        throw null;
    }

    public IX1 getSource() {
        IX1 ix1 = this.f53930e;
        if (ix1 != null) {
            return ix1;
        }
        m32962t0(6);
        throw null;
    }
}
