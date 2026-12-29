package io.sentry.android.core.internal.threaddump;

import io.sentry.C6864U2;
import io.sentry.C6871W1;
import io.sentry.C7384u2;
import io.sentry.protocol.C7275E;
import io.sentry.util.AbstractC7386b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: io.sentry.android.core.internal.threaddump.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6973c {

    /* renamed from: h */
    public static final Pattern f48020h = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* renamed from: i */
    public static final Pattern f48021i = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");

    /* renamed from: j */
    public static final Pattern f48022j = Pattern.compile("----- pid (\\d+) at .*");

    /* renamed from: k */
    public static final Pattern f48023k = Pattern.compile("\\s*\\|\\s*sysTid=(\\d+).*");

    /* renamed from: l */
    public static final Pattern f48024l = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");

    /* renamed from: m */
    public static final Pattern f48025m = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");

    /* renamed from: n */
    public static final Pattern f48026n = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* renamed from: o */
    public static final Pattern f48027o = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: p */
    public static final Pattern f48028p = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: q */
    public static final Pattern f48029q = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: r */
    public static final Pattern f48030r = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: s */
    public static final Pattern f48031s = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* renamed from: t */
    public static final Pattern f48032t = Pattern.compile(" *- waiting to lock an unknown object");

    /* renamed from: u */
    public static final Pattern f48033u = Pattern.compile("\\s+");

    /* renamed from: a */
    public final C6864U2 f48034a;

    /* renamed from: b */
    public final boolean f48035b;

    /* renamed from: c */
    public Long f48036c;

    /* renamed from: d */
    public final C6871W1 f48037d;

    /* renamed from: g */
    public final C6871W1 f48040g = new C6871W1(2);

    /* renamed from: e */
    public final HashMap f48038e = new HashMap();

    /* renamed from: f */
    public final ArrayList f48039f = new ArrayList();

    public C6973c(C6864U2 c6864u2, boolean z) {
        this.f48034a = c6864u2;
        this.f48035b = z;
        this.f48037d = new C6871W1(c6864u2, 1);
    }

    /* renamed from: a */
    public static void m30822a(C7275E c7275e, C7384u2 c7384u2) {
        Map map = c7275e.f48957j;
        if (map == null) {
            map = new HashMap();
        }
        C7384u2 c7384u22 = (C7384u2) map.get(c7384u2.f49407b);
        if (c7384u22 != null) {
            c7384u22.f49406a = Math.max(c7384u22.f49406a, c7384u2.f49406a);
        } else {
            String str = c7384u2.f49407b;
            C7384u2 c7384u23 = new C7384u2();
            c7384u23.f49406a = c7384u2.f49406a;
            c7384u23.f49407b = str;
            c7384u23.f49408c = c7384u2.f49408c;
            c7384u23.f49409d = c7384u2.f49409d;
            c7384u23.f49410e = c7384u2.f49410e;
            c7384u23.f49411f = AbstractC7386b.m31276q(c7384u2.f49411f);
            map.put(str, c7384u23);
        }
        c7275e.f48957j = map;
    }

    /* renamed from: b */
    public static Long m30823b(Matcher matcher, int i) {
        String group = matcher.group(i);
        if (group == null || group.length() == 0) {
            return null;
        }
        return Long.valueOf(Long.parseLong(group));
    }

    /* renamed from: c */
    public static boolean m30824c(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0351, code lost:
    
        if (r1 >= 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02db, code lost:
    
        r34 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02db A[EDGE_INSN: B:194:0x02db->B:193:0x02db BREAK  A[LOOP:1: B:91:0x02c5->B:106:0x056d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x059c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c9  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m30825d(io.sentry.android.core.internal.threaddump.C6972b r37) {
        /*
            Method dump skipped, instructions count: 1510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.threaddump.C6973c.m30825d(io.sentry.android.core.internal.threaddump.b):void");
    }
}
