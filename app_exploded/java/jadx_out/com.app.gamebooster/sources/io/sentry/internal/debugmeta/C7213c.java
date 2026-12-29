package io.sentry.internal.debugmeta;

import android.content.Context;
import io.sentry.C6864U2;
import io.sentry.C6871W1;
import io.sentry.C7160d2;
import io.sentry.C7201i2;
import io.sentry.C7225j2;
import io.sentry.C7265p3;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7356s2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6846Q;
import io.sentry.InterfaceC7263p1;
import io.sentry.clientreport.C7147b;
import io.sentry.clientreport.C7148c;
import io.sentry.clientreport.C7150e;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.clientreport.InterfaceC7151f;
import io.sentry.featureflags.InterfaceC7174c;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7290i;
import io.sentry.protocol.C7291j;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import io.sentry.vendor.gson.stream.C7413c;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.p027io.IOUtils;
import p000.C6454dm;

/* renamed from: io.sentry.internal.debugmeta.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7213c implements InterfaceC7211a, ILogger, InterfaceC7263p1, InterfaceC6846Q, InterfaceC7151f, InterfaceC7174c {

    /* renamed from: a */
    public final /* synthetic */ int f48804a;

    /* renamed from: b */
    public Object f48805b;

    /* renamed from: c */
    public final Object f48806c;

    public /* synthetic */ C7213c(int i, Object obj, Object obj2) {
        this.f48804a = i;
        this.f48806c = obj;
        this.f48805b = obj2;
    }

    /* renamed from: w */
    public static EnumC7261p m31138w(EnumC7356s2 enumC7356s2) {
        return EnumC7356s2.Event.equals(enumC7356s2) ? EnumC7261p.Error : EnumC7356s2.Session.equals(enumC7356s2) ? EnumC7261p.Session : EnumC7356s2.Transaction.equals(enumC7356s2) ? EnumC7261p.Transaction : EnumC7356s2.UserFeedback.equals(enumC7356s2) ? EnumC7261p.UserReport : EnumC7356s2.Feedback.equals(enumC7356s2) ? EnumC7261p.Feedback : EnumC7356s2.Profile.equals(enumC7356s2) ? EnumC7261p.Profile : EnumC7356s2.ProfileChunk.equals(enumC7356s2) ? EnumC7261p.ProfileChunkUi : EnumC7356s2.Attachment.equals(enumC7356s2) ? EnumC7261p.Attachment : EnumC7356s2.CheckIn.equals(enumC7356s2) ? EnumC7261p.Monitor : EnumC7356s2.ReplayVideo.equals(enumC7356s2) ? EnumC7261p.Replay : EnumC7356s2.Log.equals(enumC7356s2) ? EnumC7261p.LogItem : EnumC7356s2.Span.equals(enumC7356s2) ? EnumC7261p.Span : EnumC7356s2.TraceMetric.equals(enumC7356s2) ? EnumC7261p.TraceMetric : EnumC7261p.Default;
    }

    /* renamed from: A */
    public void m31139A(String str, String str2, Long l) {
        AtomicLong atomicLong = (AtomicLong) ((Map) ((C7390f) ((C6871W1) this.f48805b).f47566b).m31291a()).get(new C7148c(str, str2));
        if (atomicLong != null) {
            atomicLong.addAndGet(l.longValue());
        }
    }

    /* renamed from: B */
    public void m31140B(C7147b c7147b) {
        if (c7147b == null) {
            return;
        }
        Iterator it = c7147b.f48646b.iterator();
        while (it.hasNext()) {
            C7150e c7150e = (C7150e) it.next();
            m31139A(c7150e.f48650a, c7150e.f48651b, c7150e.f48652c);
        }
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: a */
    public void mo31010a(EnumC7149d enumC7149d, EnumC7261p enumC7261p) {
        mo31011g(enumC7149d, enumC7261p, 1L);
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: b */
    public InterfaceC7263p1 mo30631b(long j) {
        C7413c c7413c = (C7413c) this.f48805b;
        c7413c.m31325A();
        c7413c.m31326c();
        c7413c.f49469a.write(Long.toString(j));
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    public InterfaceC7263p1 beginObject() {
        C7413c c7413c = (C7413c) this.f48805b;
        c7413c.m31325A();
        c7413c.m31326c();
        int i = c7413c.f49471c;
        int[] iArr = c7413c.f49470b;
        if (i == iArr.length) {
            c7413c.f49470b = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = c7413c.f49470b;
        int i2 = c7413c.f49471c;
        c7413c.f49471c = i2 + 1;
        iArr2[i2] = 3;
        c7413c.f49469a.write(123);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: c */
    public InterfaceC7263p1 mo30632c(double d) {
        C7413c c7413c = (C7413c) this.f48805b;
        c7413c.m31325A();
        if (c7413c.f49474f || !(Double.isNaN(d) || Double.isInfinite(d))) {
            c7413c.m31326c();
            c7413c.f49469a.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    public void clear() {
        C7385a c7385a = (C7385a) this.f48806c;
        c7385a.m31259c();
        try {
            this.f48805b = null;
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    /* renamed from: clone */
    public InterfaceC7174c m36875clone() {
        return new C7213c(12);
    }

    @Override // io.sentry.ILogger
    /* renamed from: d */
    public void mo30503d(EnumC7361t2 enumC7361t2, Throwable th, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f48805b;
        if (iLogger == null || !mo30506k(enumC7361t2)) {
            return;
        }
        iLogger.mo30503d(enumC7361t2, th, str, objArr);
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: e */
    public InterfaceC7263p1 mo30634e(boolean z) {
        C7413c c7413c = (C7413c) this.f48805b;
        c7413c.m31325A();
        c7413c.m31326c();
        c7413c.f49469a.write(z ? "true" : "false");
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    public InterfaceC7263p1 endObject() {
        ((C7413c) this.f48805b).m31327e(3, 5, '}');
        return this;
    }

    @Override // io.sentry.ILogger
    /* renamed from: f */
    public void mo30504f(EnumC7361t2 enumC7361t2, String str, Throwable th) {
        ILogger iLogger = (ILogger) this.f48805b;
        if (iLogger == null || !mo30506k(enumC7361t2)) {
            return;
        }
        iLogger.mo30504f(enumC7361t2, str, th);
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: g */
    public void mo31011g(EnumC7149d enumC7149d, EnumC7261p enumC7261p, long j) {
        try {
            m31139A(enumC7149d.getReason(), enumC7261p.getCategory(), Long.valueOf(j));
            m31141x();
        } catch (Throwable th) {
            ((C6864U2) this.f48806c).getLogger().mo30503d(EnumC7361t2.ERROR, th, "Unable to record lost event.", new Object[0]);
        }
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    public C7291j getFeatureFlags() {
        C7385a c7385a = (C7385a) this.f48806c;
        c7385a.m31259c();
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f48805b;
            if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                ArrayList arrayList = new ArrayList(((LinkedHashMap) this.f48805b).size());
                for (Map.Entry entry : ((LinkedHashMap) this.f48805b).entrySet()) {
                    arrayList.add(new C7290i((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                C7291j c7291j = new C7291j(arrayList);
                c7385a.close();
                return c7291j;
            }
            c7385a.close();
            return null;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.internal.debugmeta.InterfaceC7211a
    /* renamed from: h */
    public List mo31137h() {
        switch (this.f48804a) {
            case 0:
                ILogger iLogger = (ILogger) this.f48805b;
                ArrayList arrayList = new ArrayList();
                try {
                    Enumeration<URL> resources = ((ClassLoader) this.f48806c).getResources("sentry-debug-meta.properties");
                    while (resources.hasMoreElements()) {
                        URL nextElement = resources.nextElement();
                        try {
                            InputStream openStream = nextElement.openStream();
                            try {
                                Properties properties = new Properties();
                                properties.load(openStream);
                                arrayList.add(properties);
                                iLogger.mo30505i(EnumC7361t2.INFO, "Debug Meta Data Properties loaded from %s", nextElement);
                                if (openStream != null) {
                                    openStream.close();
                                }
                            } catch (Throwable th) {
                                if (openStream != null) {
                                    try {
                                        openStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                                break;
                            }
                        } catch (RuntimeException e) {
                            iLogger.mo30503d(EnumC7361t2.ERROR, e, "%s file is malformed.", nextElement);
                        }
                    }
                } catch (IOException e2) {
                    iLogger.mo30503d(EnumC7361t2.ERROR, e2, "Failed to load %s", "sentry-debug-meta.properties");
                }
                if (!arrayList.isEmpty()) {
                    return arrayList;
                }
                iLogger.mo30505i(EnumC7361t2.INFO, "No %s file was found.", "sentry-debug-meta.properties");
                return null;
            default:
                ILogger iLogger2 = (ILogger) this.f48805b;
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(((Context) this.f48806c).getAssets().open("sentry-debug-meta.properties"));
                    try {
                        Properties properties2 = new Properties();
                        properties2.load(bufferedInputStream);
                        List singletonList = Collections.singletonList(properties2);
                        bufferedInputStream.close();
                        return singletonList;
                    } catch (Throwable th3) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (FileNotFoundException unused) {
                    iLogger2.mo30505i(EnumC7361t2.INFO, "%s file was not found.", "sentry-debug-meta.properties");
                    return null;
                } catch (IOException e3) {
                    iLogger2.mo30504f(EnumC7361t2.ERROR, "Error getting Proguard UUIDs.", e3);
                    return null;
                } catch (RuntimeException e4) {
                    iLogger2.mo30503d(EnumC7361t2.ERROR, e4, "%s file is malformed.", "sentry-debug-meta.properties");
                    return null;
                }
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: i */
    public void mo30505i(EnumC7361t2 enumC7361t2, String str, Object... objArr) {
        ILogger iLogger = (ILogger) this.f48805b;
        if (iLogger == null || !mo30506k(enumC7361t2)) {
            return;
        }
        iLogger.mo30505i(enumC7361t2, str, objArr);
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: j */
    public void mo31012j(EnumC7149d enumC7149d, C7201i2 c7201i2) {
        C6864U2 c6864u2 = (C6864U2) this.f48806c;
        if (c7201i2 == null) {
            return;
        }
        try {
            C7225j2 c7225j2 = c7201i2.f48783a;
            EnumC7356s2 enumC7356s2 = c7225j2.f48833e;
            if (EnumC7356s2.ClientReport.equals(enumC7356s2)) {
                try {
                    m31140B(c7201i2.m31132f(c6864u2.getSerializer()));
                    return;
                } catch (Exception unused) {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                    return;
                }
            }
            EnumC7261p m31138w = m31138w(enumC7356s2);
            if (m31138w.equals(EnumC7261p.Transaction)) {
                C7276F m31134h = c7201i2.m31134h(c6864u2.getSerializer());
                if (m31134h != null) {
                    ArrayList arrayList = m31134h.f48962s;
                    m31139A(enumC7149d.getReason(), EnumC7261p.Span.getCategory(), Long.valueOf(arrayList.size() + 1));
                    arrayList.size();
                    m31141x();
                }
                m31139A(enumC7149d.getReason(), m31138w.getCategory(), 1L);
                m31141x();
                return;
            }
            if (m31138w.equals(EnumC7261p.LogItem)) {
                m31139A(enumC7149d.getReason(), m31138w.getCategory(), Long.valueOf(c7225j2.f48830b != null ? r3.intValue() : 1L));
                m31139A(enumC7149d.getReason(), EnumC7261p.LogByte.getCategory(), Long.valueOf(c7201i2.m31133g().length));
                m31141x();
                return;
            }
            if (!m31138w.equals(EnumC7261p.TraceMetric)) {
                m31139A(enumC7149d.getReason(), m31138w.getCategory(), 1L);
                m31141x();
            } else {
                m31139A(enumC7149d.getReason(), m31138w.getCategory(), Long.valueOf(c7225j2.f48830b != null ? r3.intValue() : 1L));
                m31139A(enumC7149d.getReason(), EnumC7261p.TraceMetricByte.getCategory(), Long.valueOf(c7201i2.m31133g().length));
                m31141x();
            }
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: k */
    public boolean mo30506k(EnumC7361t2 enumC7361t2) {
        C6864U2 c6864u2 = (C6864U2) this.f48806c;
        return enumC7361t2 != null && c6864u2.isDebug() && enumC7361t2.ordinal() >= c6864u2.getDiagnosticLevel().ordinal();
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: l */
    public InterfaceC7263p1 mo30639l(String str) {
        C7413c c7413c = (C7413c) this.f48805b;
        if (str == null) {
            c7413c.getClass();
            throw new NullPointerException("name == null");
        }
        if (c7413c.f49475g != null) {
            throw new IllegalStateException();
        }
        if (c7413c.f49471c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        c7413c.f49475g = str;
        return this;
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: m */
    public C7213c mo31013m(C7213c c7213c) {
        C6864U2 c6864u2 = (C6864U2) this.f48806c;
        Date date = new Date();
        C6871W1 c6871w1 = (C6871W1) this.f48805b;
        c6871w1.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) ((C7390f) c6871w1.f47566b).m31291a()).entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0L);
            Long valueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new C7150e(((C7148c) entry.getKey()).f48648a, ((C7148c) entry.getKey()).f48649b, valueOf));
            }
        }
        C7147b c7147b = arrayList.isEmpty() ? null : new C7147b(date, arrayList);
        if (c7147b == null) {
            return c7213c;
        }
        try {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((Iterable) c7213c.f48806c).iterator();
            while (it.hasNext()) {
                arrayList2.add((C7201i2) it.next());
            }
            arrayList2.add(C7201i2.m31127b(c6864u2.getSerializer(), c7147b));
            return new C7213c((C7160d2) c7213c.f48805b, arrayList2);
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Unable to attach client report to envelope.", new Object[0]);
            return c7213c;
        }
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: n */
    public InterfaceC7263p1 mo30640n(String str) {
        C7413c c7413c = (C7413c) this.f48805b;
        if (str == null) {
            c7413c.m31329h();
            return this;
        }
        c7413c.m31325A();
        c7413c.m31326c();
        c7413c.m31331p(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: o */
    public String mo30641o() {
        return ((C7413c) this.f48805b).f49472d;
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    /* renamed from: p */
    public void mo31118p(String str, Boolean bool) {
        if (str != null) {
            C7385a c7385a = (C7385a) this.f48806c;
            c7385a.m31259c();
            try {
                if (((LinkedHashMap) this.f48805b) == null) {
                    this.f48805b = new LinkedHashMap(10);
                }
                if (((LinkedHashMap) this.f48805b).size() < 10 || ((LinkedHashMap) this.f48805b).containsKey(str)) {
                    ((LinkedHashMap) this.f48805b).put(str, bool);
                }
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: q */
    public void mo30643q(String str) {
        C7413c c7413c = (C7413c) this.f48805b;
        if (str != null) {
            c7413c.getClass();
            if (str.length() != 0) {
                c7413c.f49472d = str;
                c7413c.f49473e = ": ";
                return;
            }
        }
        c7413c.f49472d = null;
        c7413c.f49473e = ":";
    }

    @Override // io.sentry.clientreport.InterfaceC7151f
    /* renamed from: r */
    public void mo31014r(EnumC7149d enumC7149d, C7213c c7213c) {
        if (c7213c == null) {
            return;
        }
        try {
            Iterator it = ((Iterable) c7213c.f48806c).iterator();
            while (it.hasNext()) {
                mo31012j(enumC7149d, (C7201i2) it.next());
            }
        } catch (Throwable th) {
            ((C6864U2) this.f48806c).getLogger().mo30503d(EnumC7361t2.ERROR, th, "Unable to record lost envelope.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: s */
    public InterfaceC7263p1 mo30645s(Number number) {
        C7413c c7413c = (C7413c) this.f48805b;
        if (number == null) {
            c7413c.m31329h();
            return this;
        }
        c7413c.m31325A();
        String obj = number.toString();
        if (c7413c.f49474f || !(obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            c7413c.m31326c();
            c7413c.f49469a.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    @Override // io.sentry.InterfaceC7263p1
    public void setLenient(boolean z) {
        ((C7413c) this.f48805b).f49474f = z;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: t */
    public InterfaceC7263p1 mo30646t() {
        C7413c c7413c = (C7413c) this.f48805b;
        c7413c.m31325A();
        c7413c.m31326c();
        c7413c.f49469a.append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: u */
    public InterfaceC7263p1 mo30647u(ILogger iLogger, Object obj) {
        ((C6454dm) this.f48806c).m28894H(this, iLogger, obj);
        return this;
    }

    @Override // io.sentry.InterfaceC7263p1
    /* renamed from: v */
    public InterfaceC7263p1 mo30648v(Boolean bool) {
        C7413c c7413c = (C7413c) this.f48805b;
        if (bool == null) {
            c7413c.m31329h();
            return this;
        }
        c7413c.m31325A();
        c7413c.m31326c();
        c7413c.f49469a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: x */
    public void m31141x() {
        ((C6864U2) this.f48806c).getOnDiscard();
    }

    /* renamed from: y */
    public byte[] m31142y() {
        Callable callable;
        if (((byte[]) this.f48805b) == null && (callable = (Callable) this.f48806c) != null) {
            this.f48805b = (byte[]) callable.call();
        }
        byte[] bArr = (byte[]) this.f48805b;
        return bArr != null ? bArr : new byte[0];
    }

    /* renamed from: z */
    public InterfaceC7263p1 m31143z() {
        ((C7413c) this.f48805b).m31329h();
        return this;
    }

    public C7213c(Writer writer, int i) {
        this.f48804a = 2;
        this.f48805b = new C7413c(writer);
        this.f48806c = new C6454dm(i, 20);
    }

    /* renamed from: clone, reason: collision with other method in class */
    public Object m36877clone() {
        switch (this.f48804a) {
            case 12:
                return new C7213c(12);
            default:
                return super.clone();
        }
    }

    public C7213c(HashMap hashMap, String str) {
        this.f48804a = 3;
        AbstractC7386b.m31279t(str, "url is required");
        try {
            this.f48805b = URI.create(str).toURL();
            this.f48806c = hashMap;
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Failed to compose the Sentry's server URL.", e);
        }
    }

    public C7213c(C6864U2 c6864u2) {
        this.f48804a = 11;
        this.f48806c = c6864u2;
        this.f48805b = new C6871W1(9);
    }

    public C7213c(ILogger iLogger) {
        this.f48804a = 0;
        ClassLoader classLoader = C7213c.class.getClassLoader();
        this.f48805b = iLogger;
        this.f48806c = AbstractC7386b.m31263d(classLoader);
    }

    public C7213c(Context context, ILogger iLogger) {
        this.f48804a = 9;
        Context applicationContext = context.getApplicationContext();
        this.f48806c = applicationContext != null ? applicationContext : context;
        this.f48805b = iLogger;
    }

    public C7213c(Method method, Method method2) {
        this.f48804a = 10;
        this.f48805b = method;
        this.f48806c = method2;
    }

    public C7213c(C7160d2 c7160d2, List list) {
        this.f48804a = 6;
        AbstractC7386b.m31279t(c7160d2, "SentryEnvelopeHeader is required.");
        this.f48805b = c7160d2;
        AbstractC7386b.m31279t(list, "SentryEnvelope items are required.");
        this.f48806c = list;
    }

    public C7213c(C7265p3 c7265p3, Double d) {
        this.f48804a = 4;
        this.f48805b = c7265p3;
        this.f48806c = d;
        Map map = Collections.EMPTY_MAP;
    }

    public C7213c(C7307w c7307w, C7305u c7305u, C7201i2 c7201i2) {
        this.f48804a = 6;
        this.f48805b = new C7160d2(c7307w, c7305u, null);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(c7201i2);
        this.f48806c = arrayList;
    }

    public C7213c(int i) {
        this.f48804a = i;
        switch (i) {
            case 12:
                this.f48805b = null;
                this.f48806c = new C7385a();
                break;
            default:
                this.f48805b = new C7385a();
                this.f48806c = new C7385a();
                break;
        }
    }

    public C7213c(Callable callable) {
        this.f48804a = 7;
        this.f48806c = callable;
    }
}
