package p000;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;

/* renamed from: yR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C14038yR0 implements V02 {

    /* renamed from: d */
    public static final String f61139d = AbstractC13814x12.m35623i1(C14038yR0.class.getCanonicalName(), ".", "");

    /* renamed from: e */
    public static final C12572pR0 f61140e = new C12572pR0("NO_LOCKS", C14046yV0.f61208s);

    /* renamed from: a */
    public final DU1 f61141a;

    /* renamed from: b */
    public final C6505eZ f61142b;

    /* renamed from: c */
    public final String f61143c;

    public C14038yR0(String str) {
        this(str, new T41(new ReentrantLock(), 12));
    }

    /* renamed from: e */
    public static void m36091e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (!stackTrace[i].getClassName().startsWith(f61139d)) {
                break;
            } else {
                i++;
            }
        }
        List subList = Arrays.asList(stackTrace).subList(i, length);
        assertionError.setStackTrace((StackTraceElement[]) subList.toArray(new StackTraceElement[subList.size()]));
    }

    /* renamed from: a */
    public final C13550vR0 m36092a(InterfaceC13254te0 interfaceC13254te0) {
        return new C13550vR0(this, interfaceC13254te0);
    }

    /* renamed from: b */
    public final C13061sR0 m36093b(Function1 function1) {
        return new C13061sR0(this, new ConcurrentHashMap(3, 1.0f, 2), function1, 1);
    }

    /* renamed from: c */
    public final C13713wR0 m36094c(Function1 function1) {
        return new C13713wR0(this, new ConcurrentHashMap(3, 1.0f, 2), function1);
    }

    /* renamed from: d */
    public C0990Op mo33226d(Object obj, String str) {
        StringBuilder sb = new StringBuilder("Recursion detected ");
        sb.append(str);
        sb.append(obj == null ? "" : AbstractC8323vk.m35201l(obj, "on input: "));
        sb.append(" under ");
        sb.append(this);
        AssertionError assertionError = new AssertionError(sb.toString());
        m36091e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return AbstractC0804Lz.m4595l(this.f61143c, ")", sb);
    }

    public C14038yR0(String str, DU1 du1) {
        C6505eZ c6505eZ = C6505eZ.f44222f;
        this.f61141a = du1;
        this.f61142b = c6505eZ;
        this.f61143c = str;
    }
}
