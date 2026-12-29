package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: wR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C13713wR0 implements Function1 {

    /* renamed from: a */
    public final C14038yR0 f59728a;

    /* renamed from: b */
    public final ConcurrentHashMap f59729b;

    /* renamed from: c */
    public final Function1 f59730c;

    public C13713wR0(C14038yR0 c14038yR0, ConcurrentHashMap concurrentHashMap, Function1 function1) {
        this.f59728a = c14038yR0;
        this.f59729b = concurrentHashMap;
        this.f59730c = function1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m35391a(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = AdaptyImmutableMapTypeAdapterFactory.MAP;
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* renamed from: b */
    public final AssertionError m35392b(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + EnumC13876xR0.f60373b + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f59728a);
        C14038yR0.m36091e(assertionError);
        return assertionError;
    }

    /* renamed from: c */
    public final AssertionError m35393c(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f59728a);
        C14038yR0.m36091e(assertionError);
        return assertionError;
    }

    /* renamed from: d */
    public final AssertionError m35394d(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + this.f59728a, th);
        C14038yR0.m36091e(assertionError);
        return assertionError;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        AssertionError m35394d;
        Object obj2 = AbstractC12586pY0.f54874e;
        C14038yR0 c14038yR0 = this.f59728a;
        C6505eZ c6505eZ = c14038yR0.f61142b;
        DU1 du1 = c14038yR0.f61141a;
        ConcurrentHashMap concurrentHashMap = this.f59729b;
        Object obj3 = concurrentHashMap.get(obj);
        EnumC13876xR0 enumC13876xR0 = EnumC13876xR0.f60373b;
        if (obj3 != null && obj3 != enumC13876xR0) {
            AbstractC12586pY0.m33269L(obj3);
            if (obj3 == obj2) {
                return null;
            }
            return obj3;
        }
        du1.lock();
        try {
            Object obj4 = concurrentHashMap.get(obj);
            EnumC13876xR0 enumC13876xR02 = EnumC13876xR0.f60374c;
            if (obj4 == enumC13876xR0) {
                C0990Op mo33226d = c14038yR0.mo33226d(obj, "");
                if (mo33226d == null) {
                    m35391a(3);
                    throw null;
                }
                if (!mo33226d.f11155b) {
                    return mo33226d.f11156c;
                }
                obj4 = enumC13876xR02;
            }
            if (obj4 == enumC13876xR02) {
                C0990Op mo33226d2 = c14038yR0.mo33226d(obj, "");
                if (mo33226d2 == null) {
                    m35391a(3);
                    throw null;
                }
                if (!mo33226d2.f11155b) {
                    return mo33226d2.f11156c;
                }
            }
            if (obj4 != null) {
                AbstractC12586pY0.m33269L(obj4);
                return obj4 != obj2 ? obj4 : null;
            }
            try {
                concurrentHashMap.put(obj, enumC13876xR0);
                Object invoke = this.f59730c.invoke(obj);
                if (invoke != null) {
                    obj2 = invoke;
                }
                Object put = concurrentHashMap.put(obj, obj2);
                if (put == enumC13876xR0) {
                    return invoke;
                }
                r6 = m35393c(obj, put);
                throw r6;
            } catch (Throwable th) {
                if (AbstractC6490eM.m29055Y(th)) {
                    try {
                        Object remove = concurrentHashMap.remove(obj);
                        if (remove != enumC13876xR0) {
                            throw m35392b(obj, remove);
                        }
                        throw th;
                    } finally {
                    }
                }
                if (th == r6) {
                    try {
                        concurrentHashMap.remove(obj);
                        c6505eZ.getClass();
                        throw th;
                    } finally {
                    }
                }
                Object put2 = concurrentHashMap.put(obj, new Jv2(th));
                if (put2 != enumC13876xR0) {
                    throw m35393c(obj, put2);
                }
                c6505eZ.getClass();
                throw th;
            }
        } finally {
            du1.unlock();
        }
    }
}
