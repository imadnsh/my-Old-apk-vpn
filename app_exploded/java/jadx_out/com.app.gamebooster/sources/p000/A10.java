package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.EnumNoSuchValueException;
import expo.modules.kotlin.exception.IncompatibleArgTypeException;
import expo.modules.kotlin.exception.RecordCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Enumerable;
import java.lang.reflect.Field;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class A10 extends AbstractC8031rY {

    /* renamed from: a */
    public final /* synthetic */ int f7a = 0;

    /* renamed from: b */
    public final Object f8b;

    /* renamed from: c */
    public final Object f9c;

    /* renamed from: d */
    public final Object f10d;

    public A10(XD0 xd0) {
        this.f8b = xd0;
        Object[] enumConstants = AbstractC13019s81.m34065H(xd0).getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Passed type is not an enum type");
        }
        Enum[] enumArr = (Enum[]) enumConstants;
        if (enumArr.length == 0) {
            throw new IllegalArgumentException("Passed enum type is empty");
        }
        this.f9c = enumArr;
        InterfaceC13198tE0 interfaceC13198tE0 = (InterfaceC13198tE0) AbstractC8207tz.m34815k1(xd0.mo8165d());
        interfaceC13198tE0 = interfaceC13198tE0 == null ? Cg2.m1302R(xd0) : interfaceC13198tE0;
        if (interfaceC13198tE0 == null) {
            throw new IllegalArgumentException("Cannot convert js value to enum without the primary constructor");
        }
        this.f10d = interfaceC13198tE0;
        if (Enumerable.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0))) {
            return;
        }
        AbstractC1217SF.f13761a.m6923p("Enum '" + xd0 + "' should inherit from " + IF1.f6249a.mo3768b(Enumerable.class) + ".", null);
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        switch (this.f7a) {
        }
        return false;
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f7a) {
            case 0:
                return new ExpectedType(EnumC6422dH.f43278h, EnumC6422dH.f43274d);
            default:
                return new ExpectedType(EnumC6422dH.f43282l);
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: e */
    public final Object mo59e(Object obj, C6709hg c6709hg, boolean z) {
        switch (this.f7a) {
            case 0:
                Enum[] enumArr = (Enum[]) this.f9c;
                InterfaceC13198tE0 interfaceC13198tE0 = (InterfaceC13198tE0) this.f10d;
                if (interfaceC13198tE0.getParameters().isEmpty()) {
                    return m62h((String) obj, enumArr);
                }
                if (interfaceC13198tE0.getParameters().size() != 1) {
                    throw new IncompatibleArgTypeException(IF1.f6249a.mo3768b(obj.getClass()), (XD0) this.f8b);
                }
                String name = ((YE0) ((VE0) AbstractC8207tz.m34795Q0(interfaceC13198tE0.getParameters()))).getName();
                AbstractC10379bz0.m10862n(name);
                return m61g(obj, enumArr, name);
            default:
                return obj instanceof ReadableMap ? m63i((ReadableMap) obj, c6709hg, z) : (XD1) obj;
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: f */
    public final Object mo60f(Dynamic dynamic, C6709hg c6709hg, boolean z) {
        CodedException codedException;
        Class cls;
        XD0 mo3768b;
        switch (this.f7a) {
            case 0:
                Enum[] enumArr = (Enum[]) this.f9c;
                InterfaceC13198tE0 interfaceC13198tE0 = (InterfaceC13198tE0) this.f10d;
                if (interfaceC13198tE0.getParameters().isEmpty()) {
                    String asString = dynamic.asString();
                    if (asString != null) {
                        return m62h(asString, enumArr);
                    }
                    throw new DynamicCastException(IF1.f6249a.mo3768b(String.class));
                }
                if (interfaceC13198tE0.getParameters().size() == 1) {
                    String name = ((YE0) ((VE0) AbstractC8207tz.m34795Q0(interfaceC13198tE0.getParameters()))).getName();
                    AbstractC10379bz0.m10862n(name);
                    return m61g(dynamic, enumArr, name);
                }
                ReadableType type = dynamic.getType();
                AbstractC10379bz0.m10865q(type, "<this>");
                switch (AbstractC12381oD1.f53870a[type.ordinal()]) {
                    case 1:
                        cls = Object.class;
                        mo3768b = IF1.f6249a.mo3768b(cls);
                        throw new IncompatibleArgTypeException(mo3768b, (XD0) this.f8b);
                    case 2:
                        cls = Boolean.TYPE;
                        mo3768b = IF1.f6249a.mo3768b(cls);
                        throw new IncompatibleArgTypeException(mo3768b, (XD0) this.f8b);
                    case 3:
                        cls = Number.class;
                        mo3768b = IF1.f6249a.mo3768b(cls);
                        throw new IncompatibleArgTypeException(mo3768b, (XD0) this.f8b);
                    case 4:
                        mo3768b = IF1.f6249a.mo3768b(String.class);
                        throw new IncompatibleArgTypeException(mo3768b, (XD0) this.f8b);
                    case 5:
                        cls = ReadableMap.class;
                        mo3768b = IF1.f6249a.mo3768b(cls);
                        throw new IncompatibleArgTypeException(mo3768b, (XD0) this.f8b);
                    case 6:
                        cls = ReadableArray.class;
                        mo3768b = IF1.f6249a.mo3768b(cls);
                        throw new IncompatibleArgTypeException(mo3768b, (XD0) this.f8b);
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                try {
                    ReadableMap asMap = dynamic.asMap();
                    if (asMap != null) {
                        return m63i(asMap, c6709hg, z);
                    }
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableMap.class));
                } catch (Throwable th) {
                    if (th instanceof CodedException) {
                        codedException = (CodedException) th;
                    } else if (th instanceof expo.modules.core.errors.CodedException) {
                        expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                        codedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
                    } else {
                        codedException = new UnexpectedException(th);
                    }
                    InterfaceC14176zF0 interfaceC14176zF0 = (InterfaceC14176zF0) this.f9c;
                    AbstractC10379bz0.m10865q(interfaceC14176zF0, "recordType");
                    throw new RecordCastException("Cannot create a record of the type: '" + interfaceC14176zF0 + "'.", codedException);
                }
        }
    }

    /* renamed from: g */
    public Enum m61g(Object obj, Enum[] enumArr, String str) {
        Enum r5;
        XD0 xd0 = (XD0) this.f8b;
        Field declaredField = AbstractC13019s81.m34065H(xd0).getDeclaredField(str);
        if (declaredField == null) {
            throw new IllegalArgumentException(AbstractC8323vk.m35203n("Cannot find a property for ", str, " parameter").toString());
        }
        declaredField.setAccessible(true);
        Class<?> type = declaredField.getType();
        AbstractC10379bz0.m10862n(type);
        Object asString = obj instanceof Dynamic ? type.equals(String.class) ? ((Dynamic) obj).asString() : Integer.valueOf(((Dynamic) obj).asInt()) : type.equals(String.class) ? (String) obj : obj instanceof Double ? Integer.valueOf((int) ((Number) obj).doubleValue()) : (Integer) obj;
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r5 = null;
                break;
            }
            r5 = enumArr[i];
            if (AbstractC10379bz0.m10859k(declaredField.get(r5), asString)) {
                break;
            }
            i++;
        }
        if (r5 != null) {
            return r5;
        }
        String mo8168i = xd0.mo8168i();
        StringBuilder sb = new StringBuilder("Couldn't convert '");
        sb.append(obj);
        sb.append("' to ");
        sb.append(mo8168i);
        sb.append(" where ");
        throw new IllegalArgumentException(AbstractC0804Lz.m4595l(str, " is the enum parameter", sb).toString());
    }

    /* renamed from: h */
    public Enum m62h(String str, Enum[] enumArr) {
        Enum r3;
        int length = enumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                r3 = null;
                break;
            }
            r3 = enumArr[i];
            if (AbstractC10379bz0.m10859k(r3.name(), str)) {
                break;
            }
            i++;
        }
        if (r3 != null) {
            return r3;
        }
        throw new EnumNoSuchValueException("'" + ((Object) str) + "' is not present in " + ((XD0) this.f8b).mo8168i() + " enum, it must be one of: " + AbstractC7626li.m32268F0(enumArr, ", ", null, null, new C0301Eb(22), 30), null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0079, code lost:
    
        if (r4 == false) goto L25;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.XD1 m63i(com.facebook.react.bridge.ReadableMap r10, p000.C6709hg r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.A10.m63i(com.facebook.react.bridge.ReadableMap, hg, boolean):XD1");
    }

    public A10(C12446og2 c12446og2, InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
        this.f8b = c12446og2;
        this.f9c = interfaceC14176zF0;
        this.f10d = AbstractC13019s81.m34078U(new C6552fG(this, 24));
    }
}
