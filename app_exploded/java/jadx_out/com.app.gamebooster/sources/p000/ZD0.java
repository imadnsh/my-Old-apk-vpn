package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZD0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f19101a;

    /* renamed from: b */
    public final C10913fE0 f19102b;

    public /* synthetic */ ZD0(C10913fE0 c10913fE0, int i) {
        this.f19101a = i;
        this.f19102b = c10913fE0;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f19101a;
        C10913fE0 c10913fE0 = this.f19102b;
        switch (i) {
            case 0:
                return new C10423cE0(c10913fE0);
            case 1:
                return c10913fE0.m33787r(c10913fE0.getDescriptor().mo2810h().mo367y(), EnumC12546pE0.f54655a);
            case 2:
                InterfaceC10139aZ0 mo4956a0 = c10913fE0.getDescriptor().mo4956a0();
                AbstractC10379bz0.m10864p(mo4956a0, "getStaticScope(...)");
                return c10913fE0.m33787r(mo4956a0, EnumC12546pE0.f54655a);
            case 3:
                return c10913fE0.m33787r(c10913fE0.getDescriptor().mo2810h().mo367y(), EnumC12546pE0.f54656b);
            case 4:
                InterfaceC10139aZ0 mo4956a02 = c10913fE0.getDescriptor().mo4956a0();
                AbstractC10379bz0.m10864p(mo4956a02, "getStaticScope(...)");
                return c10913fE0.m33787r(mo4956a02, EnumC12546pE0.f54656b);
            case 5:
                HashSet hashSet = C10913fE0.f44835d;
                C7576kx m29404A = c10913fE0.m29404A();
                Class cls = c10913fE0.f44836b;
                HF1 hf1 = ((C10423cE0) c10913fE0.f44837c.getValue()).f53874a;
                InterfaceC12711qF0 interfaceC12711qF0 = AbstractC12382oE0.f53873b[0];
                Object invoke = hf1.invoke();
                AbstractC10379bz0.m10864p(invoke, "getValue(...)");
                C12885rK1 c12885rK1 = (C12885rK1) invoke;
                C0834MR c0834mr = c12885rK1.f56068a;
                InterfaceC6464dx m4728i = (m29404A.f51277c && cls.isAnnotationPresent(Metadata.class)) ? c0834mr.m4728i(m29404A) : AbstractC12776qh2.m33614H((InterfaceC12998s11) c0834mr.f9335b, m29404A);
                if (m4728i != null) {
                    return m4728i;
                }
                if (cls.isSynthetic()) {
                    return C10913fE0.m29403z(m29404A, c12885rK1);
                }
                EF1 m4399p = LV1.m4399p(cls);
                EnumC11410iI0 enumC11410iI0 = m4399p != null ? m4399p.f3258b.f49912a : null;
                switch (enumC11410iI0 == null ? -1 : AbstractC10587dE0.f43249a[enumC11410iI0.ordinal()]) {
                    case -1:
                    case 6:
                        throw new C12554pI0("Unresolved class: " + cls + " (kind = " + enumC11410iI0 + ')');
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return C10913fE0.m29403z(m29404A, c12885rK1);
                    case 5:
                        throw new C12554pI0("Unknown class: " + cls + " (kind = " + enumC11410iI0 + ')');
                }
            case 6:
                Annotation[] annotations = c10913fE0.f44836b.getAnnotations();
                AbstractC10379bz0.m10864p(annotations, "getAnnotations(...)");
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : annotations) {
                    if (!C10913fE0.f44835d.contains(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation)).getName())) {
                        arrayList.add(annotation);
                    }
                }
                return AbstractC11481il2.m30384m(arrayList);
            case 7:
                Class cls2 = c10913fE0.f44836b;
                if (cls2.isAnonymousClass()) {
                    return null;
                }
                C7576kx m29404A2 = c10913fE0.m29404A();
                if (!m29404A2.f51277c) {
                    String m32911b = m29404A2.m32099f().m32911b();
                    AbstractC10379bz0.m10864p(m32911b, "asString(...)");
                    return m32911b;
                }
                String simpleName = cls2.getSimpleName();
                Method enclosingMethod = cls2.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return AbstractC13814x12.m35617c1(simpleName, enclosingMethod.getName() + '$');
                }
                Constructor<?> enclosingConstructor = cls2.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    return AbstractC13814x12.m35616b1('$', simpleName, simpleName);
                }
                return AbstractC13814x12.m35617c1(simpleName, enclosingConstructor.getName() + '$');
            case 8:
                if (c10913fE0.f44836b.isAnonymousClass()) {
                    return null;
                }
                C7576kx m29404A3 = c10913fE0.m29404A();
                if (m29404A3.f51277c) {
                    return null;
                }
                return m29404A3.m32095a().f13237a.f14001a;
            default:
                Collection mo6979o = c10913fE0.mo6979o();
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(mo6979o, 10));
                Iterator it = mo6979o.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C13524vE0(c10913fE0, (InterfaceC8556zE) it.next()));
                }
                return arrayList2;
        }
    }

    public ZD0(C10913fE0 c10913fE0, C10423cE0 c10423cE0) {
        this.f19101a = 7;
        this.f19102b = c10913fE0;
    }
}
