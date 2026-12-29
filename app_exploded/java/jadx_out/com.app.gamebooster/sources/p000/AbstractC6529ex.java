package p000;

/* renamed from: ex */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6529ex extends AbstractC0935O {

    /* renamed from: e */
    public final InterfaceC7602lM f44488e;

    /* renamed from: f */
    public final IX1 f44489f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6529ex(V02 v02, InterfaceC7602lM interfaceC7602lM, C12352o41 c12352o41, IX1 ix1) {
        super(v02, c12352o41);
        if (v02 == null) {
            m29221R(0);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m29221R(1);
            throw null;
        }
        if (c12352o41 == null) {
            m29221R(2);
            throw null;
        }
        this.f44488e = interfaceC7602lM;
        this.f44489f = ix1;
    }

    /* renamed from: R */
    public static /* synthetic */ void m29221R(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i == 2) {
            objArr[0] = "name";
        } else if (i == 3) {
            objArr[0] = "source";
        } else if (i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        InterfaceC7602lM interfaceC7602lM = this.f44488e;
        if (interfaceC7602lM != null) {
            return interfaceC7602lM;
        }
        m29221R(4);
        throw null;
    }

    @Override // p000.InterfaceC7733nM
    public final IX1 getSource() {
        IX1 ix1 = this.f44489f;
        if (ix1 != null) {
            return ix1;
        }
        m29221R(5);
        throw null;
    }

    @Override // p000.QY0
    public boolean isExternal() {
        return false;
    }
}
