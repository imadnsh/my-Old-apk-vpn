package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC8323vk;
import p000.C13752wh0;
import p000.KF0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GlideException extends Exception {

    /* renamed from: f */
    public static final StackTraceElement[] f26595f = new StackTraceElement[0];

    /* renamed from: a */
    public final List f26596a;

    /* renamed from: b */
    public KF0 f26597b;

    /* renamed from: c */
    public int f26598c;

    /* renamed from: d */
    public Class f26599d;

    /* renamed from: e */
    public final String f26600e;

    public GlideException(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    /* renamed from: a */
    public static void m16012a(Throwable th, ArrayList arrayList) {
        if (th instanceof GlideException) {
            Iterator it = ((GlideException) th).f26596a.iterator();
            while (it.hasNext()) {
                m16012a((Throwable) it.next(), arrayList);
            }
        } else if (th != null) {
            arrayList.add(th);
        }
    }

    /* renamed from: b */
    public static void m16013b(List list, C13752wh0 c13752wh0) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            c13752wh0.append("Cause (");
            int i2 = i + 1;
            c13752wh0.append(String.valueOf(i2));
            c13752wh0.append(" of ");
            c13752wh0.append(String.valueOf(size));
            c13752wh0.append("): ");
            Throwable th = (Throwable) list.get(i);
            if (th instanceof GlideException) {
                ((GlideException) th).m16016e(c13752wh0);
            } else {
                m16014c(th, c13752wh0);
            }
            i = i2;
        }
    }

    /* renamed from: c */
    public static void m16014c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    /* renamed from: d */
    public final void m16015d() {
        ArrayList arrayList = new ArrayList();
        m16012a(this, arrayList);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i("Glide", sb.toString(), (Throwable) arrayList.get(i));
            i = i2;
        }
    }

    /* renamed from: e */
    public final void m16016e(Appendable appendable) {
        m16014c(this, appendable);
        try {
            m16013b(this.f26596a, new C13752wh0(appendable));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f26600e);
        String str2 = "";
        if (this.f26599d != null) {
            str = ", " + this.f26599d;
        } else {
            str = "";
        }
        sb.append(str);
        int i = this.f26598c;
        sb.append(i != 0 ? ", ".concat(AbstractC8323vk.m35215z(i)) : "");
        if (this.f26597b != null) {
            str2 = ", " + this.f26597b;
        }
        sb.append(str2);
        ArrayList arrayList = new ArrayList();
        m16012a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            sb.append(" root causes:");
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = (Throwable) it.next();
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        m16016e(System.err);
    }

    public GlideException(String str, List list) {
        this.f26600e = str;
        setStackTrace(f26595f);
        this.f26596a = list;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        m16016e(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        m16016e(printWriter);
    }
}
