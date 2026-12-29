package p000;

import com.ironsource.C3597R5;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: Hd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0506Hd implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f5911a;

    /* renamed from: b */
    public static final C0506Hd f5886b = new C0506Hd(0);

    /* renamed from: c */
    public static final C0506Hd f5887c = new C0506Hd(1);

    /* renamed from: d */
    public static final C0506Hd f5888d = new C0506Hd(2);

    /* renamed from: e */
    public static final C0506Hd f5889e = new C0506Hd(3);

    /* renamed from: f */
    public static final C0506Hd f5890f = new C0506Hd(4);

    /* renamed from: g */
    public static final C0506Hd f5891g = new C0506Hd(5);

    /* renamed from: h */
    public static final C0506Hd f5892h = new C0506Hd(6);

    /* renamed from: i */
    public static final C0506Hd f5893i = new C0506Hd(7);

    /* renamed from: j */
    public static final C0506Hd f5894j = new C0506Hd(8);

    /* renamed from: k */
    public static final C0506Hd f5895k = new C0506Hd(9);

    /* renamed from: l */
    public static final C0506Hd f5896l = new C0506Hd(10);

    /* renamed from: m */
    public static final C0506Hd f5897m = new C0506Hd(11);

    /* renamed from: n */
    public static final C0506Hd f5898n = new C0506Hd(12);

    /* renamed from: o */
    public static final C0506Hd f5899o = new C0506Hd(13);

    /* renamed from: p */
    public static final C0506Hd f5900p = new C0506Hd(14);

    /* renamed from: q */
    public static final C0506Hd f5901q = new C0506Hd(15);

    /* renamed from: r */
    public static final C0506Hd f5902r = new C0506Hd(16);

    /* renamed from: s */
    public static final C0506Hd f5903s = new C0506Hd(17);

    /* renamed from: t */
    public static final C0506Hd f5904t = new C0506Hd(18);

    /* renamed from: u */
    public static final C0506Hd f5905u = new C0506Hd(19);

    /* renamed from: v */
    public static final C0506Hd f5906v = new C0506Hd(20);

    /* renamed from: w */
    public static final C0506Hd f5907w = new C0506Hd(21);

    /* renamed from: x */
    public static final C0506Hd f5908x = new C0506Hd(22);

    /* renamed from: y */
    public static final C0506Hd f5909y = new C0506Hd(23);

    /* renamed from: z */
    public static final C0506Hd f5910z = new C0506Hd(24);

    /* renamed from: A */
    public static final C0506Hd f5881A = new C0506Hd(25);

    /* renamed from: B */
    public static final C0506Hd f5882B = new C0506Hd(26);

    /* renamed from: C */
    public static final C0506Hd f5883C = new C0506Hd(27);

    /* renamed from: D */
    public static final C0506Hd f5884D = new C0506Hd(28);

    /* renamed from: E */
    public static final C0506Hd f5885E = new C0506Hd(29);

    public /* synthetic */ C0506Hd(int i) {
        this.f5911a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String obj2;
        int i = this.f5911a;
        boolean z = false;
        C12994s00 c12994s00 = C12994s00.f56619a;
        C13972y00 c13972y00 = C13972y00.f60869a;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "entry");
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    obj2 = Arrays.toString((boolean[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof char[]) {
                    obj2 = Arrays.toString((char[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof byte[]) {
                    obj2 = Arrays.toString((byte[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof short[]) {
                    obj2 = Arrays.toString((short[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof int[]) {
                    obj2 = Arrays.toString((int[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof float[]) {
                    obj2 = Arrays.toString((float[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof long[]) {
                    obj2 = Arrays.toString((long[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof double[]) {
                    obj2 = Arrays.toString((double[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else if (value instanceof Object[]) {
                    obj2 = Arrays.toString((Object[]) value);
                    AbstractC10379bz0.m10864p(obj2, "toString(...)");
                } else {
                    obj2 = value.toString();
                }
                return str + C3597R5.f29677U + obj2;
            case 1:
                InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) obj;
                int i2 = AbstractC0254Dr.f2963l;
                AbstractC10379bz0.m10865q(interfaceC7703mt, "it");
                return Boolean.valueOf(AbstractC8207tz.m34790L0(AbstractC10628dY1.f43435f, AbstractC10075a61.m9211y(interfaceC7703mt)));
            case 2:
                InterfaceC7703mt interfaceC7703mt2 = (InterfaceC7703mt) obj;
                int i3 = AbstractC0254Dr.f2963l;
                AbstractC10379bz0.m10865q(interfaceC7703mt2, "it");
                if ((interfaceC7703mt2 instanceof InterfaceC9850We0) && AbstractC8207tz.m34790L0(AbstractC10628dY1.f43435f, AbstractC10075a61.m9211y(interfaceC7703mt2))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                Class cls = (Class) obj;
                C9076Hw0 c9076Hw0 = AbstractC1647Ys.f18860a;
                AbstractC10379bz0.m10865q(cls, "it");
                return new C10913fE0(cls);
            case 4:
                Class cls2 = (Class) obj;
                C9076Hw0 c9076Hw02 = AbstractC1647Ys.f18860a;
                AbstractC10379bz0.m10865q(cls2, "it");
                return new TE0(cls2);
            case 5:
                Class cls3 = (Class) obj;
                C9076Hw0 c9076Hw03 = AbstractC1647Ys.f18860a;
                AbstractC10379bz0.m10865q(cls3, "it");
                return AbstractC10369bv2.m10796r(AbstractC1647Ys.m8703a(cls3), c12994s00, false, c12994s00);
            case 6:
                Class cls4 = (Class) obj;
                C9076Hw0 c9076Hw04 = AbstractC1647Ys.f18860a;
                AbstractC10379bz0.m10865q(cls4, "it");
                return AbstractC10369bv2.m10796r(AbstractC1647Ys.m8703a(cls4), c12994s00, true, c12994s00);
            case 7:
                C9076Hw0 c9076Hw05 = AbstractC1647Ys.f18860a;
                AbstractC10379bz0.m10865q((Class) obj, "it");
                return new ConcurrentHashMap();
            case 8:
                AbstractC11967lk2 abstractC11967lk2 = (AbstractC11967lk2) obj;
                AbstractC10379bz0.m10862n(abstractC11967lk2);
                return Boolean.valueOf(abstractC11967lk2.mo362r0() instanceof InterfaceC0191Cu);
            case 9:
                AbstractC10379bz0.m10865q((InterfaceC9850We0) obj, "<this>");
                return null;
            case 10:
                AbstractC10379bz0.m10865q((InterfaceC9850We0) obj, "<this>");
                return null;
            case 11:
                AbstractC10379bz0.m10865q((InterfaceC9850We0) obj, "<this>");
                return null;
            case 12:
                InterfaceC7703mt interfaceC7703mt3 = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt3, "it");
                return Boolean.valueOf(U51.m7261t(interfaceC7703mt3));
            case 13:
                InterfaceC1368Ud interfaceC1368Ud = (InterfaceC1368Ud) obj;
                AbstractC10379bz0.m10865q(interfaceC1368Ud, "it");
                return AbstractC8207tz.m34787I0(interfaceC1368Ud);
            case 14:
                InterfaceC0228DR interfaceC0228DR = (InterfaceC0228DR) obj;
                C0095BR c0095br = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR, "$this$withOptions");
                interfaceC0228DR.mo585i(c13972y00);
                return ti2;
            case 15:
                InterfaceC0228DR interfaceC0228DR2 = (InterfaceC0228DR) obj;
                C0095BR c0095br2 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR2, "$this$withOptions");
                YG1 yg1 = ZG1.f19129a;
                interfaceC0228DR2.mo589m();
                interfaceC0228DR2.mo585i(EnumC0161CR.f1873c);
                return ti2;
            case 16:
                InterfaceC0228DR interfaceC0228DR3 = (InterfaceC0228DR) obj;
                C0095BR c0095br3 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR3, "$this$withOptions");
                interfaceC0228DR3.mo588l();
                return ti2;
            case 17:
                InterfaceC0228DR interfaceC0228DR4 = (InterfaceC0228DR) obj;
                C0095BR c0095br4 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR4, "$this$withOptions");
                interfaceC0228DR4.mo588l();
                interfaceC0228DR4.mo585i(c13972y00);
                return ti2;
            case 18:
                InterfaceC0228DR interfaceC0228DR5 = (InterfaceC0228DR) obj;
                C0095BR c0095br5 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR5, "$this$withOptions");
                interfaceC0228DR5.mo588l();
                interfaceC0228DR5.mo585i(c13972y00);
                interfaceC0228DR5.mo581g();
                return ti2;
            case 19:
                InterfaceC0228DR interfaceC0228DR6 = (InterfaceC0228DR) obj;
                C0095BR c0095br6 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR6, "$this$withOptions");
                interfaceC0228DR6.mo585i(c13972y00);
                interfaceC0228DR6.mo575d(C0127Bx.f1440c);
                interfaceC0228DR6.mo587k(EnumC13276tl1.f57980b);
                return ti2;
            case 20:
                InterfaceC0228DR interfaceC0228DR7 = (InterfaceC0228DR) obj;
                C0095BR c0095br7 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR7, "$this$withOptions");
                interfaceC0228DR7.mo588l();
                interfaceC0228DR7.mo585i(c13972y00);
                interfaceC0228DR7.mo575d(C0127Bx.f1440c);
                interfaceC0228DR7.mo573c();
                interfaceC0228DR7.mo587k(EnumC13276tl1.f57981c);
                interfaceC0228DR7.mo569a();
                interfaceC0228DR7.mo571b();
                interfaceC0228DR7.mo581g();
                interfaceC0228DR7.mo577e();
                return ti2;
            case 21:
                InterfaceC0228DR interfaceC0228DR8 = (InterfaceC0228DR) obj;
                C0095BR c0095br8 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR8, "$this$withOptions");
                interfaceC0228DR8.mo585i(EnumC0161CR.f1872b);
                return ti2;
            case 22:
                InterfaceC0228DR interfaceC0228DR9 = (InterfaceC0228DR) obj;
                C0095BR c0095br9 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR9, "$this$withOptions");
                interfaceC0228DR9.mo585i(EnumC0161CR.f1873c);
                return ti2;
            case 23:
                InterfaceC0228DR interfaceC0228DR10 = (InterfaceC0228DR) obj;
                C0095BR c0095br10 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR10, "$this$withOptions");
                interfaceC0228DR10.mo575d(C0127Bx.f1440c);
                interfaceC0228DR10.mo587k(EnumC13276tl1.f57980b);
                return ti2;
            case 24:
                InterfaceC0228DR interfaceC0228DR11 = (InterfaceC0228DR) obj;
                C0095BR c0095br11 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(interfaceC0228DR11, "$this$withOptions");
                interfaceC0228DR11.mo583h();
                interfaceC0228DR11.mo575d(C0127Bx.f1439b);
                interfaceC0228DR11.mo585i(EnumC0161CR.f1873c);
                return ti2;
            case 25:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) obj;
                C0095BR c0095br12 = C0095BR.f1058c;
                AbstractC10379bz0.m10865q(abstractC13206tI0, "it");
                return abstractC13206tI0;
            case 26:
                C0095BR c0095br13 = C0095BR.f1058c;
                return "";
            case 27:
                AbstractC13206tI0 abstractC13206tI02 = (AbstractC13206tI0) obj;
                InterfaceC12711qF0[] interfaceC12711qF0Arr = C0291ER.f3349Y;
                AbstractC10379bz0.m10865q(abstractC13206tI02, "it");
                return abstractC13206tI02;
            case 28:
                InterfaceC12711qF0[] interfaceC12711qF0Arr2 = C0291ER.f3349Y;
                AbstractC10379bz0.m10865q((Ml2) obj, "it");
                return "...";
            default:
                InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) obj;
                int i4 = AbstractC0557IR.f6359a;
                AbstractC10379bz0.m10865q(interfaceC7602lM, "it");
                return interfaceC7602lM.mo521f();
        }
    }
}
