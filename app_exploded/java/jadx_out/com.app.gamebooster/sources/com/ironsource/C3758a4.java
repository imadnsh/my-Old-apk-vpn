package com.ironsource;

import java.util.ArrayList;

/* renamed from: com.ironsource.a4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3758a4 {

    /* renamed from: a */
    private a f30394a = a.NOT_READY;

    /* renamed from: b */
    private ArrayList f30395b = new ArrayList();

    /* renamed from: c */
    private String f30396c;

    /* renamed from: com.ironsource.a4$a */
    public enum a {
        NOT_READY,
        READY
    }

    public C3758a4(String str) {
        this.f30396c = str;
    }

    /* renamed from: a */
    public synchronized void m20411a(Runnable runnable) {
        if (this.f30394a != a.READY) {
            this.f30395b.add(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    public synchronized void m20412b() {
        this.f30394a = a.NOT_READY;
    }

    /* renamed from: c */
    public synchronized void m20413c() {
        this.f30394a = a.READY;
    }

    /* renamed from: a */
    public synchronized void m20410a() {
        try {
            Object[] array = this.f30395b.toArray();
            for (int i = 0; i < array.length; i++) {
                ((Runnable) array[i]).run();
                array[i] = null;
            }
            this.f30395b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
