package p000;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.RemoteException;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* renamed from: nz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12336nz0 {

    /* renamed from: o */
    public static final String[] f53670o = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a */
    public final AbstractC13372uJ1 f53671a;

    /* renamed from: b */
    public final HashMap f53672b;

    /* renamed from: c */
    public final HashMap f53673c;

    /* renamed from: d */
    public final LinkedHashMap f53674d;

    /* renamed from: e */
    public final String[] f53675e;

    /* renamed from: f */
    public final AtomicBoolean f53676f = new AtomicBoolean(false);

    /* renamed from: g */
    public volatile boolean f53677g;

    /* renamed from: h */
    public volatile A32 f53678h;

    /* renamed from: i */
    public final C12273ne0 f53679i;

    /* renamed from: j */
    public final C10928fL1 f53680j;

    /* renamed from: k */
    public C13734wb0 f53681k;

    /* renamed from: l */
    public final Object f53682l;

    /* renamed from: m */
    public final Object f53683m;

    /* renamed from: n */
    public final RunnableC1464W3 f53684n;

    public C12336nz0(AbstractC13372uJ1 abstractC13372uJ1, HashMap hashMap, HashMap hashMap2, String... strArr) {
        String str;
        this.f53671a = abstractC13372uJ1;
        this.f53672b = hashMap;
        this.f53673c = hashMap2;
        int length = strArr.length;
        C12273ne0 c12273ne0 = new C12273ne0();
        c12273ne0.f53351b = new long[length];
        c12273ne0.f53352c = new boolean[length];
        c12273ne0.f53353d = new int[length];
        this.f53679i = c12273ne0;
        AbstractC10379bz0.m10864p(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f53680j = new C10928fL1();
        this.f53682l = new Object();
        this.f53683m = new Object();
        this.f53674d = new LinkedHashMap();
        int length2 = strArr.length;
        String[] strArr2 = new String[length2];
        for (int i = 0; i < length2; i++) {
            String str2 = strArr[i];
            Locale locale = Locale.US;
            String m35723i = AbstractC8432xM.m35723i(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)");
            this.f53674d.put(m35723i, Integer.valueOf(i));
            String str3 = (String) this.f53672b.get(strArr[i]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                AbstractC10379bz0.m10864p(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                m35723i = str;
            }
            strArr2[i] = m35723i;
        }
        this.f53675e = strArr2;
        for (Map.Entry entry : this.f53672b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String m35723i2 = AbstractC8432xM.m35723i(locale2, "US", str4, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f53674d.containsKey(m35723i2)) {
                String lowerCase = ((String) entry.getKey()).toLowerCase(locale2);
                AbstractC10379bz0.m10864p(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f53674d;
                linkedHashMap.put(lowerCase, AbstractC10949fW0.m29435h0(m35723i2, linkedHashMap));
            }
        }
        this.f53684n = new RunnableC1464W3(this, 21);
    }

    /* renamed from: a */
    public final void m32882a(L21 l21) {
        Object obj;
        C12173mz0 c12173mz0;
        boolean z;
        String[] strArr = l21.f8387a;
        HashMap hashMap = this.f53673c;
        C10126aS1 c10126aS1 = new C10126aS1();
        for (String str : strArr) {
            Locale locale = Locale.US;
            if (hashMap.containsKey(AbstractC8432xM.m35723i(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"))) {
                String lowerCase = str.toLowerCase(locale);
                AbstractC10379bz0.m10864p(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                Object obj2 = hashMap.get(lowerCase);
                AbstractC10379bz0.m10862n(obj2);
                c10126aS1.addAll((Collection) obj2);
            } else {
                c10126aS1.add(str);
            }
        }
        Object[] array = AbstractC13019s81.m34104k(c10126aS1).toArray(new String[0]);
        AbstractC10379bz0.m10863o(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr2 = (String[]) array;
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str2 : strArr2) {
            LinkedHashMap linkedHashMap = this.f53674d;
            Locale locale2 = Locale.US;
            Integer num = (Integer) linkedHashMap.get(AbstractC8432xM.m35723i(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)"));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            arrayList.add(num);
        }
        int[] m34824t1 = AbstractC8207tz.m34824t1(arrayList);
        C12173mz0 c12173mz02 = new C12173mz0(l21, m34824t1, strArr2);
        synchronized (this.f53680j) {
            C10928fL1 c10928fL1 = this.f53680j;
            C10438cL1 mo5874a = c10928fL1.mo5874a(l21);
            if (mo5874a != null) {
                obj = mo5874a.f22430b;
            } else {
                C10438cL1 c10438cL1 = new C10438cL1(l21, c12173mz02);
                c10928fL1.f44904d++;
                C10438cL1 c10438cL12 = c10928fL1.f44902b;
                if (c10438cL12 == null) {
                    c10928fL1.f44901a = c10438cL1;
                    c10928fL1.f44902b = c10438cL1;
                } else {
                    c10438cL12.f22431c = c10438cL1;
                    c10438cL1.f22432d = c10438cL12;
                    c10928fL1.f44902b = c10438cL1;
                }
                obj = null;
            }
            c12173mz0 = (C12173mz0) obj;
        }
        if (c12173mz0 == null) {
            C12273ne0 c12273ne0 = this.f53679i;
            int[] copyOf = Arrays.copyOf(m34824t1, m34824t1.length);
            c12273ne0.getClass();
            AbstractC10379bz0.m10865q(copyOf, "tableIds");
            synchronized (c12273ne0) {
                z = false;
                for (int i : copyOf) {
                    long[] jArr = (long[]) c12273ne0.f53351b;
                    long j = jArr[i];
                    jArr[i] = 1 + j;
                    if (j == 0) {
                        c12273ne0.f53350a = true;
                        z = true;
                    }
                }
            }
            if (z) {
                AbstractC13372uJ1 abstractC13372uJ1 = this.f53671a;
                if (abstractC13372uJ1.isOpen()) {
                    m32887f(abstractC13372uJ1.getOpenHelper().mo29804U());
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m32883b() {
        if (!this.f53671a.isOpen()) {
            return false;
        }
        if (!this.f53677g) {
            this.f53671a.getOpenHelper().mo29804U();
        }
        if (this.f53677g) {
            return true;
        }
        AbstractC6925S.m30751h("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* renamed from: c */
    public final void m32884c(L21 l21) {
        C12173mz0 c12173mz0;
        boolean z;
        synchronized (this.f53680j) {
            c12173mz0 = (C12173mz0) this.f53680j.mo5875b(l21);
        }
        if (c12173mz0 != null) {
            C12273ne0 c12273ne0 = this.f53679i;
            int[] iArr = c12173mz0.f52849b;
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            c12273ne0.getClass();
            AbstractC10379bz0.m10865q(copyOf, "tableIds");
            synchronized (c12273ne0) {
                z = false;
                for (int i : copyOf) {
                    long[] jArr = (long[]) c12273ne0.f53351b;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        z = true;
                        c12273ne0.f53350a = true;
                    }
                }
            }
            if (z) {
                AbstractC13372uJ1 abstractC13372uJ1 = this.f53671a;
                if (abstractC13372uJ1.isOpen()) {
                    m32887f(abstractC13372uJ1.getOpenHelper().mo29804U());
                }
            }
        }
    }

    /* renamed from: d */
    public final void m32885d(InterfaceC13494v32 interfaceC13494v32, int i) {
        interfaceC13494v32.mo11082m("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.f53675e[i];
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = f53670o[i2];
            StringBuilder sb = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append(AbstractC11188gw2.m29873E(str, str2));
            sb.append(" AFTER ");
            sb.append(str2);
            AbstractC8432xM.m35733s(i, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ", sb);
            sb.append(" AND invalidated = 0; END");
            String sb2 = sb.toString();
            AbstractC10379bz0.m10864p(sb2, "StringBuilder().apply(builderAction).toString()");
            interfaceC13494v32.mo11082m(sb2);
        }
    }

    /* renamed from: e */
    public final void m32886e() {
        C13734wb0 c13734wb0 = this.f53681k;
        if (c13734wb0 != null && ((AtomicBoolean) c13734wb0.f59807i).compareAndSet(false, true)) {
            C12336nz0 c12336nz0 = (C12336nz0) c13734wb0.f59801c;
            L21 l21 = (L21) c13734wb0.f59804f;
            if (l21 == null) {
                AbstractC10379bz0.m10851d0("observer");
                throw null;
            }
            c12336nz0.m32884c(l21);
            try {
                InterfaceC13118sn0 interfaceC13118sn0 = (InterfaceC13118sn0) c13734wb0.f59805g;
                if (interfaceC13118sn0 != null) {
                    interfaceC13118sn0.mo5112e((M21) c13734wb0.f59806h, c13734wb0.f59799a);
                }
            } catch (RemoteException e) {
                AbstractC6925S.m30742A("ROOM", "Cannot unregister multi-instance invalidation callback", e);
            }
            ((Context) c13734wb0.f59803e).unbindService((N21) c13734wb0.f59808j);
        }
        this.f53681k = null;
    }

    /* renamed from: f */
    public final void m32887f(InterfaceC13494v32 interfaceC13494v32) {
        AbstractC10379bz0.m10865q(interfaceC13494v32, "database");
        if (interfaceC13494v32.mo11077b0()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.f53671a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.f53682l) {
                    int[] m32784k = this.f53679i.m32784k();
                    if (m32784k != null) {
                        if (interfaceC13494v32.mo11079e0()) {
                            interfaceC13494v32.mo11084u();
                        } else {
                            interfaceC13494v32.mo11080k();
                        }
                        try {
                            int length = m32784k.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length) {
                                int i3 = m32784k[i];
                                int i4 = i2 + 1;
                                if (i3 == 1) {
                                    m32885d(interfaceC13494v32, i2);
                                } else if (i3 == 2) {
                                    String str = this.f53675e[i2];
                                    String[] strArr = f53670o;
                                    for (int i5 = 0; i5 < 3; i5++) {
                                        String str2 = "DROP TRIGGER IF EXISTS " + AbstractC11188gw2.m29873E(str, strArr[i5]);
                                        AbstractC10379bz0.m10864p(str2, "StringBuilder().apply(builderAction).toString()");
                                        interfaceC13494v32.mo11082m(str2);
                                    }
                                }
                                i++;
                                i2 = i4;
                            }
                            interfaceC13494v32.mo11083t();
                            interfaceC13494v32.mo11085x();
                        } catch (Throwable th) {
                            interfaceC13494v32.mo11085x();
                            throw th;
                        }
                    }
                }
            } finally {
                closeLock$room_runtime_release.unlock();
            }
        } catch (SQLiteException e) {
            AbstractC6925S.m30752i("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        } catch (IllegalStateException e2) {
            AbstractC6925S.m30752i("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
        }
    }
}
