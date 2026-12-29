package p000;

import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.MissingTypeConverter;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfFour;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* renamed from: og2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12446og2 implements InterfaceC12118mg2 {

    /* renamed from: a */
    public static final C12446og2 f54202a = new C12446og2();

    /* renamed from: b */
    public static final LinkedHashMap f54203b;

    /* renamed from: c */
    public static final Object f54204c;

    /* renamed from: d */
    public static final LinkedHashMap f54205d;

    static {
        EnumC6422dH enumC6422dH = EnumC6422dH.f43274d;
        C12281ng2 c12281ng2 = new C12281ng2(new ExpectedType(enumC6422dH), 0);
        EnumC6422dH enumC6422dH2 = EnumC6422dH.f43275e;
        C12281ng2 c12281ng22 = new C12281ng2(new ExpectedType(enumC6422dH2), 1);
        EnumC6422dH enumC6422dH3 = EnumC6422dH.f43273c;
        C12281ng2 c12281ng23 = new C12281ng2(new ExpectedType(enumC6422dH3), 2);
        EnumC6422dH enumC6422dH4 = EnumC6422dH.f43276f;
        C12281ng2 c12281ng24 = new C12281ng2(new ExpectedType(enumC6422dH4), 3);
        EnumC6422dH enumC6422dH5 = EnumC6422dH.f43277g;
        C12281ng2 c12281ng25 = new C12281ng2(new ExpectedType(enumC6422dH5), 4);
        JF1 jf1 = IF1.f6249a;
        int i = 8;
        f54203b = AbstractC10949fW0.m29441n0(AbstractC10949fW0.m29437j0(new Pair(jf1.mo3768b(Integer.TYPE), c12281ng2), new Pair(jf1.mo3768b(Integer.class), c12281ng2), new Pair(jf1.mo3768b(Long.TYPE), c12281ng22), new Pair(jf1.mo3768b(Long.class), c12281ng22), new Pair(jf1.mo3768b(Double.TYPE), c12281ng23), new Pair(jf1.mo3768b(Double.class), c12281ng23), new Pair(jf1.mo3768b(Float.TYPE), c12281ng24), new Pair(jf1.mo3768b(Float.class), c12281ng24), new Pair(jf1.mo3768b(Boolean.TYPE), c12281ng25), new Pair(jf1.mo3768b(Boolean.class), c12281ng25), new Pair(jf1.mo3768b(String.class), new C12281ng2(new ExpectedType(EnumC6422dH.f43278h), 5)), new Pair(jf1.mo3768b(ReadableArray.class), new C12281ng2(new ExpectedType(EnumC6422dH.f43281k), 6)), new Pair(jf1.mo3768b(ReadableMap.class), new C12281ng2(new ExpectedType(EnumC6422dH.f43282l), 7)), new Pair(jf1.mo3768b(byte[].class), new C1712Zr(0)), new Pair(jf1.mo3768b(JavaScriptValue.class), new C12281ng2(new ExpectedType(EnumC6422dH.f43280j), 8)), new Pair(jf1.mo3768b(JavaScriptObject.class), new C12281ng2(new ExpectedType(EnumC6422dH.f43279i), 9)), new Pair(jf1.mo3768b(C12004lx0.class), new C0579In(C12167mx0.f52840b)), new Pair(jf1.mo3768b(C11352hx0.class), new C0579In(C11515ix0.f49652b)), new Pair(jf1.mo3768b(C11678jx0.class), new C0579In(C11841kx0.f51278b)), new Pair(jf1.mo3768b(Ci2.class), new C0579In(Di2.f2860b)), new Pair(jf1.mo3768b(Ei2.class), new C0579In(Fi2.f4491b)), new Pair(jf1.mo3768b(C14082yi2.class), new C0579In(C14244zi2.f61973b)), new Pair(jf1.mo3768b(Ai2.class), new C0579In(Bi2.f1249b)), new Pair(jf1.mo3768b(C11225h90.class), new C0579In(C11388i90.f46946b)), new Pair(jf1.mo3768b(C11551j90.class), new C0579In(C11714k90.f50635b)), new Pair(jf1.mo3768b(C0450Gn.class), new C0579In(C0516Hn.f5977b)), new Pair(jf1.mo3768b(C0654Jn.class), new C0579In(C0725Kn.f8194b)), new Pair(jf1.mo3768b(Yg2.class), new C10164ah2(new T72(i))), new Pair(jf1.mo3768b(URL.class), new C7622le(i)), new Pair(jf1.mo3768b(Uri.class), new C7622le(9)), new Pair(jf1.mo3768b(URI.class), new C7622le(5)), new Pair(jf1.mo3768b(File.class), new C7622le(4)), new Pair(jf1.mo3768b(C1691ZX.class), new C7622le(3)), new Pair(jf1.mo3768b(Object.class), new C7622le(0)), new Pair(jf1.mo3768b(Ti2.class), new C1712Zr(2)), new Pair(jf1.mo3768b(C14046yV0.class), new C7622le(7))), AbstractC10949fW0.m29437j0(new Pair(jf1.mo3768b(Path.class), new C7622le(6)), new Pair(jf1.mo3768b(Color.class), new C7622le(1)), new Pair(jf1.mo3768b(LocalDate.class), new C7622le(2))));
        f54204c = AbstractC10949fW0.m29437j0(new Pair(jf1.mo3768b(int[].class), new C12281ng2(C10987fk0.m29536I(enumC6422dH), 10)), new Pair(jf1.mo3768b(long[].class), new C12281ng2(C10987fk0.m29536I(enumC6422dH2), 11)), new Pair(jf1.mo3768b(double[].class), new C12281ng2(C10987fk0.m29536I(enumC6422dH3), 12)), new Pair(jf1.mo3768b(float[].class), new C12281ng2(C10987fk0.m29536I(enumC6422dH4), 13)), new Pair(jf1.mo3768b(boolean[].class), new C12281ng2(C10987fk0.m29536I(enumC6422dH5), 14)));
        f54205d = new LinkedHashMap();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC12118mg2
    /* renamed from: a */
    public final InterfaceC11955lg2 mo32512a(InterfaceC14176zF0 interfaceC14176zF0) {
        A10 a10;
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
        InterfaceC11955lg2 interfaceC11955lg2 = (InterfaceC11955lg2) f54203b.get(interfaceC14176zF0.mo492f());
        if (interfaceC11955lg2 == null) {
            InterfaceC11728kE0 mo492f = interfaceC14176zF0.mo492f();
            XD0 xd0 = mo492f instanceof XD0 ? (XD0) mo492f : null;
            if (xd0 == null) {
                throw new MissingTypeConverter(interfaceC14176zF0);
            }
            Class m34065H = AbstractC13019s81.m34065H(xd0);
            if (m34065H.isArray() || Object[].class.isAssignableFrom(m34065H)) {
                if ((m34065H.equals(boolean[].class) || m34065H.equals(byte[].class) || m34065H.equals(char[].class) || m34065H.equals(short[].class) || m34065H.equals(int[].class) || m34065H.equals(long[].class) || m34065H.equals(float[].class) || m34065H.equals(double[].class)) ? interfaceC14176zF0.mo493j().isEmpty() : false) {
                    interfaceC11955lg2 = (InterfaceC11955lg2) f54204c.get(interfaceC14176zF0.mo492f());
                    if (interfaceC11955lg2 == null) {
                        throw new MissingTypeConverter(interfaceC14176zF0);
                    }
                } else {
                    interfaceC11955lg2 = new C7487ji(this, interfaceC14176zF0, 0);
                }
            } else if (List.class.isAssignableFrom(m34065H)) {
                interfaceC11955lg2 = new C7487ji(this, interfaceC14176zF0, 1);
            } else if (Map.class.isAssignableFrom(m34065H)) {
                interfaceC11955lg2 = new C7487ji(this, interfaceC14176zF0, 2);
            } else if (Pair.class.isAssignableFrom(m34065H)) {
                interfaceC11955lg2 = new C7487ji(this, interfaceC14176zF0, 4);
            } else if (Set.class.isAssignableFrom(m34065H)) {
                interfaceC11955lg2 = new C7487ji(this, interfaceC14176zF0, 3);
            } else {
                if (m34065H.isEnum()) {
                    a10 = new A10(xd0);
                } else {
                    LinkedHashMap linkedHashMap = f54205d;
                    InterfaceC11955lg2 interfaceC11955lg22 = (InterfaceC11955lg2) linkedHashMap.get(interfaceC14176zF0);
                    if (interfaceC11955lg22 != null) {
                        interfaceC11955lg2 = interfaceC11955lg22;
                    } else if (XD1.class.isAssignableFrom(m34065H)) {
                        a10 = new A10(this, interfaceC14176zF0);
                        linkedHashMap.put(interfaceC14176zF0, a10);
                    } else if (View.class.isAssignableFrom(m34065H)) {
                        interfaceC11955lg2 = new C13350uA0(interfaceC14176zF0, 1);
                    } else if (SharedRef.class.isAssignableFrom(m34065H)) {
                        interfaceC11955lg2 = new AT1(interfaceC14176zF0);
                    } else if (SharedObject.class.isAssignableFrom(m34065H)) {
                        interfaceC11955lg2 = new C1712Zr(1);
                    } else if (JavaScriptFunction.class.isAssignableFrom(m34065H)) {
                        interfaceC11955lg2 = new C13350uA0(interfaceC14176zF0, 0);
                    } else if (ValueOrUndefined.class.isAssignableFrom(m34065H)) {
                        interfaceC11955lg2 = new C8767Cc1(this, interfaceC14176zF0);
                    } else {
                        interfaceC11955lg2 = Either.class.isAssignableFrom(m34065H) ? EitherOfFour.class.isAssignableFrom(m34065H) ? new C7478jZ(this, interfaceC14176zF0) : EitherOfThree.class.isAssignableFrom(m34065H) ? new C7543kZ(this, interfaceC14176zF0) : new C7617lZ(this, interfaceC14176zF0) : null;
                        if (interfaceC11955lg2 == null) {
                            throw new MissingTypeConverter(interfaceC14176zF0);
                        }
                    }
                }
                interfaceC11955lg2 = a10;
            }
        }
        return interfaceC14176zF0.mo491c() ? new C8767Cc1(interfaceC11955lg2) : interfaceC11955lg2;
    }
}
