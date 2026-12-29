package p000;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.CollectionElementCastException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: ji */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7487ji extends AbstractC8031rY {

    /* renamed from: a */
    public final /* synthetic */ int f50245a;

    /* renamed from: b */
    public final InterfaceC14176zF0 f50246b;

    /* renamed from: c */
    public final Object f50247c;

    public C7487ji(C12446og2 c12446og2, InterfaceC14176zF0 interfaceC14176zF0, int i) {
        InterfaceC14176zF0 interfaceC14176zF02;
        this.f50245a = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "listType");
                this.f50246b = interfaceC14176zF0;
                InterfaceC14176zF0 interfaceC14176zF03 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF0.mo493j())).f4865b;
                if (interfaceC14176zF03 == null) {
                    throw new IllegalArgumentException("The list type should contain the type of elements.");
                }
                this.f50247c = c12446og2.mo32512a(interfaceC14176zF03);
                return;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "mapType");
                this.f50246b = interfaceC14176zF0;
                InterfaceC14176zF0 interfaceC14176zF04 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF0.mo493j())).f4865b;
                if (!AbstractC10379bz0.m10859k(interfaceC14176zF04 != null ? interfaceC14176zF04.mo492f() : null, IF1.f6249a.mo3768b(String.class))) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4810q(AbstractC8207tz.m34795Q0(interfaceC14176zF0.mo493j()), "The map key type should be String, but received ", ".").toString());
                }
                GF0 gf0 = (GF0) AbstractC8207tz.m34798T0(1, interfaceC14176zF0.mo493j());
                interfaceC14176zF02 = gf0 != null ? gf0.f4865b : null;
                if (interfaceC14176zF02 == null) {
                    throw new IllegalArgumentException("The map type should contain the key type.");
                }
                this.f50247c = c12446og2.mo32512a(interfaceC14176zF02);
                return;
            case 3:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "setType");
                this.f50246b = interfaceC14176zF0;
                InterfaceC14176zF0 interfaceC14176zF05 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF0.mo493j())).f4865b;
                if (interfaceC14176zF05 == null) {
                    throw new IllegalArgumentException("The set type should contain the type of elements.");
                }
                this.f50247c = c12446og2.mo32512a(interfaceC14176zF05);
                return;
            case 4:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "pairType");
                this.f50246b = interfaceC14176zF0;
                GF0 gf02 = (GF0) AbstractC8207tz.m34798T0(0, interfaceC14176zF0.mo493j());
                InterfaceC14176zF0 interfaceC14176zF06 = gf02 != null ? gf02.f4865b : null;
                if (interfaceC14176zF06 == null) {
                    throw new IllegalArgumentException("The pair type should contain the type of the first parameter.");
                }
                InterfaceC11955lg2 mo32512a = c12446og2.mo32512a(interfaceC14176zF06);
                GF0 gf03 = (GF0) AbstractC8207tz.m34798T0(1, interfaceC14176zF0.mo493j());
                interfaceC14176zF02 = gf03 != null ? gf03.f4865b : null;
                if (interfaceC14176zF02 == null) {
                    throw new IllegalArgumentException("The pair type should contain the type of the second parameter.");
                }
                this.f50247c = Uv2.m7484S(mo32512a, c12446og2.mo32512a(interfaceC14176zF02));
                return;
            default:
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "arrayType");
                this.f50246b = interfaceC14176zF0;
                GF0 gf04 = (GF0) AbstractC8207tz.m34797S0(interfaceC14176zF0.mo493j());
                interfaceC14176zF02 = gf04 != null ? gf04.f4865b : null;
                if (interfaceC14176zF02 == null) {
                    throw new IllegalArgumentException("The array type should contain the type of the elements.");
                }
                this.f50247c = c12446og2.mo32512a(interfaceC14176zF02);
                return;
        }
    }

    @Override // p000.AbstractC13348u91, p000.InterfaceC11955lg2
    /* renamed from: b */
    public final boolean mo57b() {
        switch (this.f50245a) {
        }
        return ((InterfaceC11955lg2) this.f50247c).mo57b();
    }

    @Override // p000.InterfaceC11955lg2
    /* renamed from: c */
    public final ExpectedType mo58c() {
        switch (this.f50245a) {
            case 0:
                ExpectedType mo58c = ((InterfaceC11955lg2) this.f50247c).mo58c();
                AbstractC10379bz0.m10865q(mo58c, "parameterType");
                return new ExpectedType(new SingleType(EnumC6422dH.f43286p, new ExpectedType[]{mo58c}));
            case 1:
                ExpectedType mo58c2 = ((InterfaceC11955lg2) this.f50247c).mo58c();
                AbstractC10379bz0.m10865q(mo58c2, "parameterType");
                return new ExpectedType(new SingleType(EnumC6422dH.f43287q, new ExpectedType[]{mo58c2}));
            case 2:
                ExpectedType mo58c3 = ((InterfaceC11955lg2) this.f50247c).mo58c();
                AbstractC10379bz0.m10865q(mo58c3, "valueType");
                return new ExpectedType(new SingleType(EnumC6422dH.f43288r, new ExpectedType[]{mo58c3}));
            case 3:
                ExpectedType mo58c4 = ((InterfaceC11955lg2) this.f50247c).mo58c();
                AbstractC10379bz0.m10865q(mo58c4, "parameterType");
                return new ExpectedType(new SingleType(EnumC6422dH.f43287q, new ExpectedType[]{mo58c4}));
            default:
                return new ExpectedType(new SingleType(EnumC6422dH.f43281k, null));
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: e */
    public final Object mo59e(Object obj, C6709hg c6709hg, boolean z) {
        CodedException codedException;
        Object next;
        CollectionElementCastException collectionElementCastException;
        CodedException codedException2;
        switch (this.f50245a) {
            case 0:
                InterfaceC11955lg2 interfaceC11955lg2 = (InterfaceC11955lg2) this.f50247c;
                if (interfaceC11955lg2.mo57b() && !z) {
                    return (Object[]) obj;
                }
                Object[] objArr = (Object[]) obj;
                ArrayList arrayList = new ArrayList(objArr.length);
                for (Object obj2 : objArr) {
                    try {
                        arrayList.add(interfaceC11955lg2.mo1262a(obj2, c6709hg, z));
                    } catch (Throwable th) {
                        if (th instanceof CodedException) {
                            codedException = (CodedException) th;
                        } else if (th instanceof expo.modules.core.errors.CodedException) {
                            expo.modules.core.errors.CodedException codedException3 = (expo.modules.core.errors.CodedException) th;
                            codedException = new CodedException(codedException3.mo29222a(), codedException3.getMessage(), codedException3.getCause());
                        } else {
                            codedException = new UnexpectedException(th);
                        }
                        InterfaceC14176zF0 interfaceC14176zF0 = this.f50246b;
                        InterfaceC14176zF0 interfaceC14176zF02 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF0.mo493j())).f4865b;
                        AbstractC10379bz0.m10862n(interfaceC14176zF02);
                        AbstractC10379bz0.m10862n(obj2);
                        throw new CollectionElementCastException(interfaceC14176zF0, interfaceC14176zF02, IF1.f6249a.mo3768b(obj2.getClass()), codedException);
                    }
                }
                return arrayList.toArray(new Object[0]);
            case 1:
                InterfaceC11955lg2 interfaceC11955lg22 = (InterfaceC11955lg2) this.f50247c;
                if (interfaceC11955lg22.mo57b() && !z) {
                    return (List) obj;
                }
                List list = (List) obj;
                ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    try {
                        arrayList2.add(interfaceC11955lg22.mo1262a(next, c6709hg, z));
                    } finally {
                    }
                }
                return arrayList2;
            case 2:
                InterfaceC11955lg2 interfaceC11955lg23 = (InterfaceC11955lg2) this.f50247c;
                if (interfaceC11955lg23.mo57b() && !z) {
                    return (Map) obj;
                }
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    try {
                        linkedHashMap.put(key, interfaceC11955lg23.mo1262a(value, c6709hg, z));
                    } catch (Throwable th2) {
                        if (th2 instanceof CodedException) {
                            codedException2 = (CodedException) th2;
                        } else if (th2 instanceof expo.modules.core.errors.CodedException) {
                            expo.modules.core.errors.CodedException codedException4 = (expo.modules.core.errors.CodedException) th2;
                            codedException2 = new CodedException(codedException4.mo29222a(), codedException4.getMessage(), codedException4.getCause());
                        } else {
                            codedException2 = new UnexpectedException(th2);
                        }
                        InterfaceC14176zF0 interfaceC14176zF03 = this.f50246b;
                        InterfaceC14176zF0 interfaceC14176zF04 = ((GF0) interfaceC14176zF03.mo493j().get(1)).f4865b;
                        AbstractC10379bz0.m10862n(interfaceC14176zF04);
                        AbstractC10379bz0.m10862n(value);
                        throw new CollectionElementCastException(interfaceC14176zF03, interfaceC14176zF04, IF1.f6249a.mo3768b(value.getClass()), codedException2);
                    }
                }
                return linkedHashMap;
            case 3:
                InterfaceC11955lg2 interfaceC11955lg24 = (InterfaceC11955lg2) this.f50247c;
                if (interfaceC11955lg24.mo57b() && !z) {
                    return AbstractC8207tz.m34829y1((List) obj);
                }
                List list2 = (List) obj;
                ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    next = it2.next();
                    try {
                        arrayList3.add(interfaceC11955lg24.mo1262a(next, c6709hg, z));
                    } finally {
                    }
                }
                return AbstractC8207tz.m34829y1(arrayList3);
            default:
                if (!(obj instanceof ReadableArray)) {
                    return (Pair) obj;
                }
                ReadableArray readableArray = (ReadableArray) obj;
                return new Pair(m31734g(c6709hg, readableArray, 0, z), m31734g(c6709hg, readableArray, 1, z));
        }
    }

    @Override // p000.AbstractC8031rY
    /* renamed from: f */
    public final Object mo60f(Dynamic dynamic, C6709hg c6709hg, boolean z) {
        Dynamic dynamic2;
        CodedException codedException;
        switch (this.f50245a) {
            case 0:
                ReadableArray asArray = dynamic.asArray();
                if (asArray == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size = asArray.size();
                InterfaceC14176zF0 interfaceC14176zF0 = ((GF0) AbstractC8207tz.m34795Q0(this.f50246b.mo493j())).f4865b;
                AbstractC10379bz0.m10862n(interfaceC14176zF0);
                InterfaceC11728kE0 mo492f = interfaceC14176zF0.mo492f();
                AbstractC10379bz0.m10863o(mo492f, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
                Object newInstance = Array.newInstance((Class<?>) AbstractC13019s81.m34065H((XD0) mo492f), size);
                AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) newInstance;
                int size2 = asArray.size();
                for (int i = 0; i < size2; i++) {
                    dynamic2 = asArray.getDynamic(i);
                    try {
                        Object mo1262a = ((InterfaceC11955lg2) this.f50247c).mo1262a(dynamic2, c6709hg, z);
                        dynamic2.recycle();
                        objArr[i] = mo1262a;
                    } finally {
                    }
                }
                return objArr;
            case 1:
                InterfaceC11955lg2 interfaceC11955lg2 = (InterfaceC11955lg2) this.f50247c;
                ReadableType type = dynamic.getType();
                ReadableType readableType = ReadableType.Array;
                InterfaceC14176zF0 interfaceC14176zF02 = this.f50246b;
                if (type != readableType) {
                    try {
                        return Uv2.m7483R(interfaceC11955lg2.mo1262a(dynamic, c6709hg, z));
                    } catch (Throwable th) {
                        if (th instanceof CodedException) {
                            codedException = (CodedException) th;
                        } else if (th instanceof expo.modules.core.errors.CodedException) {
                            expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                            codedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
                        } else {
                            codedException = new UnexpectedException(th);
                        }
                        InterfaceC14176zF0 interfaceC14176zF03 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF02.mo493j())).f4865b;
                        AbstractC10379bz0.m10862n(interfaceC14176zF03);
                        throw new CollectionElementCastException(interfaceC14176zF02, interfaceC14176zF03, IF1.f6249a.mo3768b(dynamic.getClass()), codedException);
                    }
                }
                ReadableArray asArray2 = dynamic.asArray();
                if (asArray2 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size3 = asArray2.size();
                ArrayList arrayList = new ArrayList(size3);
                for (int i2 = 0; i2 < size3; i2++) {
                    dynamic2 = asArray2.getDynamic(i2);
                    try {
                        Object mo1262a2 = interfaceC11955lg2.mo1262a(dynamic2, c6709hg, z);
                        dynamic2.recycle();
                        arrayList.add(mo1262a2);
                    } finally {
                    }
                }
                return arrayList;
            case 2:
                ReadableMap asMap = dynamic.asMap();
                if (asMap == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableMap.class));
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Map.Entry<String, Object>> entryIterator = asMap.getEntryIterator();
                while (entryIterator.hasNext()) {
                    Map.Entry<String, Object> next = entryIterator.next();
                    String key = next.getKey();
                    DynamicFromObject dynamicFromObject = new DynamicFromObject(next.getValue());
                    try {
                        linkedHashMap.put(key, ((InterfaceC11955lg2) this.f50247c).mo1262a(dynamicFromObject, c6709hg, z));
                        dynamicFromObject.recycle();
                    } catch (Throwable th2) {
                        try {
                            CodedException codedException3 = !(th2 instanceof CodedException) ? th2 instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) th2).mo29222a(), ((expo.modules.core.errors.CodedException) th2).getMessage(), ((expo.modules.core.errors.CodedException) th2).getCause()) : new UnexpectedException(th2) : (CodedException) th2;
                            InterfaceC14176zF0 interfaceC14176zF04 = this.f50246b;
                            InterfaceC14176zF0 interfaceC14176zF05 = ((GF0) interfaceC14176zF04.mo493j().get(1)).f4865b;
                            AbstractC10379bz0.m10862n(interfaceC14176zF05);
                            throw new CollectionElementCastException(interfaceC14176zF04, interfaceC14176zF05, dynamicFromObject.getType(), codedException3);
                        } catch (Throwable th3) {
                            dynamicFromObject.recycle();
                            throw th3;
                        }
                    }
                }
                return linkedHashMap;
            case 3:
                ReadableArray asArray3 = dynamic.asArray();
                if (asArray3 == null) {
                    throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
                }
                int size4 = asArray3.size();
                ArrayList arrayList2 = new ArrayList(size4);
                for (int i3 = 0; i3 < size4; i3++) {
                    dynamic2 = asArray3.getDynamic(i3);
                    try {
                        Object mo1262a3 = ((InterfaceC11955lg2) this.f50247c).mo1262a(dynamic2, c6709hg, z);
                        dynamic2.recycle();
                        arrayList2.add(mo1262a3);
                    } catch (Throwable th4) {
                        try {
                            CodedException codedException4 = !(th4 instanceof CodedException) ? th4 instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) th4).mo29222a(), ((expo.modules.core.errors.CodedException) th4).getMessage(), ((expo.modules.core.errors.CodedException) th4).getCause()) : new UnexpectedException(th4) : (CodedException) th4;
                            InterfaceC14176zF0 interfaceC14176zF06 = this.f50246b;
                            InterfaceC14176zF0 interfaceC14176zF07 = ((GF0) AbstractC8207tz.m34795Q0(interfaceC14176zF06.mo493j())).f4865b;
                            AbstractC10379bz0.m10862n(interfaceC14176zF07);
                            throw new CollectionElementCastException(interfaceC14176zF06, interfaceC14176zF07, dynamic2.getType(), codedException4);
                        } finally {
                        }
                    }
                }
                return AbstractC8207tz.m34829y1(arrayList2);
            default:
                ReadableArray asArray4 = dynamic.asArray();
                if (asArray4 != null) {
                    return new Pair(m31734g(c6709hg, asArray4, 0, z), m31734g(c6709hg, asArray4, 1, z));
                }
                throw new DynamicCastException(IF1.f6249a.mo3768b(ReadableArray.class));
        }
    }

    /* renamed from: g */
    public Object m31734g(C6709hg c6709hg, ReadableArray readableArray, int i, boolean z) {
        Dynamic dynamic = readableArray.getDynamic(i);
        try {
            Object mo1262a = ((InterfaceC11955lg2) ((List) this.f50247c).get(i)).mo1262a(dynamic, c6709hg, z);
            dynamic.recycle();
            return mo1262a;
        } catch (Throwable th) {
            try {
                CodedException codedException = !(th instanceof CodedException) ? th instanceof expo.modules.core.errors.CodedException ? new CodedException(((expo.modules.core.errors.CodedException) th).mo29222a(), ((expo.modules.core.errors.CodedException) th).getMessage(), ((expo.modules.core.errors.CodedException) th).getCause()) : new UnexpectedException(th) : (CodedException) th;
                InterfaceC14176zF0 interfaceC14176zF0 = this.f50246b;
                InterfaceC14176zF0 interfaceC14176zF02 = ((GF0) interfaceC14176zF0.mo493j().get(i)).f4865b;
                AbstractC10379bz0.m10862n(interfaceC14176zF02);
                throw new CollectionElementCastException(interfaceC14176zF0, interfaceC14176zF02, dynamic.getType(), codedException);
            } catch (Throwable th2) {
                dynamic.recycle();
                throw th2;
            }
        }
    }
}
