package p000;

import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.ironsource.mediationsdk.logger.IronLog;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.nio.channels.SelectableChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import okio.Path;

/* renamed from: xM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract /* synthetic */ class AbstractC8432xM {
    /* renamed from: a */
    public static /* synthetic */ boolean m35715a(int i) {
        if (i == 1 || i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            return true;
        }
        throw null;
    }

    /* renamed from: b */
    public static int m35716b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    /* renamed from: c */
    public static String m35717c(int i, String str, String str2, String str3) {
        return str + i + str2 + str3;
    }

    /* renamed from: d */
    public static String m35718d(File file, String str) {
        return str + file;
    }

    /* renamed from: e */
    public static String m35719e(String str) {
        String uuid = UUID.randomUUID().toString();
        AbstractC10379bz0.m10864p(uuid, str);
        return uuid;
    }

    /* renamed from: f */
    public static String m35720f(String str, AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, String str2) {
        return str + abstractComponentCallbacksC1822o + str2;
    }

    /* renamed from: g */
    public static String m35721g(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: h */
    public static String m35722h(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    /* renamed from: i */
    public static String m35723i(Locale locale, String str, String str2, Locale locale2, String str3) {
        AbstractC10379bz0.m10864p(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        AbstractC10379bz0.m10864p(lowerCase, str3);
        return lowerCase;
    }

    /* renamed from: j */
    public static String m35724j(Path path, String str) {
        return str + path;
    }

    /* renamed from: k */
    public static StringBuilder m35725k(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* renamed from: l */
    public static ArrayList m35726l(C6548fC c6548fC, int i) {
        c6548fC.m29338Z(i);
        return new ArrayList();
    }

    /* renamed from: m */
    public static Map m35727m() {
        return Collections.synchronizedMap(new HashMap());
    }

    /* renamed from: n */
    public static Pair m35728n(int i, int i2, Integer num) {
        return new Pair(new AV1(i, i2), num);
    }

    /* renamed from: o */
    public static Pair m35729o(int i, C1710Zp c1710Zp) {
        return new Pair(c1710Zp, new C11575jJ0(i));
    }

    /* renamed from: p */
    public static Pair m35730p(int i, C0214DE c0214de) {
        return new Pair(c0214de, new C0147CE(i));
    }

    /* renamed from: q */
    public static Pair m35731q(int i, C10436cK1 c10436cK1) {
        return new Pair(c10436cK1, new C11575jJ0(i));
    }

    /* renamed from: r */
    public static /* synthetic */ void m35732r(int i, String str) {
        if (i != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(AbstractC10379bz0.m10818A(str));
        AbstractC10379bz0.m10840W(nullPointerException, AbstractC10379bz0.class.getName());
        throw nullPointerException;
    }

    /* renamed from: s */
    public static void m35733s(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
    }

    /* renamed from: t */
    public static void m35734t(String str, String str2, String str3, Exception exc) {
        AbstractC6925S.m30752i(str3, str + str2, exc);
    }

    /* renamed from: u */
    public static void m35735u(StringBuilder sb, String str, String str2, IronLog ironLog) {
        sb.append(str);
        sb.append(str2);
        ironLog.verbose(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public static /* synthetic */ void m35736v(SelectableChannel selectableChannel) {
        boolean isTerminated;
        if (selectableChannel instanceof AutoCloseable) {
            selectableChannel.close();
            return;
        }
        if (!(selectableChannel instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) selectableChannel;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: w */
    public static /* synthetic */ void m35737w(int i, String str) {
        if (i != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(AbstractC0804Lz.m4593j(str, " must not be null"));
        AbstractC10379bz0.m10840W(nullPointerException, AbstractC10379bz0.class.getName());
        throw nullPointerException;
    }

    /* renamed from: x */
    public static /* synthetic */ String m35738x(int i) {
        switch (i) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    /* renamed from: y */
    public static /* synthetic */ String m35739y(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
