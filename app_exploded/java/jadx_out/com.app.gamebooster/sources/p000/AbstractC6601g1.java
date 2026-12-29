package p000;

/* renamed from: g1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6601g1 extends AbstractC7864p2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6601g1(V02 v02, InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, Rl2 rl2, boolean z, int i, V81 v81) {
        super(v02, interfaceC7602lM, interfaceC1368Ud, c12352o41, rl2, z, i, v81);
        if (v02 == null) {
            m29683t0(0);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m29683t0(1);
            throw null;
        }
        if (v81 != null) {
        } else {
            m29683t0(6);
            throw null;
        }
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m29683t0(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p000.AbstractC7670mM, p000.AbstractC0000A
    public final String toString() {
        String str = "";
        String str2 = this.f54533g ? "reified " : "";
        if (mo1944s() != Rl2.f13333c) {
            str = mo1944s() + " ";
        }
        return str2 + str + getName();
    }
}
