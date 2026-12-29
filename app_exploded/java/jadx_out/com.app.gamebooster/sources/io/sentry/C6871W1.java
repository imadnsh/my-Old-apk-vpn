package io.sentry;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import io.sentry.android.core.AbstractC6932Z;
import io.sentry.android.core.C6926T;
import io.sentry.android.replay.C7049c;
import io.sentry.cache.C7136g;
import io.sentry.cache.tape.InterfaceC7141e;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7271A;
import io.sentry.protocol.C7284c;
import io.sentry.transport.C7378q;
import io.sentry.util.AbstractC7388d;
import io.sentry.util.C7390f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.apache.commons.p027io.FileUtils;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.W1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6871W1 implements InterfaceC6805F2, InterfaceC7141e, InterfaceC7263p1 {

    /* renamed from: a */
    public final /* synthetic */ int f47565a;

    /* renamed from: b */
    public Object f47566b;

    public /* synthetic */ C6871W1(Object obj, int i) {
        this.f47565a = i;
        this.f47566b = obj;
    }

    /* renamed from: j */
    public static Boolean m30628j(String str, List list, List list2) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (str.startsWith((String) it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    /* renamed from: k */
    public static Long m30629k(String str) {
        String trim = str.trim();
        try {
            if (trim.endsWith("GB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * FileUtils.ONE_GB);
            }
            if (trim.endsWith("MB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1048576);
            }
            if (trim.endsWith("KB")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1024);
            }
            if (trim.endsWith("B")) {
                return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 1)));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: m */
    public static Double m30630m(String str) {
        String trim = str.trim();
        if (trim.equals("0")) {
            return Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        }
        if (trim.endsWith("ms")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)));
        }
        if (trim.endsWith("ns")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000000.0d);
        }
        if (trim.endsWith("us")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000.0d);
        }
        if (trim.endsWith("s")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 1)) * 1000.0d);
        }
        return null;
    }

    @Override // io.sentry.InterfaceC6805F2
    /* renamed from: a */
    public C7176g mo30452a(C7176g c7176g, C6826L c6826l) {
        AbstractC10379bz0.m10865q(c7176g, "breadcrumb");
        InterfaceC6805F2 interfaceC6805F2 = (InterfaceC6805F2) this.f47566b;
        if (interfaceC6805F2 != null) {
            c7176g = interfaceC6805F2.mo30452a(c7176g, c6826l);
        }
        if (c7176g == null || !(AbstractC10379bz0.m10859k(c7176g.f48728e, C5614g.f40092e) || AbstractC10379bz0.m10859k(c7176g.f48730g, C5614g.f40092e))) {
            return c7176g;
        }
        c6826l.m30524b("sentry:replayNetworkDetails");
        return c7176g;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: b */
    public InterfaceC7263p1 mo30631b(long j) {
        m30644r(Long.valueOf(j));
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    public InterfaceC7263p1 beginObject() {
        ((ArrayDeque) this.f47566b).addLast(new HashMap());
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: c */
    public InterfaceC7263p1 mo30632c(double d) {
        m30644r(Double.valueOf(d));
        return this;
    }

    @Override // io.sentry.cache.tape.InterfaceC7141e
    /* renamed from: d */
    public Object mo30633d(byte[] bArr) {
        C7136g c7136g = (C7136g) this.f47566b;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), C7136g.f48612f));
            try {
                C7176g c7176g = (C7176g) c7136g.f48615a.getSerializer().mo30581d(bufferedReader, C7176g.class);
                bufferedReader.close();
                return c7176g;
            } finally {
            }
        } catch (Throwable th) {
            c7136g.f48615a.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Error reading entity from scope cache", new Object[0]);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: e */
    public InterfaceC7263p1 mo30634e(boolean z) {
        m30644r(Boolean.valueOf(z));
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    public InterfaceC7263p1 endObject() {
        m30644r(((ArrayDeque) this.f47566b).removeLast());
        return this;
    }

    @Override // io.sentry.cache.tape.InterfaceC7141e
    /* renamed from: f */
    public void mo30635f(Comparable comparable, OutputStream outputStream) {
        C7176g c7176g = (C7176g) comparable;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, C7136g.f48612f));
        try {
            ((C7136g) this.f47566b).f48615a.getSerializer().mo30580c(c7176g, bufferedWriter);
            bufferedWriter.close();
        } catch (Throwable th) {
            try {
                bufferedWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: g */
    public void m30636g(AbstractC6932Z abstractC6932Z) {
        ((C6926T) this.f47566b).getClass();
        if (Build.VERSION.SDK_INT <= 28) {
            String callingPackage = abstractC6932Z.getCallingPackage();
            String packageName = abstractC6932Z.getContext().getPackageName();
            if (callingPackage == null || !callingPackage.equals(packageName)) {
                throw new SecurityException("Provider does not allow for granting of Uri permissions");
            }
        }
    }

    /* renamed from: h */
    public C7284c m30637h() {
        if (((C7284c) this.f47566b) == null) {
            this.f47566b = new C7284c();
        }
        return (C7284c) this.f47566b;
    }

    /* renamed from: i */
    public ArrayList m30638i(StackTraceElement[] stackTraceElementArr, boolean z) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    C7271A c7271a = new C7271A();
                    C6864U2 c6864u2 = (C6864U2) this.f47566b;
                    c7271a.f48930k = m30628j(className, c6864u2.getInAppIncludes(), c6864u2.getInAppExcludes());
                    c7271a.f48925f = className;
                    c7271a.f48924e = stackTraceElement.getMethodName();
                    c7271a.f48923d = stackTraceElement.getFileName();
                    if (stackTraceElement.getLineNumber() >= 0) {
                        c7271a.f48926g = Integer.valueOf(stackTraceElement.getLineNumber());
                    }
                    c7271a.f48932m = Boolean.valueOf(stackTraceElement.isNativeMethod());
                    arrayList.add(c7271a);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: l */
    public InterfaceC7263p1 mo30639l(String str) {
        ((ArrayDeque) this.f47566b).add(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: n */
    public InterfaceC7263p1 mo30640n(String str) {
        m30644r(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: o */
    public String mo30641o() {
        return null;
    }

    /* renamed from: p */
    public boolean m30642p(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        return ((Handler) this.f47566b).post(runnable);
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: q */
    public void mo30643q(String str) {
    }

    /* renamed from: r */
    public void m30644r(Object obj) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f47566b;
        Object peekLast = arrayDeque.peekLast();
        if (peekLast instanceof List) {
            ((List) peekLast).add(obj);
            return;
        }
        if (!(peekLast instanceof String)) {
            throw new IllegalStateException("Invalid stack state, expected array or string on top");
        }
        String str = (String) arrayDeque.removeLast();
        Object peekLast2 = arrayDeque.peekLast();
        if (peekLast2 == null) {
            throw new IllegalStateException("Stack is empty.");
        }
        if (!(peekLast2 instanceof Map)) {
            throw new IllegalStateException("Stack element is not a Map.");
        }
        ((Map) peekLast2).put(str, obj);
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: s */
    public InterfaceC7263p1 mo30645s(Number number) {
        m30644r(number);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    public void setLenient(boolean z) {
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: t */
    public InterfaceC7263p1 mo30646t() {
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: u */
    public /* bridge */ /* synthetic */ InterfaceC7263p1 mo30647u(ILogger iLogger, Object obj) {
        m30651y(iLogger, obj);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: v */
    public InterfaceC7263p1 mo30648v(Boolean bool) {
        m30644r(bool);
        return this;
    }

    /* renamed from: w */
    public void m30649w(ILogger iLogger, Collection collection) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f47566b;
        arrayDeque.add(new ArrayList());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m30651y(iLogger, it.next());
        }
        m30644r(arrayDeque.removeLast());
    }

    /* renamed from: x */
    public void m30650x(ILogger iLogger, Map map) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f47566b;
        arrayDeque.addLast(new HashMap());
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                arrayDeque.add((String) obj);
                m30651y(iLogger, map.get(obj));
            }
        }
        m30644r(arrayDeque.removeLast());
    }

    /* renamed from: y */
    public void m30651y(ILogger iLogger, Object obj) {
        if (obj == null) {
            m30644r(null);
            return;
        }
        if (obj instanceof Character) {
            m30644r(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            m30644r((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            m30644r((Boolean) obj);
            return;
        }
        if (obj instanceof Number) {
            m30644r((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                m30644r(AbstractC7152a.m31018E(((Date) obj).getTime()));
                return;
            } catch (Exception e) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Error when serializing Date", e);
                m30644r(null);
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                m30644r(((TimeZone) obj).getID());
                return;
            } catch (Exception e2) {
                iLogger.mo30504f(EnumC7361t2.ERROR, "Error when serializing TimeZone", e2);
                m30644r(null);
                return;
            }
        }
        if (obj instanceof InterfaceC6831M0) {
            ((InterfaceC6831M0) obj).serialize(this, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            m30649w(iLogger, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            m30649w(iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            m30650x(iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            m30644r(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            m30649w(iLogger, AbstractC7388d.m31287a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            m30644r(Boolean.valueOf(((AtomicBoolean) obj).get()));
            return;
        }
        if (obj instanceof URI) {
            m30644r(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            m30644r(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            m30644r(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            m30644r(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            m30650x(iLogger, AbstractC7388d.m31290d((Calendar) obj));
        } else if (obj.getClass().isEnum()) {
            m30644r(obj.toString());
        } else {
            iLogger.mo30505i(EnumC7361t2.WARNING, "Failed serializing unknown object.", obj);
        }
    }

    public C6871W1(String str) {
        this.f47565a = 11;
        this.f47566b = new File(str);
    }

    public C6871W1(C7049c c7049c, InterfaceC6805F2 interfaceC6805F2) {
        this.f47565a = 4;
        this.f47566b = interfaceC6805F2;
    }

    public C6871W1(int i) {
        this.f47565a = i;
        switch (i) {
            case 3:
                this.f47566b = new C6926T((ILogger) C6878Y0.f47582a);
                break;
            case 7:
                Looper mainLooper = Looper.getMainLooper();
                AbstractC10379bz0.m10864p(mainLooper, "getMainLooper(...)");
                this.f47566b = new Handler(mainLooper);
                break;
            case 9:
                this.f47566b = new C7390f(new C6787B0(18));
                break;
            case 10:
                this.f47566b = new C7378q();
                break;
        }
    }

    public C6871W1(HashMap hashMap) {
        this.f47565a = 12;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f47566b = arrayDeque;
        arrayDeque.addLast(hashMap);
    }
}
