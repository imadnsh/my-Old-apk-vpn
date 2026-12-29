package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.AbstractC6855S1;
import io.sentry.C6787B0;
import io.sentry.C6826L;
import io.sentry.C6864U2;
import io.sentry.C6871W1;
import io.sentry.C7157d;
import io.sentry.C7160d2;
import io.sentry.C7171f3;
import io.sentry.C7176g;
import io.sentry.C7201i2;
import io.sentry.C7225j2;
import io.sentry.C7230k2;
import io.sentry.EnumC6824K1;
import io.sentry.EnumC7166e3;
import io.sentry.EnumC7356s2;
import io.sentry.EnumC7361t2;
import io.sentry.EnumC7421x2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7251n0;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.cache.C7132c;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7282a;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC8323vk;
import p000.C0990Op;
import p000.C10502cl2;
import p000.C13642vy2;
import p000.C1951bQ;

/* renamed from: io.sentry.android.core.S */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC6925S {

    /* renamed from: a */
    public static final C13642vy2 f47788a = new C13642vy2(new C6787B0(8));

    /* renamed from: b */
    public static final C13642vy2 f47789b = new C13642vy2(new C6787B0(9));

    /* renamed from: c */
    public static final C13642vy2 f47790c = new C13642vy2(new C6787B0(10));

    /* renamed from: d */
    public static final C13642vy2 f47791d = new C13642vy2(new C6787B0(11));

    /* renamed from: e */
    public static final C13642vy2 f47792e = new C13642vy2(new C6787B0(12));

    /* renamed from: A */
    public static int m30742A(String str, String str2, Throwable th) {
        m30744a(str, EnumC7361t2.WARNING, str2, th);
        m30745b(EnumC7421x2.WARN, str2, th);
        return Log.w(str, str2, th);
    }

    /* renamed from: B */
    public static void m30743B(String str, String str2, Throwable th) {
        m30744a(str, EnumC7361t2.ERROR, str2, th);
        m30745b(EnumC7421x2.FATAL, str2, th);
        Log.wtf(str, str2, th);
    }

    /* renamed from: a */
    public static void m30744a(String str, EnumC7361t2 enumC7361t2, String str2, Throwable th) {
        C7176g c7176g = new C7176g();
        c7176g.f48730g = "Logcat";
        c7176g.f48727d = str2;
        c7176g.f48732i = enumC7361t2;
        if (str != null) {
            c7176g.m31122d(str, "tag");
        }
        if (th != null && th.getMessage() != null) {
            c7176g.m31122d(th.getMessage(), "throwable");
        }
        AbstractC6855S1.m30601d().mo30555e(c7176g);
    }

    /* renamed from: b */
    public static void m30745b(EnumC7421x2 enumC7421x2, String str, Throwable th) {
        if (AbstractC6855S1.m30601d().mo30560j().getLogs().f47489a) {
            String message = th != null ? th.getMessage() : null;
            C7157d c7157d = new C7157d();
            c7157d.f48659a = "auto.log.logcat";
            if (th == null || message == null) {
                AbstractC6855S1.m30601d().mo30567r().mo30501e(enumC7421x2, c7157d, str, new Object[0]);
                return;
            }
            InterfaceC7237a mo30567r = AbstractC6855S1.m30601d().mo30567r();
            if (str != null) {
                message = AbstractC8323vk.m35212w(str, IOUtils.LINE_SEPARATOR_UNIX, message);
            }
            mo30567r.mo30501e(enumC7421x2, c7157d, message, new Object[0]);
        }
    }

    /* renamed from: c */
    public static void m30746c(C7014h c7014h, ArrayList arrayList) {
        long j = 0;
        if (c7014h.f48196c == 0) {
            AbstractC6855S1.m30601d().mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Can not convert not-started TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        if (c7014h.m30862c()) {
            AbstractC6855S1.m30601d().mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("description", c7014h.f48194a);
        hashMap.put("start_timestamp_ms", Long.valueOf(c7014h.f48195b));
        if (c7014h.m30863d()) {
            j = c7014h.m30860a() + c7014h.f48195b;
        }
        hashMap.put("end_timestamp_ms", Long.valueOf(j));
        arrayList.add(hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x052a A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0567 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0581 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05d3 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05ed A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x063d A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0657 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0697 A[Catch: all -> 0x0061, LOOP:5: B:169:0x0691->B:171:0x0697, LOOP_END, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06b9 A[Catch: all -> 0x0061, LOOP:6: B:178:0x06b3->B:180:0x06b9, LOOP_END, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x076e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0786 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x07a9 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0359 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0174 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0252 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0284 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02c2 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02d9 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0300 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x033e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0378 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03b7 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x044e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x046d A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04b1 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0510 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:3:0x0004, B:5:0x000d, B:8:0x0021, B:9:0x0025, B:11:0x002c, B:13:0x003f, B:15:0x0055, B:16:0x0064, B:18:0x00ad, B:20:0x00b7, B:21:0x00be, B:24:0x0124, B:28:0x012d, B:29:0x0148, B:31:0x0174, B:32:0x0177, B:34:0x0252, B:35:0x0257, B:37:0x0284, B:39:0x028e, B:40:0x0295, B:42:0x02c2, B:44:0x02cc, B:45:0x02d3, B:47:0x02d9, B:49:0x02e3, B:50:0x02ea, B:52:0x0300, B:53:0x030b, B:55:0x033e, B:56:0x0345, B:59:0x0351, B:60:0x035c, B:62:0x0378, B:63:0x037d, B:65:0x03b7, B:66:0x03bb, B:68:0x03c1, B:70:0x03cf, B:72:0x044e, B:74:0x0458, B:75:0x0463, B:77:0x046d, B:79:0x0477, B:80:0x0482, B:82:0x04b1, B:84:0x04bf, B:85:0x04c8, B:86:0x04d0, B:88:0x04f3, B:90:0x04fb, B:92:0x0501, B:93:0x050a, B:95:0x0510, B:98:0x0520, B:103:0x0524, B:105:0x052a, B:106:0x053c, B:108:0x054a, B:110:0x0552, B:112:0x0558, B:113:0x0561, B:115:0x0567, B:118:0x0577, B:123:0x057b, B:125:0x0581, B:126:0x0593, B:128:0x05bc, B:130:0x05c4, B:131:0x05cd, B:133:0x05d3, B:136:0x05e3, B:141:0x05e7, B:143:0x05ed, B:144:0x060c, B:146:0x0620, B:148:0x0628, B:150:0x062e, B:151:0x0637, B:153:0x063d, B:156:0x064d, B:161:0x0651, B:163:0x0657, B:164:0x0676, B:166:0x0687, B:168:0x068d, B:169:0x0691, B:171:0x0697, B:173:0x06a1, B:175:0x06a9, B:177:0x06af, B:178:0x06b3, B:180:0x06b9, B:182:0x06c3, B:184:0x076e, B:185:0x0771, B:187:0x0786, B:188:0x0789, B:190:0x07a9, B:192:0x07b3, B:193:0x07ba, B:195:0x0359, B:196:0x013b, B:197:0x07c7, B:202:0x0016), top: B:2:0x0004 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m30747d(android.content.Context r12, io.sentry.android.core.C6926T r13, io.sentry.android.core.SentryAndroidOptions r14) {
        /*
            Method dump skipped, instructions count: 2017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.AbstractC6925S.m30747d(android.content.Context, io.sentry.android.core.T, io.sentry.android.core.SentryAndroidOptions):void");
    }

    /* renamed from: e */
    public static void m30748e(byte[] bArr, boolean z) {
        C7213c c7213c;
        C6864U2 mo30560j = AbstractC6855S1.m30601d().mo30560j();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                c7213c = mo30560j.getEnvelopeReader().mo30443a(byteArrayInputStream);
                byteArrayInputStream.close();
            } finally {
            }
        } catch (IOException | IllegalArgumentException e) {
            mo30560j.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to read envelope", e);
            c7213c = null;
        }
        if (c7213c == null) {
            return;
        }
        try {
            InterfaceC7251n0 serializer = mo30560j.getSerializer();
            EnumC6955g0 m30753j = m30753j(c7213c, serializer);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) c7213c.f48806c).iterator();
            while (it.hasNext()) {
                arrayList.add((C7201i2) it.next());
            }
            EnumC7166e3 enumC7166e3 = m30753j == EnumC6955g0.UNHANDLED ? EnumC7166e3.Crashed : null;
            boolean z2 = m30753j != EnumC6955g0.NONE;
            AtomicReference atomicReference = new AtomicReference();
            AbstractC6855S1.m30600c(null, new C1951bQ(enumC7166e3, z2, atomicReference, mo30560j));
            C7171f3 c7171f3 = (C7171f3) atomicReference.get();
            if (c7171f3 != null) {
                arrayList.add(C7201i2.m31130e(serializer, c7171f3));
                if (z && AbstractC6855S1.m30601d().mo30560j().getThreadChecker().mo30837a()) {
                    try {
                        mo30560j.getExecutorService().submit(new RunnableC7022t(mo30560j, 2));
                    } catch (Throwable th) {
                        mo30560j.getLogger().mo30504f(EnumC7361t2.WARNING, "Submission of deletion of the current session file rejected.", th);
                    }
                } else {
                    m30750g(mo30560j);
                }
                if (z) {
                    AbstractC6855S1.m30601d().mo30568s();
                }
            }
            AbstractC6855S1.m30601d().mo30559i(new C7213c((C7160d2) c7213c.f48805b, arrayList), new C6826L());
        } catch (Throwable th2) {
            mo30560j.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to capture envelope", th2);
        }
    }

    /* renamed from: f */
    public static boolean m30749f(Bundle bundle) {
        return bundle.containsKey("io.sentry.traces.trace-propagation-targets");
    }

    /* renamed from: g */
    public static void m30750g(C6864U2 c6864u2) {
        String cacheDirPath = c6864u2.getCacheDirPath();
        if (cacheDirPath == null) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
            return;
        }
        Charset charset = C7132c.f48600i;
        if (new File(cacheDirPath, "session.json").delete()) {
            return;
        }
        c6864u2.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to delete the current session file.", new Object[0]);
    }

    /* renamed from: h */
    public static int m30751h(String str, String str2) {
        m30744a(str, EnumC7361t2.ERROR, str2, null);
        m30745b(EnumC7421x2.ERROR, str2, null);
        return Log.e(str, str2);
    }

    /* renamed from: i */
    public static int m30752i(String str, String str2, Throwable th) {
        m30744a(str, EnumC7361t2.ERROR, str2, th);
        m30745b(EnumC7421x2.ERROR, str2, th);
        return Log.e(str, str2, th);
    }

    /* renamed from: j */
    public static EnumC6955g0 m30753j(C7213c c7213c, InterfaceC7251n0 interfaceC7251n0) {
        C7230k2 c7230k2;
        boolean z = false;
        boolean z2 = false;
        for (C7201i2 c7201i2 : (Iterable) c7213c.f48806c) {
            C7225j2 c7225j2 = c7201i2.f48783a;
            if (c7225j2 == null || c7225j2.f48833e != EnumC7356s2.Event) {
                c7230k2 = null;
            } else {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7201i2.m31133g()), C7201i2.f48782d));
                try {
                    c7230k2 = (C7230k2) interfaceC7251n0.mo30581d(bufferedReader, C7230k2.class);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (c7230k2 != null) {
                if (c7230k2.m31153f() != null) {
                    z = true;
                }
                if (c7230k2.m31153f() != null || c7230k2.m31154g()) {
                    z2 = true;
                }
            }
        }
        return z ? EnumC6955g0.UNHANDLED : z2 ? EnumC6955g0.ERRORED : EnumC6955g0.NONE;
    }

    /* renamed from: k */
    public static InterfaceC7168f0 m30754k() {
        AtomicReference atomicReference = new AtomicReference();
        AbstractC6855S1.m30600c(EnumC6824K1.COMBINED, new C10502cl2(atomicReference, 17));
        return (InterfaceC7168f0) atomicReference.get();
    }

    /* renamed from: l */
    public static String m30755l(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    /* renamed from: m */
    public static ActivityManager.MemoryInfo m30756m(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.mo30505i(EnumC7361t2.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    /* renamed from: n */
    public static PackageInfo m30757n(Context context, ILogger iLogger, C6926T c6926t) {
        PackageManager.PackageInfoFlags of;
        PackageInfo packageInfo;
        try {
            c6926t.getClass();
            if (Build.VERSION.SDK_INT < 33) {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            }
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            of = PackageManager.PackageInfoFlags.of(4096);
            packageInfo = packageManager.getPackageInfo(packageName, of);
            return packageInfo;
        } catch (Throwable th) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    /* renamed from: o */
    public static PackageInfo m30758o(Context context, C6926T c6926t) {
        c6926t.getClass();
        return Build.VERSION.SDK_INT >= 33 ? (PackageInfo) f47788a.m35260g(context) : (PackageInfo) f47789b.m35260g(context);
    }

    /* renamed from: p */
    public static String m30759p(PackageInfo packageInfo, C6926T c6926t) {
        long longVersionCode;
        c6926t.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            return Integer.toString(packageInfo.versionCode);
        }
        longVersionCode = packageInfo.getLongVersionCode();
        return Long.toString(longVersionCode);
    }

    /* renamed from: q */
    public static boolean m30760q() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return runningAppProcessInfo.importance == 100;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: r */
    public static boolean m30761r(Bundle bundle, ILogger iLogger, String str, boolean z) {
        boolean z2 = bundle.getBoolean(str, z);
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (iLogger.mo30506k(enumC7361t2)) {
            iLogger.mo30505i(enumC7361t2, str + " read: " + z2, new Object[0]);
        }
        return z2;
    }

    /* renamed from: s */
    public static double m30762s(Bundle bundle, ILogger iLogger, String str) {
        double doubleValue = Float.valueOf(bundle.getFloat(str, -1.0f)).doubleValue();
        if (doubleValue == -1.0d) {
            doubleValue = Integer.valueOf(bundle.getInt(str, -1)).doubleValue();
        }
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (iLogger.mo30506k(enumC7361t2)) {
            iLogger.mo30505i(enumC7361t2, str + " read: " + doubleValue, new Object[0]);
        }
        return doubleValue;
    }

    /* renamed from: t */
    public static List m30763t(Bundle bundle, ILogger iLogger, String str) {
        String string = bundle.getString(str);
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (iLogger.mo30506k(enumC7361t2)) {
            iLogger.mo30505i(enumC7361t2, AbstractC8323vk.m35212w(str, " read: ", string), new Object[0]);
        }
        if (string != null) {
            return Arrays.asList(string.split(",", -1));
        }
        return null;
    }

    /* renamed from: u */
    public static long m30764u(Bundle bundle, ILogger iLogger, String str, long j) {
        long j2 = bundle.getInt(str, (int) j);
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (iLogger.mo30506k(enumC7361t2)) {
            iLogger.mo30505i(enumC7361t2, str + " read: " + j2, new Object[0]);
        }
        return j2;
    }

    /* renamed from: v */
    public static String m30765v(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (iLogger.mo30506k(enumC7361t2)) {
            iLogger.mo30505i(enumC7361t2, AbstractC8323vk.m35212w(str, " read: ", string), new Object[0]);
        }
        return string;
    }

    /* renamed from: w */
    public static String m30766w(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        if (iLogger.mo30506k(enumC7361t2)) {
            iLogger.mo30505i(enumC7361t2, AbstractC8323vk.m35212w(str, " read: ", string), new Object[0]);
        }
        return string;
    }

    /* renamed from: x */
    public static HashMap m30767x(Context context, SentryAndroidOptions sentryAndroidOptions, InterfaceC7168f0 interfaceC7168f0) {
        HashMap hashMap = new HashMap();
        if (interfaceC7168f0 != null) {
            try {
                ILogger logger = sentryAndroidOptions.getLogger();
                C6871W1 c6871w1 = new C6871W1(hashMap);
                ArrayDeque arrayDeque = (ArrayDeque) c6871w1.f47566b;
                C6931Y m30791c = C6931Y.m30791c(context, sentryAndroidOptions);
                interfaceC7168f0.mo30499z().mo31172q(m30791c.m30793a(true, true));
                interfaceC7168f0.mo30499z().mo31175t(m30791c.f47852g);
                C7279I mo30456C = interfaceC7168f0.mo30456C();
                if (mo30456C == null) {
                    mo30456C = new C7279I();
                    interfaceC7168f0.mo30484k(mo30456C);
                }
                if (mo30456C.f48969b == null) {
                    try {
                        mo30456C.f48969b = AbstractC6951e0.m30807a(context);
                    } catch (RuntimeException e) {
                        logger.mo30504f(EnumC7361t2.ERROR, "Could not retrieve installation ID", e);
                    }
                }
                C7282a mo31160e = interfaceC7168f0.mo30499z().mo31160e();
                if (mo31160e == null) {
                    mo31160e = new C7282a();
                }
                mo31160e.f48995e = (String) f47790c.m35260g(context);
                C7014h m30855b = C7013g.m30851c().m30855b(sentryAndroidOptions);
                if (m30855b.m30863d()) {
                    mo31160e.f48992b = m30855b.m30861b() == null ? null : new Date((long) (r6.f49529a / 1000000.0d));
                }
                C6926T c6926t = new C6926T(sentryAndroidOptions.getLogger());
                PackageInfo m30757n = m30757n(context, sentryAndroidOptions.getLogger(), c6926t);
                if (m30757n != null) {
                    m30768y(m30757n, c6926t, m30791c, mo31160e);
                }
                interfaceC7168f0.mo30499z().mo31170o(mo31160e);
                arrayDeque.add("user");
                c6871w1.m30651y(logger, interfaceC7168f0.mo30456C());
                arrayDeque.add("contexts");
                c6871w1.m30651y(logger, interfaceC7168f0.mo30499z());
                arrayDeque.add("tags");
                c6871w1.m30651y(logger, interfaceC7168f0.mo30496w());
                arrayDeque.add(HandleInvocationsFromAdViewer.KEY_EXTRAS);
                c6871w1.m30651y(logger, interfaceC7168f0.getExtras());
                arrayDeque.add(FileUploadManager.f38892c);
                c6871w1.m30651y(logger, interfaceC7168f0.mo30455B());
                arrayDeque.add("level");
                c6871w1.m30651y(logger, interfaceC7168f0.mo30463J());
                arrayDeque.add("breadcrumbs");
                c6871w1.m30651y(logger, interfaceC7168f0.mo30493t());
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Could not serialize scope.", th);
                return new HashMap();
            }
        }
        return hashMap;
    }

    /* renamed from: y */
    public static void m30768y(PackageInfo packageInfo, C6926T c6926t, C6931Y c6931y, C7282a c7282a) {
        c7282a.f48991a = packageInfo.packageName;
        c7282a.f48996f = packageInfo.versionName;
        c7282a.f48997g = m30759p(packageInfo, c6926t);
        HashMap hashMap = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                hashMap.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        c7282a.f48998h = hashMap;
        if (c6931y != null) {
            try {
                C0990Op c0990Op = c6931y.f47851f;
                if (c0990Op != null) {
                    c7282a.f49002l = Boolean.valueOf(c0990Op.f11155b);
                    String[] strArr2 = (String[]) c0990Op.f11156c;
                    if (strArr2 != null) {
                        c7282a.f49003m = Arrays.asList(strArr2);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: z */
    public static int m30769z(String str, String str2) {
        m30744a(str, EnumC7361t2.WARNING, str2, null);
        m30745b(EnumC7421x2.WARN, str2, null);
        return Log.w(str, str2);
    }
}
