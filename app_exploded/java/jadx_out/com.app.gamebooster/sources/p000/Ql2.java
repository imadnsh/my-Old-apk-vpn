package p000;

import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Ql2 extends AbstractC7800oM implements Pl2 {

    /* renamed from: f */
    public AbstractC13206tI0 f12659f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ql2(InterfaceC7602lM interfaceC7602lM, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, AbstractC13206tI0 abstractC13206tI0, IX1 ix1) {
        super(interfaceC7602lM, interfaceC1368Ud, c12352o41, ix1);
        if (interfaceC7602lM == null) {
            m6094t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m6094t0(1);
            throw null;
        }
        if (c12352o41 == null) {
            m6094t0(2);
            throw null;
        }
        if (ix1 == null) {
            m6094t0(3);
            throw null;
        }
        this.f12659f = abstractC13206tI0;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m6094t0(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(format);
            default:
                throw new IllegalArgumentException(format);
        }
    }

    /* renamed from: E */
    public C11251hK0 mo896E() {
        return null;
    }

    /* renamed from: I */
    public C11251hK0 mo899I() {
        return null;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: X */
    public boolean mo4879X() {
        return false;
    }

    public AbstractC13206tI0 getReturnType() {
        AbstractC13206tI0 type = getType();
        if (type != null) {
            return type;
        }
        m6094t0(10);
        throw null;
    }

    @Override // p000.AbstractC0000A, p000.DD1
    public final AbstractC13206tI0 getType() {
        AbstractC13206tI0 abstractC13206tI0 = this.f12659f;
        if (abstractC13206tI0 != null) {
            return abstractC13206tI0;
        }
        m6094t0(4);
        throw null;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m6094t0(8);
        throw null;
    }

    @Override // p000.InterfaceC7564kt
    /* renamed from: z */
    public final List mo1413z() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m6094t0(6);
        throw null;
    }
}
