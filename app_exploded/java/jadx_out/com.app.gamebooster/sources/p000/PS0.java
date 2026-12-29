package p000;

import android.util.Log;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PS0 {

    /* renamed from: b */
    public static InterfaceC9864Wl0 f11579b;

    /* renamed from: d */
    public static volatile InterfaceC11648jn0 f11581d;

    /* renamed from: a */
    public static final PS0 f11578a = new PS0();

    /* renamed from: c */
    public static final CopyOnWriteArraySet f11580c = new CopyOnWriteArraySet();

    /* renamed from: e */
    public static volatile Function1 f11582e = C1031a.f11586i;

    /* renamed from: f */
    public static final C8224uF f11583f = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), AbstractC0624JU.f7176a));

    /* renamed from: g */
    public static EnumC10941fS0 f11584g = EnumC10941fS0.WARN;

    /* renamed from: h */
    public static EnumC10941fS0 f11585h = EnumC10941fS0.NONE;

    /* renamed from: PS0$a */
    public static final class C1031a extends EI0 implements Function1 {

        /* renamed from: i */
        public static final C1031a f11586i = new C1031a();

        public C1031a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AbstractC10379bz0.m10865q((EnumC10941fS0) obj, "it");
            return Boolean.FALSE;
        }
    }

    private PS0() {
    }

    /* renamed from: a */
    public static final void m5634a(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "message");
        m5638e(EnumC10941fS0.DEBUG, str, th);
    }

    /* renamed from: b */
    public static final void m5635b(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "message");
        m5638e(EnumC10941fS0.ERROR, str, th);
    }

    /* renamed from: c */
    public static final void m5636c(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "message");
        m5638e(EnumC10941fS0.INFO, str, th);
    }

    /* renamed from: d */
    public static final void m5637d(EnumC10941fS0 enumC10941fS0, String str) {
        AbstractC10379bz0.m10865q(enumC10941fS0, "level");
        AbstractC10379bz0.m10865q(str, "message");
        m5638e(enumC10941fS0, str, null);
    }

    /* renamed from: e */
    public static final void m5638e(EnumC10941fS0 enumC10941fS0, String str, Throwable th) {
        String str2;
        AbstractC10379bz0.m10865q(enumC10941fS0, "level");
        AbstractC10379bz0.m10865q(str, "message");
        String str3 = C5126m4.j.f36037d + Thread.currentThread().getName() + "] " + str;
        f11578a.getClass();
        if (enumC10941fS0.compareTo(f11584g) < 1) {
            switch (MS0.f9360a[enumC10941fS0.ordinal()]) {
                case 1:
                    Log.v("OneSignal", str3, th);
                    break;
                case 2:
                    Log.d("OneSignal", str3, th);
                    break;
                case 3:
                    Log.i("OneSignal", str3, th);
                    break;
                case 4:
                    AbstractC6925S.m30742A("OneSignal", str3, th);
                    break;
                case 5:
                case 6:
                    AbstractC6925S.m30752i("OneSignal", str3, th);
                    break;
            }
        }
        if (enumC10941fS0.compareTo(f11585h) < 1) {
            try {
                String m35973e0 = AbstractC13977y12.m35973e0(str3 + '\n');
                if (th != null) {
                    String str4 = m35973e0 + th.getMessage();
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    m35973e0 = str4 + stringWriter;
                }
                LV1.m4382g0(new OS0(enumC10941fS0, m35973e0, null));
            } catch (Throwable th2) {
                AbstractC6925S.m30752i("OneSignal", "Error showing logging message.", th2);
            }
        }
        f11578a.getClass();
        CopyOnWriteArraySet copyOnWriteArraySet = f11580c;
        if (!copyOnWriteArraySet.isEmpty()) {
            if (th != null) {
                str2 = str3 + '\n' + Log.getStackTraceString(th);
            } else {
                str2 = str3;
            }
            Iterator it = copyOnWriteArraySet.iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                new C9905Xe1(enumC10941fS0, str2);
                throw null;
            }
        }
        InterfaceC11648jn0 interfaceC11648jn0 = f11581d;
        if (interfaceC11648jn0 == null || enumC10941fS0 == EnumC10941fS0.NONE || !((Boolean) f11582e.invoke(enumC10941fS0)).booleanValue()) {
            return;
        }
        AbstractC13263th0.m34687G(f11583f, null, null, new NS0(interfaceC11648jn0, enumC10941fS0, str3, th, null), 3);
    }

    /* renamed from: f */
    public static void m5639f(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        m5638e(EnumC10941fS0.VERBOSE, str, null);
    }

    /* renamed from: g */
    public static final void m5640g(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "message");
        m5638e(EnumC10941fS0.WARN, str, th);
    }
}
