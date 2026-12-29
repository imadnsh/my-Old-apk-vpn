package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsAnimationController;
import android.widget.ImageView;
import com.app.gamebooster.MainActivity;
import com.ironsource.C3597R5;
import io.sentry.AbstractC6879Y1;
import io.sentry.C6789B2;
import io.sentry.C6790C;
import io.sentry.C6792C1;
import io.sentry.C6826L;
import io.sentry.C6854S0;
import io.sentry.C6872W2;
import io.sentry.C6883Z1;
import io.sentry.C6885a;
import io.sentry.C7125c;
import io.sentry.C7160d2;
import io.sentry.C7171f3;
import io.sentry.C7185h3;
import io.sentry.C7201i2;
import io.sentry.C7225j2;
import io.sentry.C7230k2;
import io.sentry.C7244m1;
import io.sentry.C7254n3;
import io.sentry.C7265p3;
import io.sentry.C7319r2;
import io.sentry.C7383u1;
import io.sentry.C7409v2;
import io.sentry.C7417w2;
import io.sentry.C7420x1;
import io.sentry.CallableC7165e2;
import io.sentry.CallableC7170f2;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7356s2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6802F;
import io.sentry.InterfaceC6813H2;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7228k0;
import io.sentry.InterfaceC7251n0;
import io.sentry.InterfaceC7262p0;
import io.sentry.InterfaceC7317r0;
import io.sentry.InterfaceC7359t0;
import io.sentry.android.core.C6912L;
import io.sentry.android.core.C6954g;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.clientreport.InterfaceC7151f;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.hints.InterfaceC7187b;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.C7241e;
import io.sentry.logger.InterfaceC7238b;
import io.sentry.metrics.C7249c;
import io.sentry.metrics.InterfaceC7247a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7287f;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import io.sentry.transport.InterfaceC7368g;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7388d;
import io.sentry.util.AbstractC7398n;
import io.sentry.util.C7397m;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;

/* renamed from: jG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C11569jG0 implements InterfaceC7228k0 {

    /* renamed from: a */
    public boolean f49896a;

    /* renamed from: b */
    public Object f49897b;

    /* renamed from: c */
    public Object f49898c;

    /* renamed from: d */
    public Object f49899d;

    /* renamed from: e */
    public Object f49900e;

    /* renamed from: f */
    public Object f49901f;

    public C11569jG0() {
        this.f49900e = AbstractC13019s81.m34078U(new C6552fG(this, 11));
    }

    /* renamed from: s */
    public static ArrayList m31457s(C6826L c6826l) {
        ArrayList arrayList = new ArrayList(c6826l.f47464b);
        C6885a c6885a = c6826l.f47466d;
        if (c6885a != null) {
            arrayList.add(c6885a);
        }
        C6885a c6885a2 = c6826l.f47467e;
        if (c6885a2 != null) {
            arrayList.add(c6885a2);
        }
        C6885a c6885a3 = c6826l.f47468f;
        if (c6885a3 != null) {
            arrayList.add(c6885a3);
        }
        C6885a c6885a4 = c6826l.f47469g;
        if (c6885a4 != null) {
            arrayList.add(c6885a4);
        }
        return arrayList;
    }

    /* renamed from: A */
    public C7276F m31458A(C7276F c7276f, C6826L c6826l, List list) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC6802F interfaceC6802F = (InterfaceC6802F) it.next();
            int size = c7276f.f48962s.size();
            try {
                c7276f = interfaceC6802F.mo30451h(c7276f, c6826l);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "An exception occurred while processing transaction by processor: %s", interfaceC6802F.getClass().getName());
            }
            int size2 = c7276f == null ? 0 : c7276f.f48962s.size();
            if (c7276f == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Transaction was dropped by a processor: %s", interfaceC6802F.getClass().getName());
                InterfaceC7151f clientReportRecorder = sentryAndroidOptions.getClientReportRecorder();
                EnumC7149d enumC7149d = EnumC7149d.EVENT_PROCESSOR;
                clientReportRecorder.mo31010a(enumC7149d, EnumC7261p.Transaction);
                sentryAndroidOptions.getClientReportRecorder().mo31011g(enumC7149d, EnumC7261p.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i = size - size2;
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i), interfaceC6802F.getClass().getName());
                sentryAndroidOptions.getClientReportRecorder().mo31011g(EnumC7149d.EVENT_PROCESSOR, EnumC7261p.Span, i);
            }
        }
        return c7276f;
    }

    /* renamed from: B */
    public void m31459B() {
        this.f49897b = null;
        this.f49898c = null;
        this.f49896a = false;
        JY1 jy1 = (JY1) this.f49901f;
        if (jy1 != null) {
            jy1.m3827b();
        }
        this.f49901f = null;
        this.f49899d = null;
        AbstractC8978Ga2.f5104k = false;
    }

    /* renamed from: C */
    public C7307w m31460C(C7213c c7213c, C6826L c6826l) {
        InterfaceC7368g interfaceC7368g = (InterfaceC7368g) this.f49898c;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        if (AbstractC7398n.m31302b()) {
            return C7307w.f49159b;
        }
        sentryAndroidOptions.getBeforeEnvelopeCallback();
        C7319r2.m31227d().m31230c(sentryAndroidOptions.getLogger());
        if (c6826l == null) {
            interfaceC7368g.getClass();
            interfaceC7368g.mo31245Y(c7213c, new C6826L());
        } else {
            interfaceC7368g.mo31245Y(c7213c, c6826l);
        }
        C7307w c7307w = ((C7160d2) c7213c.f48805b).f48661a;
        return c7307w != null ? c7307w : C7307w.f49159b;
    }

    /* renamed from: D */
    public void mo31461D(C12742qU1 c12742qU1) {
        float dimension;
        this.f49901f = c12742qU1;
        MainActivity mainActivity = (MainActivity) this.f49897b;
        QU1 qu1 = new QU1(mainActivity);
        Integer num = (Integer) this.f49898c;
        Integer num2 = (Integer) this.f49899d;
        ViewGroup mo30029i = ((C11250hJ1) qu1.f12499a).mo30029i();
        if (num != null && num.intValue() != 0) {
            mo30029i.setBackgroundResource(num.intValue());
        } else if (num2 != null) {
            mo30029i.setBackgroundColor(num2.intValue());
        } else {
            mo30029i.setBackground(mainActivity.getWindow().getDecorView().getBackground());
        }
        Drawable drawable = (Drawable) this.f49900e;
        if (drawable != null) {
            ImageView imageView = (ImageView) mo30029i.findViewById(2131362550);
            if (this.f49896a) {
                Drawable m33386y = AbstractC12602pe0.m33386y(2131231150, imageView.getContext());
                dimension = imageView.getResources().getDimension(2131166290) * 0.6666667f;
                if (m33386y != null) {
                    imageView.setBackground(new C11601jW0(m33386y, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(2131166289) * 0.6666667f;
            }
            imageView.setImageDrawable(new C11601jW0(drawable, dimension));
        }
        mo30029i.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC11769kY1(this, qu1));
    }

    /* renamed from: E */
    public void m31462E(Resources.Theme theme, TypedValue typedValue) {
        int i;
        if (!theme.resolveAttribute(2130969713, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        ((MainActivity) this.f49897b).setTheme(i);
    }

    /* renamed from: F */
    public boolean m31463F(AbstractC6879Y1 abstractC6879Y1, C6826L c6826l) {
        if (AbstractC7386b.m31281v(c6826l)) {
            return true;
        }
        ((SentryAndroidOptions) this.f49897b).getLogger().mo30505i(EnumC7361t2.DEBUG, "Event was cached so not applying scope: %s", abstractC6879Y1.f47583a);
        return false;
    }

    /* renamed from: G */
    public void m31464G(View view, C12713qG0 c12713qG0) {
        Wt2 wt2;
        if (((C13953xt2) this.f49897b) != null) {
            throw new IllegalStateException("Animation in progress. Can not start a new request to controlWindowInsetsAnimation()");
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(view);
        boolean z = false;
        if (m33688a != null && m33688a.f12764a.mo2450q(8)) {
            z = true;
        }
        this.f49896a = z;
        this.f49898c = new CancellationSignal();
        this.f49899d = c12713qG0;
        AbstractC8978Ga2.f5104k = true;
        if (Build.VERSION.SDK_INT >= 30) {
            wt2 = AbstractC13446un2.m34993c(view);
        } else {
            Context context = view.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof Activity) {
                    Window window = ((Activity) context).getWindow();
                    if (window != null) {
                        wt2 = new Wt2(window, view);
                    }
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            wt2 = null;
        }
        if (wt2 != null) {
            wt2.f17239a.mo6488c(AbstractC11732kG0.f50734a, (CancellationSignal) this.f49898c, (C11406iG0) ((C13497v42) this.f49900e).getValue());
        }
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: a */
    public void mo31104a(long j) {
        ((InterfaceC7238b) this.f49900e).mo31184a(j);
        ((InterfaceC7247a) this.f49901f).mo8346a(j);
        ((InterfaceC7368g) this.f49898c).mo31246a(j);
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: b */
    public void mo31105b(boolean z) {
        long shutdownTimeoutMillis;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Closing SentryClient.", new Object[0]);
        if (z) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = sentryAndroidOptions.getShutdownTimeoutMillis();
            } catch (IOException e) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to close the connection to the Sentry Server.", e);
            }
        }
        mo31104a(shutdownTimeoutMillis);
        ((InterfaceC7238b) this.f49900e).mo30849b(z);
        ((InterfaceC7247a) this.f49901f).mo8348b(z);
        ((InterfaceC7368g) this.f49898c).mo31247b(z);
        for (InterfaceC6802F interfaceC6802F : sentryAndroidOptions.getEventProcessors()) {
            if (interfaceC6802F instanceof Closeable) {
                try {
                    ((Closeable) interfaceC6802F).close();
                } catch (IOException e2) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to close the event processor {}.", interfaceC6802F, e2);
                }
            }
        }
        this.f49896a = false;
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: c */
    public C7307w mo31106c(C6872W2 c6872w2, InterfaceC7168f0 interfaceC7168f0, C6826L c6826l) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        if (AbstractC7398n.m31302b()) {
            return C7307w.f49159b;
        }
        if (m31463F(c6872w2, c6826l)) {
            C7302r c7302r = c6872w2.f47586d;
            C7286e c7286e = c6872w2.f47584b;
            if (c7302r == null) {
                c6872w2.f47586d = interfaceC7168f0.mo30477a();
            }
            if (c6872w2.f47591i == null) {
                c6872w2.f47591i = interfaceC7168f0.mo30456C();
            }
            if (c6872w2.f47587e == null) {
                c6872w2.m30655c(interfaceC7168f0.mo30496w());
            } else {
                for (Map.Entry entry : interfaceC7168f0.mo30496w().entrySet()) {
                    if (!c6872w2.f47587e.containsKey(entry.getKey())) {
                        c6872w2.f47587e.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            for (Map.Entry entry2 : new C7286e(interfaceC7168f0.mo30499z()).f49020a.entrySet()) {
                if (!c7286e.mo31157b(entry2.getKey())) {
                    c7286e.mo31167l(entry2.getValue(), (String) entry2.getKey());
                }
            }
            InterfaceC7262p0 mo30478c = interfaceC7168f0.mo30478c();
            if (c7286e.mo31165j() == null) {
                if (mo30478c == null) {
                    c7286e.mo31179x(C7265p3.m31209b(interfaceC7168f0.mo30465L()));
                } else {
                    c7286e.mo31179x(mo30478c.mo31090t());
                }
            }
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing session replay: %s", c6872w2.f47583a);
        C7307w c7307w = C7307w.f49159b;
        C7307w c7307w2 = c6872w2.f47583a;
        if (c7307w2 != null) {
            c7307w = c7307w2;
        }
        Iterator<InterfaceC6802F> it = sentryAndroidOptions.getEventProcessors().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC6802F next = it.next();
            try {
                c6872w2 = next.mo30448c(c6872w2, c6826l);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "An exception occurred while processing replay event by processor: %s", next.getClass().getName());
            }
            if (c6872w2 == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Replay event was dropped by a processor: %s", next.getClass().getName());
                sentryAndroidOptions.getClientReportRecorder().mo31010a(EnumC7149d.EVENT_PROCESSOR, EnumC7261p.Replay);
                break;
            }
        }
        if (c6872w2 != null) {
            sentryAndroidOptions.getBeforeSendReplay();
        }
        if (c6872w2 == null) {
            return C7307w.f49159b;
        }
        try {
            C7213c m31470r = m31470r(c6872w2, c6826l.f47470h, m31472u(interfaceC7168f0, c6826l, c6872w2, null), InterfaceC7187b.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")));
            c6826l.m30523a();
            ((InterfaceC7368g) this.f49898c).mo31245Y(m31470r, c6826l);
            return c7307w;
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing event %s failed.", c7307w);
            return C7307w.f49159b;
        }
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: d */
    public boolean mo31149d() {
        return ((InterfaceC7368g) this.f49898c).mo31248d();
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: e */
    public void mo31107e(C7409v2 c7409v2, InterfaceC7168f0 interfaceC7168f0) {
        C7409v2 m31477z;
        C7409v2 m31477z2;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        if (AbstractC7398n.m31302b() || (m31477z = m31477z(c7409v2, interfaceC7168f0.mo30476W())) == null || (m31477z2 = m31477z(m31477z, sentryAndroidOptions.getEventProcessors())) == null) {
            return;
        }
        sentryAndroidOptions.getLogs().getClass();
        ((InterfaceC7238b) this.f49900e).mo31185d(m31477z2);
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: f */
    public C7377p mo31108f() {
        return ((InterfaceC7368g) this.f49898c).mo31249f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
    
        r1.getLogger().mo30505i(io.sentry.EnumC7361t2.DEBUG, "Transaction was dropped as transaction name %s is ignored", r11.f48959p);
        r12 = r1.getClientReportRecorder();
        r13 = io.sentry.clientreport.EnumC7149d.EVENT_PROCESSOR;
        r12.mo31010a(r13, io.sentry.EnumC7261p.Transaction);
        r1.getClientReportRecorder().mo31011g(r13, io.sentry.EnumC7261p.Span, r11.f48962s.size() + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b4, code lost:
    
        return io.sentry.protocol.C7307w.f49159b;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0190  */
    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.protocol.C7307w mo31109g(io.sentry.protocol.C7276F r11, io.sentry.C7254n3 r12, io.sentry.InterfaceC7168f0 r13, io.sentry.C6826L r14, io.sentry.C7420x1 r15) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11569jG0.mo31109g(io.sentry.protocol.F, io.sentry.n3, io.sentry.f0, io.sentry.L, io.sentry.x1):io.sentry.protocol.w");
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: h */
    public void mo31110h(C7171f3 c7171f3, C6826L c6826l) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        AbstractC7386b.m31279t(c7171f3, "Session is required.");
        String str = c7171f3.f48711m;
        if (str == null || str.isEmpty()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            InterfaceC7251n0 serializer = sentryAndroidOptions.getSerializer();
            C7305u sdkVersion = sentryAndroidOptions.getSdkVersion();
            AbstractC7386b.m31279t(serializer, "Serializer is required.");
            mo31111i(new C7213c((C7307w) null, sdkVersion, C7201i2.m31130e(serializer, c7171f3)), c6826l);
        } catch (IOException e) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to capture session.", e);
        }
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: i */
    public C7307w mo31111i(C7213c c7213c, C6826L c6826l) {
        try {
            c6826l.m30523a();
            return m31460C(c7213c, c6826l);
        } catch (IOException e) {
            ((SentryAndroidOptions) this.f49897b).getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to capture envelope.", e);
            return C7307w.f49159b;
        }
    }

    @Override // io.sentry.InterfaceC7228k0
    public boolean isEnabled() {
        return this.f49896a;
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: j */
    public C7307w mo31112j(C7292k c7292k, C6826L c6826l, InterfaceC7168f0 interfaceC7168f0) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        if (AbstractC7398n.m31302b()) {
            return C7307w.f49159b;
        }
        C7230k2 c7230k2 = new C7230k2();
        C7286e c7286e = c7230k2.f47584b;
        c7286e.mo31167l(c7292k, "feedback");
        if (c7292k.f49070f == null) {
            c7292k.f49070f = interfaceC7168f0.getScreen();
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing feedback: %s", c7230k2.f47583a);
        if (m31463F(c7230k2, c6826l)) {
            if (c7230k2.f47591i == null) {
                c7230k2.f47591i = interfaceC7168f0.mo30456C();
            }
            if (c7230k2.f47587e == null) {
                c7230k2.m30655c(interfaceC7168f0.mo30496w());
            } else {
                for (Map.Entry entry : interfaceC7168f0.mo30496w().entrySet()) {
                    if (!c7230k2.f47587e.containsKey(entry.getKey())) {
                        c7230k2.f47587e.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            for (Map.Entry entry2 : new C7286e(interfaceC7168f0.mo30499z()).f49020a.entrySet()) {
                if (!c7286e.mo31157b(entry2.getKey())) {
                    c7286e.mo31167l(entry2.getValue(), (String) entry2.getKey());
                }
            }
            InterfaceC7262p0 mo30478c = interfaceC7168f0.mo30478c();
            if (c7286e.mo31165j() == null) {
                if (mo30478c == null) {
                    c7286e.mo31179x(C7265p3.m31209b(interfaceC7168f0.mo30465L()));
                } else {
                    c7286e.mo31179x(mo30478c.mo31090t());
                }
            }
            c7230k2 = m31476y(c7230k2, c6826l, interfaceC7168f0.mo30476W());
            if (c7230k2 == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Feedback was dropped by applyScope", new Object[0]);
                return C7307w.f49159b;
            }
        }
        C7230k2 m31476y = m31476y(c7230k2, c6826l, sentryAndroidOptions.getEventProcessors());
        if (m31476y != null) {
            InterfaceC6813H2 beforeSendFeedback = sentryAndroidOptions.getBeforeSendFeedback();
            if (beforeSendFeedback != null) {
                try {
                    C7397m m31301a = AbstractC7398n.m31301a();
                    try {
                        m31476y = ((C10502cl2) beforeSendFeedback).m11150b(m31476y, c6826l);
                        if (m31301a != null) {
                            m31301a.close();
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "The BeforeSendFeedback callback threw an exception.", th);
                    m31476y = null;
                }
            }
            if (m31476y == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                sentryAndroidOptions.getClientReportRecorder().mo31010a(EnumC7149d.BEFORE_SEND, EnumC7261p.Feedback);
            }
        }
        C7230k2 c7230k22 = m31476y;
        if (c7230k22 == null) {
            return C7307w.f49159b;
        }
        C7307w c7307w = C7307w.f49159b;
        C7307w c7307w2 = c7230k22.f47583a;
        if (c7307w2 == null) {
            c7307w2 = c7307w;
        }
        if (c7292k.f49069e == null) {
            C7307w mo30489p = interfaceC7168f0.mo30489p();
            C7307w mo30429C = sentryAndroidOptions.getReplayController().mo30429C(Boolean.FALSE);
            if (!mo30429C.equals(c7307w)) {
                mo30489p = mo30429C;
            }
            if (!mo30489p.equals(c7307w)) {
                c7292k.f49069e = mo30489p;
            }
        }
        try {
            try {
                C7213c m31467o = m31467o(c7230k22, m31457s(c6826l), null, m31472u(interfaceC7168f0, c6826l, c7230k22, c7230k22.f48850v), null);
                c6826l.m30523a();
                return m31467o != null ? m31460C(m31467o, c6826l) : c7307w2;
            } catch (SentryEnvelopeException e) {
                e = e;
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing feedback %s failed.", c7307w2);
                return C7307w.f49159b;
            } catch (IOException e2) {
                e = e2;
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing feedback %s failed.", c7307w2);
                return C7307w.f49159b;
            }
        } catch (SentryEnvelopeException | IOException e3) {
            e = e3;
        }
    }

    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: k */
    public C7307w mo31113k(C7383u1 c7383u1) {
        AbstractC7386b.m31279t(c7383u1, "profileChunk is required.");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Capturing profile chunk: %s", c7383u1.f49393c);
        C7307w c7307w = c7383u1.f49393c;
        C7287f m31218a = C7287f.m31218a(c7383u1.f49391a, sentryAndroidOptions);
        if (m31218a != null) {
            c7383u1.f49391a = m31218a;
        }
        try {
            return m31460C(new C7213c(new C7160d2(c7307w, sentryAndroidOptions.getSdkVersion(), null), Collections.singletonList("application/x-perfetto-trace".equals(c7383u1.f49401k) ? C7201i2.m31128c(c7383u1, sentryAndroidOptions.getSerializer()) : C7201i2.m31129d(c7383u1, sentryAndroidOptions.getSerializer(), sentryAndroidOptions.getProfilerConverter()))), null);
        } catch (SentryEnvelopeException e) {
            e = e;
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing profile chunk %s failed.", c7307w);
            return C7307w.f49159b;
        } catch (IOException e2) {
            e = e2;
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing profile chunk %s failed.", c7307w);
            return C7307w.f49159b;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0291, code lost:
    
        if ((r0.f48705g != io.sentry.EnumC7166e3.Ok) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0375, code lost:
    
        if ((r2.m31153f() != null) != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x030a, code lost:
    
        if (r0.f48705g != r13) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x031b, code lost:
    
        if (r0.f48701c.get() <= 0) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0100, code lost:
    
        r8.getLogger().mo30505i(io.sentry.EnumC7361t2.DEBUG, "Event was dropped as it matched a string/pattern in ignoredErrors", r0.f48845q);
        r8.getClientReportRecorder().mo31010a(io.sentry.clientreport.EnumC7149d.EVENT_PROCESSOR, io.sentry.EnumC7261p.Error);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011e, code lost:
    
        return io.sentry.protocol.C7307w.f49159b;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0320 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0362 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03d4 A[Catch: SentryEnvelopeException -> 0x03d9, IOException -> 0x03db, TryCatch #6 {SentryEnvelopeException -> 0x03d9, IOException -> 0x03db, blocks: (B:215:0x03ca, B:191:0x03ce, B:193:0x03d4, B:194:0x03de, B:196:0x03ea), top: B:214:0x03ca }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ea A[Catch: SentryEnvelopeException -> 0x03d9, IOException -> 0x03db, TRY_LEAVE, TryCatch #6 {SentryEnvelopeException -> 0x03d9, IOException -> 0x03db, blocks: (B:215:0x03ca, B:191:0x03ce, B:193:0x03d4, B:194:0x03de, B:196:0x03ea), top: B:214:0x03ca }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02c0  */
    @Override // io.sentry.InterfaceC7228k0
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.protocol.C7307w mo31114l(io.sentry.C7230k2 r18, io.sentry.InterfaceC7168f0 r19, io.sentry.C6826L r20) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11569jG0.mo31114l(io.sentry.k2, io.sentry.f0, io.sentry.L):io.sentry.protocol.w");
    }

    /* renamed from: m */
    public void m31465m(boolean z, Float f) {
        Insets hiddenStateInsets;
        int i;
        JY1 jy1;
        Insets shownStateInsets;
        C13953xt2 c13953xt2 = (C13953xt2) this.f49897b;
        if (c13953xt2 == null) {
            throw new IllegalStateException("Controller should not be null");
        }
        Q22 q22 = c13953xt2.f60727a;
        C7507k0 c7507k0 = new C7507k0(this, 20);
        C6552fG c6552fG = new C6552fG(c13953xt2, 10);
        if (z) {
            shownStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getShownStateInsets();
            i = C9670Sw0.m6814d(shownStateInsets).f14255d;
        } else {
            hiddenStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getHiddenStateInsets();
            i = C9670Sw0.m6814d(hiddenStateInsets).f14255d;
        }
        float f2 = i;
        C7965qY c7965qY = new C7965qY(c6552fG, c7507k0);
        if (Float.isNaN(f2)) {
            jy1 = new JY1(c7965qY);
        } else {
            JY1 jy12 = new JY1(c7965qY, 0);
            jy12.f7232m = null;
            jy12.f7233n = Float.MAX_VALUE;
            jy12.f7234o = false;
            jy12.f7232m = new KY1(f2);
            jy1 = jy12;
        }
        if (jy1.f7232m == null) {
            jy1.f7232m = new KY1();
        }
        KY1 ky1 = jy1.f7232m;
        AbstractC10379bz0.m10861m(ky1, "spring");
        ky1.m4149a(1.0f);
        ky1.m4150b(1500.0f);
        if (f != null) {
            jy1.f7220a = f.floatValue();
        }
        C11243hG0 c11243hG0 = new C11243hG0(this, 0);
        ArrayList arrayList = jy1.f7230k;
        if (!arrayList.contains(c11243hG0)) {
            arrayList.add(c11243hG0);
        }
        jy1.m3831g();
        this.f49901f = jy1;
    }

    /* renamed from: n */
    public void m31466n(AbstractC6879Y1 abstractC6879Y1, InterfaceC7168f0 interfaceC7168f0, boolean z) {
        if (interfaceC7168f0 != null) {
            if (abstractC6879Y1.f47586d == null) {
                abstractC6879Y1.f47586d = interfaceC7168f0.mo30477a();
            }
            if (abstractC6879Y1.f47591i == null) {
                abstractC6879Y1.f47591i = interfaceC7168f0.mo30456C();
            }
            if (abstractC6879Y1.f47587e == null) {
                abstractC6879Y1.m30655c(interfaceC7168f0.mo30496w());
            } else {
                for (Map.Entry entry : interfaceC7168f0.mo30496w().entrySet()) {
                    if (!abstractC6879Y1.f47587e.containsKey(entry.getKey())) {
                        abstractC6879Y1.f47587e.put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            List list = abstractC6879Y1.f47595m;
            if (list == null || list.isEmpty()) {
                if (!z) {
                    abstractC6879Y1.f47595m = new ArrayList(new ArrayList(interfaceC7168f0.mo30493t()));
                }
            } else if (!z) {
                Queue mo30493t = interfaceC7168f0.mo30493t();
                List list2 = abstractC6879Y1.f47595m;
                if (list2 != null && !mo30493t.isEmpty()) {
                    list2.addAll(mo30493t);
                    Collections.sort(list2, (C6883Z1) this.f49899d);
                }
            }
            if (abstractC6879Y1.f47597o == null) {
                Map extras = interfaceC7168f0.getExtras();
                abstractC6879Y1.f47597o = extras != null ? new HashMap(extras) : null;
            } else {
                for (Map.Entry entry2 : interfaceC7168f0.getExtras().entrySet()) {
                    if (!abstractC6879Y1.f47597o.containsKey(entry2.getKey())) {
                        abstractC6879Y1.f47597o.put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
            C7286e c7286e = abstractC6879Y1.f47584b;
            for (Map.Entry entry3 : new C7286e(interfaceC7168f0.mo30499z()).f49020a.entrySet()) {
                if (!c7286e.mo31157b(entry3.getKey())) {
                    c7286e.mo31167l(entry3.getValue(), (String) entry3.getKey());
                }
            }
        }
    }

    /* renamed from: o */
    public C7213c m31467o(AbstractC6879Y1 abstractC6879Y1, ArrayList arrayList, C7171f3 c7171f3, C7254n3 c7254n3, C7420x1 c7420x1) {
        C7307w c7307w;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        ArrayList arrayList2 = new ArrayList();
        if (abstractC6879Y1 != null) {
            InterfaceC7251n0 serializer = sentryAndroidOptions.getSerializer();
            Charset charset = C7201i2.f48782d;
            AbstractC7386b.m31279t(serializer, "ISerializer is required.");
            C7213c c7213c = new C7213c(new CallableC6414d9(16, serializer, abstractC6879Y1));
            arrayList2.add(new C7201i2(new C7225j2(EnumC7356s2.resolve(abstractC6879Y1), new CallableC7165e2(c7213c, 9), C3597R5.f29669M, null, null), new CallableC7165e2(c7213c, 10)));
            c7307w = abstractC6879Y1.f47583a;
        } else {
            c7307w = null;
        }
        if (c7171f3 != null) {
            arrayList2.add(C7201i2.m31130e(sentryAndroidOptions.getSerializer(), c7171f3));
        }
        if (c7420x1 != null) {
            long maxTraceFileSize = sentryAndroidOptions.getMaxTraceFileSize();
            InterfaceC7251n0 serializer2 = sentryAndroidOptions.getSerializer();
            Charset charset2 = C7201i2.f48782d;
            File file = c7420x1.f49487a;
            C7213c c7213c2 = new C7213c(new CallableC7170f2(file, maxTraceFileSize, c7420x1, serializer2));
            arrayList2.add(new C7201i2(new C7225j2(EnumC7356s2.Profile, new CallableC7165e2(c7213c2, 7), "application-json", file.getName(), null), new CallableC7165e2(c7213c2, 8)));
            if (c7307w == null) {
                c7307w = new C7307w(c7420x1.f49509w);
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C6885a c6885a = (C6885a) it.next();
                InterfaceC7251n0 serializer3 = sentryAndroidOptions.getSerializer();
                ILogger logger = sentryAndroidOptions.getLogger();
                long maxAttachmentSize = sentryAndroidOptions.getMaxAttachmentSize();
                Charset charset3 = C7201i2.f48782d;
                C7213c c7213c3 = new C7213c(new CallableC7170f2(c6885a, maxAttachmentSize, serializer3, logger));
                arrayList2.add(new C7201i2(new C7225j2(EnumC7356s2.Attachment, new CallableC7165e2(c7213c3, 4), c6885a.f47624e, c6885a.f47623d, c6885a.f47625f), new CallableC7165e2(c7213c3, 5)));
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new C7213c(new C7160d2(c7307w, sentryAndroidOptions.getSdkVersion(), c7254n3), arrayList2);
    }

    /* renamed from: p */
    public C7213c m31468p(C7417w2 c7417w2) {
        ArrayList arrayList = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        InterfaceC7251n0 serializer = sentryAndroidOptions.getSerializer();
        Charset charset = C7201i2.f48782d;
        AbstractC7386b.m31279t(serializer, "ISerializer is required.");
        C7213c c7213c = new C7213c(new CallableC6414d9(15, serializer, c7417w2));
        arrayList.add(new C7201i2(new C7225j2(EnumC7356s2.Log, new CallableC7165e2(c7213c, 2), "application/vnd.sentry.items.log+json", null, null, null, Integer.valueOf(((List) c7417w2.f49480b).size())), new CallableC7165e2(c7213c, 3)));
        return new C7213c(new C7160d2(null, sentryAndroidOptions.getSdkVersion(), null), arrayList);
    }

    /* renamed from: q */
    public C7213c m31469q(C6789B2 c6789b2) {
        ArrayList arrayList = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        InterfaceC7251n0 serializer = sentryAndroidOptions.getSerializer();
        Charset charset = C7201i2.f48782d;
        AbstractC7386b.m31279t(serializer, "ISerializer is required.");
        C7213c c7213c = new C7213c(new CallableC6414d9(18, serializer, c6789b2));
        arrayList.add(new C7201i2(new C7225j2(EnumC7356s2.TraceMetric, new CallableC7165e2(c7213c, 16), "application/vnd.sentry.items.trace-metric+json", null, null, null, Integer.valueOf(c6789b2.f47350a.size())), new CallableC7165e2(c7213c, 17)));
        return new C7213c(new C7160d2(null, sentryAndroidOptions.getSdkVersion(), null), arrayList);
    }

    /* renamed from: r */
    public C7213c m31470r(final C6872W2 c6872w2, final C6792C1 c6792c1, C7254n3 c7254n3, final boolean z) {
        ArrayList arrayList = new ArrayList();
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        final InterfaceC7251n0 serializer = sentryAndroidOptions.getSerializer();
        final ILogger logger = sentryAndroidOptions.getLogger();
        Charset charset = C7201i2.f48782d;
        final File file = c6872w2.f47568p;
        C7213c c7213c = new C7213c(new Callable() { // from class: io.sentry.g2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC7251n0 interfaceC7251n0 = InterfaceC7251n0.this;
                C6872W2 c6872w22 = c6872w2;
                File file2 = file;
                ILogger iLogger = logger;
                boolean z2 = z;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, C7201i2.f48782d), 512);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            interfaceC7251n0.mo30580c(c6872w22, bufferedWriter);
                            linkedHashMap.put(EnumC7356s2.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                            byteArrayOutputStream.reset();
                            C6792C1 c6792c12 = c6792c1;
                            if (c6792c12 != null) {
                                interfaceC7251n0.mo30580c(c6792c12, bufferedWriter);
                                linkedHashMap.put(EnumC7356s2.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                                byteArrayOutputStream.reset();
                            }
                            if (file2 != null && file2.exists()) {
                                byte[] m31277r = AbstractC7386b.m31277r(file2.getPath(), 10485760L);
                                if (m31277r.length > 0) {
                                    linkedHashMap.put(EnumC7356s2.ReplayVideo.getItemType(), m31277r);
                                }
                            }
                            byte[] m31131i = C7201i2.m31131i(linkedHashMap);
                            bufferedWriter.close();
                            byteArrayOutputStream.close();
                            if (file2 != null) {
                                if (z2) {
                                    return m31131i;
                                }
                            }
                            return m31131i;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        iLogger.mo30504f(EnumC7361t2.ERROR, "Could not serialize replay recording", th);
                        if (file2 == null) {
                            return null;
                        }
                        if (z2) {
                            AbstractC7386b.m31266g(file2.getParentFile());
                            return null;
                        }
                        file2.delete();
                        return null;
                    } finally {
                        if (file2 != null) {
                            if (z2) {
                                AbstractC7386b.m31266g(file2.getParentFile());
                            } else {
                                file2.delete();
                            }
                        }
                    }
                }
            }
        });
        arrayList.add(new C7201i2(new C7225j2(EnumC7356s2.ReplayVideo, new CallableC7165e2(c7213c, 13), null, null, null), new CallableC7165e2(c7213c, 15)));
        return new C7213c(new C7160d2(c6872w2.f47583a, sentryAndroidOptions.getSessionReplay().f47608n, c7254n3), arrayList);
    }

    /* renamed from: t */
    public int m31471t() {
        C13953xt2 c13953xt2 = (C13953xt2) this.f49897b;
        if (c13953xt2 != null) {
            return c13953xt2.m35892b().f14255d;
        }
        throw new IllegalStateException("Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true");
    }

    /* renamed from: u */
    public C7254n3 m31472u(InterfaceC7168f0 interfaceC7168f0, C6826L c6826l, AbstractC6879Y1 abstractC6879Y1, String str) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        if (InterfaceC7187b.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"))) {
            if (abstractC6879Y1 != null) {
                C7125c c7125c = new C7125c(sentryAndroidOptions.getLogger());
                C7286e c7286e = abstractC6879Y1.f47584b;
                C7185h3 mo31165j = c7286e.mo31165j();
                c7125c.m30961d("sentry-trace_id", mo31165j != null ? mo31165j.f48759a.m31222a() : null);
                c7125c.m30961d("sentry-public_key", sentryAndroidOptions.retrieveParsedDsn().f47354b);
                c7125c.m30961d("sentry-release", abstractC6879Y1.f47588f);
                c7125c.m30961d("sentry-environment", abstractC6879Y1.f47589g);
                c7125c.m30961d("sentry-org_id", sentryAndroidOptions.getEffectiveOrgId());
                c7125c.m30961d("sentry-transaction", str);
                if (c7125c.f48591f) {
                    c7125c.f48588c = null;
                }
                c7125c.m30961d("sentry-sampled", null);
                if (c7125c.f48591f) {
                    c7125c.f48589d = null;
                }
                Object mo31159d = c7286e.mo31159d("replay_id");
                if (mo31159d != null && !mo31159d.toString().equals(C7307w.f49159b.m31222a())) {
                    c7125c.m30961d("sentry-replay_id", mo31159d.toString());
                    c7286e.mo31169n("replay_id");
                }
                c7125c.f48591f = false;
                return c7125c.m30963f();
            }
        } else if (interfaceC7168f0 != null) {
            InterfaceC7317r0 mo30485l = interfaceC7168f0.mo30485l();
            return mo30485l != null ? mo30485l.mo31080j() : ((C7125c) interfaceC7168f0.mo30473T(new C6954g(10, interfaceC7168f0, sentryAndroidOptions)).f61107f).m30963f();
        }
        return null;
    }

    /* renamed from: v */
    public int m31473v(int i) {
        Insets hiddenStateInsets;
        Insets shownStateInsets;
        C13953xt2 c13953xt2 = (C13953xt2) this.f49897b;
        if (c13953xt2 == null) {
            throw new IllegalStateException("Current WindowInsetsAnimationController is null.This should only be called if isAnimationInProgress() returns true");
        }
        Q22 q22 = c13953xt2.f60727a;
        hiddenStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getHiddenStateInsets();
        int i2 = C9670Sw0.m6814d(hiddenStateInsets).f14255d;
        shownStateInsets = ((WindowInsetsAnimationController) q22.f12171a).getShownStateInsets();
        int i3 = C9670Sw0.m6814d(shownStateInsets).f14255d;
        boolean z = this.f49896a;
        int i4 = z ? i3 : i2;
        int i5 = z ? i2 : i3;
        int m29587r = C10987fk0.m29587r(i, i2, i3);
        int i6 = c13953xt2.m35892b().f14255d - m29587r;
        ((WindowInsetsAnimationController) q22.f12171a).setInsetsAndAlpha(C9670Sw0.m6813c(0, 0, 0, m29587r).m6815e(), 1.0f, (m29587r - i4) / (i5 - i4));
        return i6;
    }

    /* renamed from: w */
    public void mo31474w() {
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = (MainActivity) this.f49897b;
        Resources.Theme theme = mainActivity.getTheme();
        if (theme.resolveAttribute(2130970211, typedValue, true)) {
            this.f49898c = Integer.valueOf(typedValue.resourceId);
            this.f49899d = Integer.valueOf(typedValue.data);
        }
        if (theme.resolveAttribute(2130970209, typedValue, true)) {
            this.f49900e = AbstractC12602pe0.m33386y(typedValue.resourceId, mainActivity);
        }
        if (theme.resolveAttribute(2130969876, typedValue, true)) {
            this.f49896a = typedValue.resourceId == 2131166290;
        }
        m31462E(theme, typedValue);
    }

    /* renamed from: x */
    public C7230k2 m31475x(C7230k2 c7230k2, C6826L c6826l, List list) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC6802F interfaceC6802F = (InterfaceC6802F) it.next();
            try {
                boolean z = interfaceC6802F instanceof C6912L;
                boolean isInstance = InterfaceC7187b.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"));
                if (isInstance && z) {
                    ((C6912L) interfaceC6802F).mo30450g(c7230k2, c6826l);
                } else if (!isInstance && !z) {
                    c7230k2 = interfaceC6802F.mo30450g(c7230k2, c6826l);
                }
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "An exception occurred while processing event by processor: %s", interfaceC6802F.getClass().getName());
            }
            if (c7230k2 == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Event was dropped by a processor: %s", interfaceC6802F.getClass().getName());
                sentryAndroidOptions.getClientReportRecorder().mo31010a(EnumC7149d.EVENT_PROCESSOR, EnumC7261p.Error);
                break;
            }
        }
        return c7230k2;
    }

    /* renamed from: y */
    public C7230k2 m31476y(C7230k2 c7230k2, C6826L c6826l, List list) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC6802F interfaceC6802F = (InterfaceC6802F) it.next();
            try {
                c7230k2 = interfaceC6802F.mo30450g(c7230k2, c6826l);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "An exception occurred while processing feedback event by processor: %s", interfaceC6802F.getClass().getName());
            }
            if (c7230k2 == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Feedback event was dropped by a processor: %s", interfaceC6802F.getClass().getName());
                sentryAndroidOptions.getClientReportRecorder().mo31010a(EnumC7149d.EVENT_PROCESSOR, EnumC7261p.Feedback);
                break;
            }
        }
        return c7230k2;
    }

    /* renamed from: z */
    public C7409v2 m31477z(C7409v2 c7409v2, List list) {
        C7409v2 c7409v22;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f49897b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC6802F interfaceC6802F = (InterfaceC6802F) it.next();
            try {
                c7409v22 = interfaceC6802F.mo30449e(c7409v2);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "An exception occurred while processing log event by processor: %s", interfaceC6802F.getClass().getName());
                c7409v22 = c7409v2;
            }
            if (c7409v22 == null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Log event was dropped by a processor: %s", interfaceC6802F.getClass().getName());
                InterfaceC7151f clientReportRecorder = sentryAndroidOptions.getClientReportRecorder();
                EnumC7149d enumC7149d = EnumC7149d.EVENT_PROCESSOR;
                clientReportRecorder.mo31010a(enumC7149d, EnumC7261p.LogItem);
                sentryAndroidOptions.getClientReportRecorder().mo31011g(enumC7149d, EnumC7261p.LogByte, AbstractC7388d.m31288b(sentryAndroidOptions.getSerializer(), sentryAndroidOptions.getLogger(), c7409v2));
                return c7409v22;
            }
            c7409v2 = c7409v22;
        }
        return c7409v2;
    }

    public C11569jG0(SentryAndroidOptions sentryAndroidOptions) {
        this.f49899d = new C6883Z1();
        this.f49897b = sentryAndroidOptions;
        this.f49896a = true;
        InterfaceC7359t0 transportFactory = sentryAndroidOptions.getTransportFactory();
        if (transportFactory instanceof C7244m1) {
            transportFactory = new C6854S0();
            sentryAndroidOptions.setTransportFactory(transportFactory);
        }
        C6790C retrieveParsedDsn = sentryAndroidOptions.retrieveParsedDsn();
        String sentryClientName = sentryAndroidOptions.getSentryClientName();
        URI uri = retrieveParsedDsn.f47355c;
        String uri2 = uri.resolve(uri.getPath() + "/envelope/").toString();
        String str = retrieveParsedDsn.f47354b;
        String str2 = retrieveParsedDsn.f47353a;
        StringBuilder sb = new StringBuilder("Sentry sentry_version=7,sentry_client=");
        sb.append(sentryClientName);
        sb.append(",sentry_key=");
        sb.append(str);
        sb.append((str2 == null || str2.length() <= 0) ? "" : ",sentry_secret=".concat(str2));
        String sb2 = sb.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", sentryClientName);
        hashMap.put("X-Sentry-Auth", sb2);
        this.f49898c = transportFactory.mo30597l(sentryAndroidOptions, new C7213c(hashMap, uri2));
        if (sentryAndroidOptions.getLogs().f47489a) {
            this.f49900e = sentryAndroidOptions.getLogs().f47490b.mo30890c(sentryAndroidOptions, this);
        } else {
            this.f49900e = C7241e.f48873b;
        }
        if (sentryAndroidOptions.getMetrics().f47496a) {
            this.f49901f = sentryAndroidOptions.getMetrics().f47497b.mo30891c(sentryAndroidOptions, this);
        } else {
            this.f49901f = C7249c.f48881a;
        }
    }

    public C11569jG0(MainActivity mainActivity) {
        this.f49897b = mainActivity;
    }
}
