package p000;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AU1 extends AbstractC9958Ye0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AU1(InterfaceC7602lM interfaceC7602lM, AU1 au1, InterfaceC1368Ud interfaceC1368Ud, C12352o41 c12352o41, int i, IX1 ix1) {
        super(i, interfaceC1368Ud, interfaceC7602lM, au1, c12352o41, ix1);
        if (interfaceC7602lM == null) {
            m184t0(0);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m184t0(1);
            throw null;
        }
        if (c12352o41 == null) {
            m184t0(2);
            throw null;
        }
        if (i == 0) {
            m184t0(3);
            throw null;
        }
        if (ix1 != null) {
        } else {
            m184t0(4);
            throw null;
        }
    }

    /* renamed from: S0 */
    public static AU1 m183S0(AbstractC0935O abstractC0935O, C12352o41 c12352o41, int i, IX1 ix1) {
        C1305Td c1305Td = W81.f16751c;
        if (abstractC0935O == null) {
            m184t0(5);
            throw null;
        }
        if (c12352o41 == null) {
            m184t0(7);
            throw null;
        }
        if (i == 0) {
            m184t0(8);
            throw null;
        }
        if (ix1 != null) {
            return new AU1(abstractC0935O, null, c1305Td, c12352o41, i, ix1);
        }
        m184t0(9);
        throw null;
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m184t0(int i) {
        String str = (i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 23 || i == 24 || i == 29 || i == 30) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 13 || i == 18 || i == 23) {
            objArr[1] = "initialize";
        } else if (i == 24) {
            objArr[1] = "getOriginal";
        } else if (i == 29) {
            objArr[1] = "copy";
        } else if (i != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 23 && i != 24 && i != 29 && i != 30) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.AbstractC9958Ye0
    /* renamed from: J0 */
    public AbstractC9958Ye0 mo186J0(int i, InterfaceC1368Ud interfaceC1368Ud, InterfaceC7602lM interfaceC7602lM, InterfaceC9850We0 interfaceC9850We0, C12352o41 c12352o41, IX1 ix1) {
        if (interfaceC7602lM == null) {
            m184t0(25);
            throw null;
        }
        if (i == 0) {
            m184t0(26);
            throw null;
        }
        if (interfaceC1368Ud == null) {
            m184t0(27);
            throw null;
        }
        AU1 au1 = (AU1) interfaceC9850We0;
        if (c12352o41 == null) {
            c12352o41 = getName();
        }
        return new AU1(interfaceC7602lM, au1, interfaceC1368Ud, c12352o41, i, ix1);
    }

    @Override // p000.AbstractC7800oM, p000.AbstractC7670mM, p000.InterfaceC7602lM, p000.InterfaceC9850We0, p000.InterfaceC7703mt, p000.InterfaceC7564kt
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final AU1 mo191a() {
        AU1 au1 = (AU1) super.mo191a();
        if (au1 != null) {
            return au1;
        }
        m184t0(24);
        throw null;
    }

    @Override // p000.AbstractC9958Ye0
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public final AU1 mo187M0(C11251hK0 c11251hK0, C11251hK0 c11251hK02, List list, List list2, List list3, AbstractC13206tI0 abstractC13206tI0, N01 n01, C0621JR c0621jr) {
        if (list == null) {
            m184t0(14);
            throw null;
        }
        if (list2 == null) {
            m184t0(15);
            throw null;
        }
        if (list3 == null) {
            m184t0(16);
            throw null;
        }
        if (c0621jr != null) {
            return mo190V0(c11251hK0, c11251hK02, list, list2, list3, abstractC13206tI0, n01, c0621jr, null);
        }
        m184t0(17);
        throw null;
    }

    /* renamed from: V0 */
    public AU1 mo190V0(C11251hK0 c11251hK0, C11251hK0 c11251hK02, List list, List list2, List list3, AbstractC13206tI0 abstractC13206tI0, N01 n01, C0621JR c0621jr, Map map) {
        if (list == null) {
            m184t0(19);
            throw null;
        }
        if (list2 == null) {
            m184t0(20);
            throw null;
        }
        if (list3 == null) {
            m184t0(21);
            throw null;
        }
        if (c0621jr == null) {
            m184t0(22);
            throw null;
        }
        super.mo187M0(c11251hK0, c11251hK02, list, list2, list3, abstractC13206tI0, n01, c0621jr);
        if (map != null && !map.isEmpty()) {
            this.f18715D = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // p000.AbstractC9958Ye0, p000.InterfaceC9850We0
    /* renamed from: m0 */
    public InterfaceC9796Ve0 mo192m0() {
        return m8661N0(Qg2.f12593b);
    }
}
