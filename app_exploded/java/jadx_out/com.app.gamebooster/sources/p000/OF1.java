package p000;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import expo.modules.crypto.DigestAlgorithm;
import expo.modules.kotlin.uuidv5.InvalidNamespaceException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OF1 implements Function1 {

    /* renamed from: b */
    public static final OF1 f10743b = new OF1(0);

    /* renamed from: c */
    public static final OF1 f10744c = new OF1(1);

    /* renamed from: d */
    public static final OF1 f10745d = new OF1(2);

    /* renamed from: e */
    public static final OF1 f10746e = new OF1(3);

    /* renamed from: f */
    public static final OF1 f10747f = new OF1(4);

    /* renamed from: g */
    public static final OF1 f10748g = new OF1(5);

    /* renamed from: h */
    public static final OF1 f10749h = new OF1(6);

    /* renamed from: i */
    public static final OF1 f10750i = new OF1(7);

    /* renamed from: j */
    public static final OF1 f10751j = new OF1(8);

    /* renamed from: k */
    public static final OF1 f10752k = new OF1(9);

    /* renamed from: l */
    public static final OF1 f10753l = new OF1(10);

    /* renamed from: m */
    public static final OF1 f10754m = new OF1(11);

    /* renamed from: n */
    public static final OF1 f10755n = new OF1(12);

    /* renamed from: o */
    public static final OF1 f10756o = new OF1(13);

    /* renamed from: p */
    public static final OF1 f10757p = new OF1(14);

    /* renamed from: q */
    public static final OF1 f10758q = new OF1(15);

    /* renamed from: r */
    public static final OF1 f10759r = new OF1(16);

    /* renamed from: s */
    public static final OF1 f10760s = new OF1(17);

    /* renamed from: t */
    public static final OF1 f10761t = new OF1(18);

    /* renamed from: u */
    public static final OF1 f10762u = new OF1(19);

    /* renamed from: v */
    public static final OF1 f10763v = new OF1(20);

    /* renamed from: w */
    public static final OF1 f10764w = new OF1(21);

    /* renamed from: x */
    public static final OF1 f10765x = new OF1(22);

    /* renamed from: y */
    public static final OF1 f10766y = new OF1(23);

    /* renamed from: a */
    public final /* synthetic */ int f10767a;

    public /* synthetic */ OF1(int i) {
        this.f10767a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC7703mt m3541b;
        String m9211y;
        EnumC10138aY1 enumC10138aY1 = null;
        boolean z = false;
        switch (this.f10767a) {
            case 0:
                C0095BR c0095br = PF1.f11447a;
                AbstractC13206tI0 type = ((Ml2) obj).getType();
                AbstractC10379bz0.m10864p(type, "getType(...)");
                return PF1.m5567d(type);
            case 1:
                C0095BR c0095br2 = PF1.f11447a;
                AbstractC13206tI0 type2 = ((Ml2) obj).getType();
                AbstractC10379bz0.m10864p(type2, "getType(...)");
                return PF1.m5567d(type2);
            case 2:
                AbstractC11247hI0 abstractC11247hI0 = (AbstractC11247hI0) obj;
                C13696wI1 c13696wI1 = C13696wI1.f59629c;
                AbstractC10379bz0.m10865q(abstractC11247hI0, "<this>");
                return abstractC11247hI0.m30021t(EnumC9931Xr1.f18025f);
            case 3:
                AbstractC11247hI0 abstractC11247hI02 = (AbstractC11247hI0) obj;
                C13859xI1 c13859xI1 = C13859xI1.f60272c;
                AbstractC10379bz0.m10865q(abstractC11247hI02, "<this>");
                return abstractC11247hI02.m30021t(EnumC9931Xr1.f18029j);
            case 4:
                AbstractC11247hI0 abstractC11247hI03 = (AbstractC11247hI0) obj;
                C14021yI1 c14021yI1 = C14021yI1.f61005c;
                AbstractC10379bz0.m10865q(abstractC11247hI03, "<this>");
                return abstractC11247hI03.m30024x();
            case 5:
                Class cls = (Class) obj;
                AbstractC10379bz0.m10862n(cls);
                return AbstractC10426cF1.m11012b(cls);
            case 6:
                if (AbstractC10379bz0.m10859k(obj, Boolean.FALSE)) {
                    return new C8604zz(C8604zz.f62154g);
                }
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C8604zz(AbstractC14007yB2.m36028e(((Integer) obj).intValue()));
            case 7:
                String str = (String) obj;
                AbstractC10379bz0.m10865q(str, "it");
                return str.length() > 1 ? AbstractC9327Mm1.m4803j(';', "L", str) : str;
            case 8:
                InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt, "it");
                C11251hK0 mo899I = interfaceC7703mt.mo899I();
                AbstractC10379bz0.m10862n(mo899I);
                return mo899I.getType();
            case 9:
                InterfaceC7703mt interfaceC7703mt2 = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt2, "it");
                AbstractC13206tI0 returnType = interfaceC7703mt2.getReturnType();
                AbstractC10379bz0.m10862n(returnType);
                return returnType;
            case 10:
                AbstractC11967lk2 abstractC11967lk2 = (AbstractC11967lk2) obj;
                AbstractC10379bz0.m10865q(abstractC11967lk2, "it");
                return Boolean.valueOf(abstractC11967lk2 instanceof C12334ny1);
            case 11:
                InterfaceC8602zx mo1043c = ((AbstractC11967lk2) obj).mo362r0().mo1043c();
                if (mo1043c == null) {
                    return Boolean.FALSE;
                }
                C12352o41 name = mo1043c.getName();
                C9576Rc0 c9576Rc0 = JA0.f6875f;
                if (AbstractC10379bz0.m10859k(name, c9576Rc0.f13237a.m6762f()) && AbstractC10379bz0.m10859k(AbstractC0557IR.m3542c(mo1043c), c9576Rc0)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 12:
                InterfaceC7703mt interfaceC7703mt3 = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt3, "it");
                return Boolean.valueOf(U51.m7261t(AbstractC0557IR.m3550k(interfaceC7703mt3)));
            case 13:
                InterfaceC7703mt interfaceC7703mt4 = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt4, "it");
                int i = AbstractC0188Cr.f2242l;
                AU1 au1 = (AU1) interfaceC7703mt4;
                if (AbstractC11247hI0.m29992A(au1) && AbstractC0557IR.m3541b(au1, new C0463H(au1, 7)) != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                InterfaceC7703mt interfaceC7703mt5 = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt5, "it");
                if (AbstractC11247hI0.m29992A(interfaceC7703mt5)) {
                    int i2 = AbstractC0254Dr.f2963l;
                    if (AbstractC10628dY1.f43434e.contains(interfaceC7703mt5.getName()) && (m3541b = AbstractC0557IR.m3541b(interfaceC7703mt5, C0506Hd.f5888d)) != null && (m9211y = AbstractC10075a61.m9211y(m3541b)) != null) {
                        enumC10138aY1 = AbstractC10628dY1.f43431b.contains(m9211y) ? EnumC10138aY1.f20121a : ((EnumC10464cY1) AbstractC10949fW0.m29435h0(m9211y, AbstractC10628dY1.f43433d)) == EnumC10464cY1.f22587b ? EnumC10138aY1.f20123c : EnumC10138aY1.f20122b;
                    }
                    if (enumC10138aY1 != null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 15:
                C8803Cu1 c8803Cu1 = (C8803Cu1) obj;
                AbstractC10379bz0.m10865q(c8803Cu1, "it");
                return Integer.valueOf(c8803Cu1.f2273d.size());
            case 16:
                AU1 au12 = (AU1) obj;
                AbstractC10379bz0.m10865q(au12, "$this$selectMostSpecificInEachOverridableGroup");
                return au12;
            case 17:
                InterfaceC14276zt1 interfaceC14276zt1 = (InterfaceC14276zt1) obj;
                AbstractC10379bz0.m10865q(interfaceC14276zt1, "$this$selectMostSpecificInEachOverridableGroup");
                return interfaceC14276zt1;
            case 18:
                InterfaceC7564kt interfaceC7564kt = (InterfaceC7564kt) obj;
                AbstractC10379bz0.m10865q(interfaceC7564kt, "$this$selectMostSpecificInEachOverridableGroup");
                return interfaceC7564kt;
            case 19:
                InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) obj;
                AbstractC10379bz0.m10865q(interfaceC7602lM, "it");
                return Boolean.valueOf(interfaceC7602lM instanceof InterfaceC7564kt);
            case 20:
                AbstractC10379bz0.m10865q((InterfaceC7602lM) obj, "it");
                return Boolean.valueOf(!(r12 instanceof InterfaceC8556zE));
            case 21:
                InterfaceC7602lM interfaceC7602lM2 = (InterfaceC7602lM) obj;
                AbstractC10379bz0.m10865q(interfaceC7602lM2, "it");
                List typeParameters = ((InterfaceC7564kt) interfaceC7602lM2).getTypeParameters();
                AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
                return AbstractC8207tz.m34787I0(typeParameters);
            case 22:
                AbstractC11967lk2 abstractC11967lk22 = (AbstractC11967lk2) obj;
                AbstractC10379bz0.m10865q(abstractC11967lk22, "it");
                InterfaceC8602zx mo1043c2 = abstractC11967lk22.mo362r0().mo1043c();
                if (mo1043c2 != null && (mo1043c2 instanceof Eg2) && (((Eg2) mo1043c2).mo521f() instanceof InterfaceC10161ag2)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 23:
                AbstractC11967lk2 abstractC11967lk23 = (AbstractC11967lk2) obj;
                AbstractC10379bz0.m10865q(abstractC11967lk23, "it");
                InterfaceC8602zx mo1043c3 = abstractC11967lk23.mo362r0().mo1043c();
                if (mo1043c3 != null && ((mo1043c3 instanceof InterfaceC10161ag2) || (mo1043c3 instanceof Eg2))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 24:
                ((C14182zI0) obj).getClass();
                return null;
            case 25:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return System.getProperty("http.agent");
            case 26:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                Object obj2 = objArr[0];
                String str2 = (String) objArr[1];
                String str3 = (String) obj2;
                try {
                    UUID fromString = UUID.fromString(str2);
                    AbstractC10379bz0.m10862n(fromString);
                    AbstractC10379bz0.m10865q(str3, "name");
                    MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
                    ByteBuffer wrap = ByteBuffer.wrap(new byte[16]);
                    wrap.putLong(fromString.getMostSignificantBits());
                    wrap.putLong(fromString.getLeastSignificantBits());
                    byte[] array = wrap.array();
                    AbstractC10379bz0.m10864p(array, "array(...)");
                    messageDigest.update(array);
                    byte[] bytes = str3.getBytes(AbstractC6595fw.f45310a);
                    AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
                    messageDigest.update(bytes);
                    byte[] digest = messageDigest.digest();
                    digest[6] = (byte) ((digest[6] & 15) | 80);
                    digest[8] = (byte) ((digest[8] & 63) | 128);
                    ByteBuffer wrap2 = ByteBuffer.wrap(digest);
                    return new UUID(wrap2.getLong(), wrap2.getLong()).toString();
                } catch (IllegalArgumentException unused) {
                    AbstractC10379bz0.m10865q(str2, "namespace");
                    throw new InvalidNamespaceException(AbstractC8323vk.m35203n("Namespace: `", str2, "` is not a valid namespace. Namespace should be a valid UUID string"), null);
                }
            case 27:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return UUID.randomUUID().toString();
            case 28:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                List m35612X0 = AbstractC13814x12.m35612X0((CharSequence) AbstractC8207tz.m34795Q0(AbstractC13814x12.m35612X0("3.0.30", new String[]{"-"}, 6)), new String[]{"."}, 6);
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m35612X0, 10));
                Iterator it = m35612X0.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                return AbstractC10949fW0.m29437j0(new Pair("version", "3.0.30"), new Pair("major", Integer.valueOf(((Number) arrayList.get(0)).intValue())), new Pair("minor", Integer.valueOf(((Number) arrayList.get(1)).intValue())), new Pair("patch", Integer.valueOf(((Number) arrayList.get(2)).intValue())));
            default:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                Object obj3 = objArr2[0];
                Object obj4 = objArr2[1];
                Yg2 yg2 = (Yg2) objArr2[2];
                Yg2 yg22 = (Yg2) obj4;
                MessageDigest messageDigest2 = MessageDigest.getInstance(((DigestAlgorithm) obj3).getValue());
                messageDigest2.update(yg2.toDirectBuffer());
                byte[] digest2 = messageDigest2.digest();
                AbstractC10379bz0.m10864p(digest2, "digest(...)");
                yg22.write(digest2, yg22.mo270a(), yg22.mo272d());
                return Ti2.f14964a;
        }
    }

    public /* synthetic */ OF1(Object obj, int i) {
        this.f10767a = i;
    }
}
