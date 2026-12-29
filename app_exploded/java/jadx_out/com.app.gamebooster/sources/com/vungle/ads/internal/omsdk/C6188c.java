package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.C5844R;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC6595fw;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.Ti2;
import p000.Uv2;
import p000.Zn2;

/* renamed from: com.vungle.ads.internal.omsdk.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6188c {

    /* renamed from: a */
    public final Context f42351a;

    /* renamed from: b */
    public final Handler f42352b;

    /* renamed from: c */
    public AtomicReference f42353c;

    /* renamed from: d */
    public AtomicReference f42354d;

    public C6188c(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f42351a = context;
        this.f42352b = new Handler(Looper.getMainLooper());
        this.f42353c = new AtomicReference(null);
        this.f42354d = new AtomicReference(null);
    }

    /* renamed from: a */
    public static final void m28175a(C6188c c6188c) {
        Object m34972o;
        AbstractC10379bz0.m10865q(c6188c, "this$0");
        try {
            if (!Omid.isActive()) {
                Omid.activate(c6188c.f42351a);
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("error: ");
            m17298a.append(m31478a.getLocalizedMessage());
            AbstractC6363v.m28588b("OMInjector", m17298a.toString());
        }
    }

    /* renamed from: b */
    public final void m28179b() {
        this.f42352b.post(new Zn2(this, 13));
    }

    /* renamed from: a */
    public final void m28178a(File file) {
        FileWriter fileWriter;
        AbstractC10379bz0.m10865q(file, "dir");
        ArrayList arrayList = new ArrayList();
        File file2 = new File(file, "omsdk.js");
        if (!file2.exists()) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("injecting omsdk.js to ");
            m17298a.append(file2.getAbsolutePath());
            AbstractC6363v.m28583a("OMInjector", m17298a.toString());
            String m28176a = m28176a();
            if (m28176a != null) {
                fileWriter = new FileWriter(file2);
                try {
                    fileWriter.write(m28176a);
                    fileWriter.flush();
                    fileWriter.close();
                } finally {
                }
            }
            arrayList.add(file2);
        }
        File file3 = new File(file, "omsdk-session.js");
        if (file3.exists()) {
            return;
        }
        boolean z2 = AbstractC6364w.f42790a;
        StringBuilder m17298a2 = AbstractC3251l.m17298a("injecting omsdk-session.js to ");
        m17298a2.append(file3.getAbsolutePath());
        AbstractC6363v.m28583a("OMInjector", m17298a2.toString());
        String str = (String) this.f42354d.get();
        if (str == null) {
            str = m28177a(C5844R.raw.omid_session_client_v1_6_9);
            this.f42354d.set(str);
        }
        if (str != null) {
            fileWriter = new FileWriter(file3);
            try {
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            } finally {
            }
        }
        arrayList.add(file3);
    }

    /* renamed from: a */
    public final String m28176a() {
        String str = (String) this.f42353c.get();
        if (str != null) {
            return str;
        }
        String m28177a = m28177a(C5844R.raw.omsdk_v1_6_9);
        this.f42353c.set(m28177a);
        return m28177a;
    }

    /* renamed from: a */
    public final String m28177a(int i) {
        Object m34972o;
        try {
            InputStream openRawResource = this.f42351a.getResources().openRawResource(i);
            AbstractC10379bz0.m10864p(openRawResource, "context.resources.openRawResource(resId)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRawResource, AbstractC6595fw.f45310a), 8192);
            try {
                m34972o = Uv2.m7497c0(bufferedReader);
                bufferedReader.close();
            } finally {
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (String) m34972o;
    }
}
