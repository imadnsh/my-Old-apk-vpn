package com.safedk.android.analytics.reporters;

/* renamed from: com.safedk.android.analytics.reporters.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5644c {

    /* renamed from: a */
    public static final String f40795a = "application";

    /* renamed from: b */
    private StackTraceElement f40796b;

    /* renamed from: c */
    private String f40797c;

    /* renamed from: d */
    private String f40798d;

    /* renamed from: e */
    private int f40799e;

    public C5644c(StackTraceElement stackTraceElement, String str) {
        this.f40796b = stackTraceElement;
        this.f40797c = str;
    }

    public C5644c(StackTraceElement stackTraceElement) {
        this.f40796b = stackTraceElement;
        this.f40797c = "application";
    }

    /* renamed from: a */
    public StackTraceElement m26650a() {
        return this.f40796b;
    }

    /* renamed from: b */
    public String m26652b() {
        return this.f40797c;
    }

    /* renamed from: c */
    public int m26653c() {
        return this.f40799e;
    }

    /* renamed from: a */
    public void m26651a(int i) {
        this.f40799e = i;
    }
}
