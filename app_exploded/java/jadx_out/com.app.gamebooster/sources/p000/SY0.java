package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SY0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f13965a;

    /* renamed from: b */
    public final Object f13966b;

    /* renamed from: c */
    public final Object f13967c;

    /* renamed from: d */
    public final int f13968d;

    public SY0(BF0 bf0, int i, Lazy lazy) {
        this.f13965a = 2;
        this.f13966b = bf0;
        this.f13968d = i;
        this.f13967c = lazy;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Type type;
        switch (this.f13965a) {
            case 0:
                VY0 vy0 = (VY0) this.f13966b;
                AbstractC0200D1 abstractC0200D1 = (AbstractC0200D1) this.f13967c;
                BL0 bl0 = vy0.f16319a;
                AbstractC0392G m7665a = vy0.m7665a((InterfaceC7602lM) bl0.f989c);
                List m34825u1 = m7665a != null ? AbstractC8207tz.m34825u1(((InterfaceC0107Bd) ((C0834MR) bl0.f987a).f9338e).mo4451f(m7665a, abstractC0200D1, this.f13968d)) : null;
                return m34825u1 == null ? C12994s00.f56619a : m34825u1;
            case 1:
                VY0 vy02 = (VY0) this.f13966b;
                AbstractC0200D1 abstractC0200D12 = (AbstractC0200D1) this.f13967c;
                BL0 bl02 = vy02.f16319a;
                AbstractC0392G m7665a2 = vy02.m7665a((InterfaceC7602lM) bl02.f989c);
                List mo4458y = m7665a2 != null ? ((InterfaceC0107Bd) ((C0834MR) bl02.f987a).f9338e).mo4458y(m7665a2, abstractC0200D12, this.f13968d) : null;
                return mo4458y == null ? C12994s00.f56619a : mo4458y;
            default:
                BF0 bf0 = (BF0) this.f13966b;
                HF1 hf1 = bf0.f929b;
                Type type2 = hf1 != null ? (Type) hf1.invoke() : null;
                if (type2 instanceof Class) {
                    Class cls = (Class) type2;
                    Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    AbstractC10379bz0.m10862n(componentType);
                    return componentType;
                }
                boolean z = type2 instanceof GenericArrayType;
                int i = this.f13968d;
                if (z) {
                    if (i == 0) {
                        Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                        AbstractC10379bz0.m10862n(genericComponentType);
                        return genericComponentType;
                    }
                    throw new C12554pI0("Array type has been queried for a non-0th argument: " + bf0);
                }
                if (!(type2 instanceof ParameterizedType)) {
                    throw new C12554pI0("Non-generic type has been queried for arguments: " + bf0);
                }
                Type type3 = (Type) ((List) this.f13967c.getValue()).get(i);
                if (!(type3 instanceof WildcardType)) {
                    return type3;
                }
                WildcardType wildcardType = (WildcardType) type3;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                AbstractC10379bz0.m10864p(lowerBounds, "getLowerBounds(...)");
                Type type4 = (Type) AbstractC7626li.m32304w0(lowerBounds);
                if (type4 == null) {
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
                    type = (Type) AbstractC7626li.m32303v0(upperBounds);
                } else {
                    type = type4;
                }
                AbstractC10379bz0.m10862n(type);
                return type;
        }
    }

    public /* synthetic */ SY0(VY0 vy0, AbstractC0200D1 abstractC0200D1, int i, int i2) {
        this.f13965a = i2;
        this.f13966b = vy0;
        this.f13967c = abstractC0200D1;
        this.f13968d = i;
    }
}
