package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: sx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8136sx extends AbstractC1001P {

    /* renamed from: c */
    public final AbstractC12343o11 f57384c;

    /* renamed from: d */
    public final List f57385d;

    /* renamed from: e */
    public final Collection f57386e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8136sx(AbstractC12343o11 abstractC12343o11, List list, Collection collection, V02 v02) {
        super(v02);
        if (list == null) {
            m34494l(1);
            throw null;
        }
        if (collection == null) {
            m34494l(2);
            throw null;
        }
        if (v02 == null) {
            m34494l(3);
            throw null;
        }
        this.f57384c = abstractC12343o11;
        this.f57385d = Collections.unmodifiableList(new ArrayList(list));
        this.f57386e = Collections.unmodifiableCollection(collection);
    }

    /* renamed from: l */
    public static /* synthetic */ void m34494l(int i) {
        String str = (i == 4 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6 || i == 7) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i == 4) {
            objArr[1] = "getParameters";
        } else if (i == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return true;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: f */
    public final Collection mo6451f() {
        Collection collection = this.f57386e;
        if (collection != null) {
            return collection;
        }
        m34494l(6);
        throw null;
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        List list = this.f57385d;
        if (list != null) {
            return list;
        }
        m34494l(4);
        throw null;
    }

    @Override // p000.AbstractC7582l2
    /* renamed from: h */
    public final V81 mo6452h() {
        return V81.f16071l;
    }

    @Override // p000.AbstractC1001P
    /* renamed from: m */
    public final InterfaceC6464dx mo1043c() {
        AbstractC12343o11 abstractC12343o11 = this.f57384c;
        if (abstractC12343o11 != null) {
            return abstractC12343o11;
        }
        m34494l(5);
        throw null;
    }

    public final String toString() {
        return AbstractC0420GR.m2605g(this.f57384c).f14001a;
    }
}
