package p000;

import android.graphics.Bitmap;
import com.facebook.soloader.SoLoader;
import java.net.URL;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class U81 implements InterfaceC8536yw, InterfaceC0409GG, InterfaceC12421oX1, InterfaceC10299bX1, Gg2, InterfaceC0573Ih, InterfaceC0655Jo, InterfaceC9469Pc1, DD1, InterfaceC13169t40, InterfaceC10238b61 {

    /* renamed from: b */
    public static U81 f15232b;

    /* renamed from: f */
    public static final U81 f15236f;

    /* renamed from: g */
    public static final U81 f15237g;

    /* renamed from: a */
    public final /* synthetic */ int f15244a;

    /* renamed from: c */
    public static final U81 f15233c = new U81(1);

    /* renamed from: d */
    public static final /* synthetic */ U81 f15234d = new U81(2);

    /* renamed from: e */
    public static final U81 f15235e = new U81(3);

    /* renamed from: h */
    public static final /* synthetic */ U81 f15238h = new U81(6);

    /* renamed from: i */
    public static final /* synthetic */ U81 f15239i = new U81(7);

    /* renamed from: j */
    public static final C8488yE f15240j = new C8488yE("PackageViewDescriptorFactory", 1);

    /* renamed from: k */
    public static final U81 f15241k = new U81(8);

    /* renamed from: l */
    public static final U81 f15242l = new U81(9);

    /* renamed from: m */
    public static final U81 f15243m = new U81(10);

    static {
        int i = 4;
        f15236f = new U81(i);
        f15237g = new U81(i);
    }

    public /* synthetic */ U81(int i) {
        this.f15244a = i;
    }

    /* renamed from: j */
    public static InterfaceC6464dx m7274j(InterfaceC6464dx interfaceC6464dx) {
        C9630Sc0 m2605g = AbstractC0420GR.m2605g(interfaceC6464dx);
        String str = JA0.f6870a;
        C9576Rc0 c9576Rc0 = (C9576Rc0) JA0.f6880k.get(m2605g);
        if (c9576Rc0 != null) {
            return AbstractC0557IR.m3544e(interfaceC6464dx).m30014j(c9576Rc0);
        }
        throw new IllegalArgumentException("Given class " + interfaceC6464dx + " is not a read-only collection");
    }

    /* renamed from: k */
    public static InterfaceC6464dx m7275k(C9576Rc0 c9576Rc0, AbstractC11247hI0 abstractC11247hI0) {
        AbstractC10379bz0.m10865q(abstractC11247hI0, "builtIns");
        String str = JA0.f6870a;
        C7576kx c7576kx = (C7576kx) JA0.f6877h.get(c9576Rc0.f13237a);
        if (c7576kx != null) {
            return abstractC11247hI0.m30014j(c7576kx.m32095a());
        }
        return null;
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: a */
    public Bitmap mo3904a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    /* renamed from: b */
    public void mo3905b(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p000.InterfaceC10238b61
    /* renamed from: c */
    public boolean mo7276c(String str) {
        return SoLoader.m16277n(0, str);
    }

    @Override // p000.InterfaceC0573Ih
    /* renamed from: e */
    public void mo3275e(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, EnumC10270bJ0 enumC10270bJ0, int[] iArr2) {
        if (enumC10270bJ0 == EnumC10270bJ0.f21742a) {
            AbstractC0785Lh.m4468c(i, iArr, iArr2, false);
        } else {
            AbstractC0785Lh.m4467b(iArr, iArr2, true);
        }
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: f */
    public void mo3906f(int i) {
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: g */
    public void mo3907g() {
    }

    @Override // p000.DD1
    public AbstractC13206tI0 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // p000.Gg2
    /* renamed from: h */
    public Eg2 mo1153h(BF1 bf1) {
        AbstractC10379bz0.m10865q(bf1, "javaTypeParameter");
        return null;
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: i */
    public Bitmap mo3908i(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p000.InterfaceC10299bX1
    /* renamed from: l */
    public boolean mo7277l(Object obj, Object obj2) {
        return AbstractC10379bz0.m10859k(obj, obj2);
    }

    /* renamed from: m */
    public C13048sK1 m7278m(InterfaceC11880lA0 interfaceC11880lA0) {
        AbstractC10379bz0.m10865q(interfaceC11880lA0, "javaElement");
        return new C13048sK1((AbstractC12875rF1) interfaceC11880lA0);
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f15244a) {
            case 22:
                Enum r2 = (Enum) obj;
                if (r2 != null) {
                    return AbstractC1609YI.m8516Y(r2);
                }
                return null;
            default:
                URL url = (URL) obj;
                if (url == null) {
                    return null;
                }
                String url2 = url.toString();
                AbstractC10379bz0.m10864p(url2, "toString(...)");
                return url2;
        }
    }

    public String toString() {
        switch (this.f15244a) {
            case 9:
                return "StructuralEqualityPolicy";
            case 12:
                return "Arrangement#End";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new ArrayList();
    }
}
