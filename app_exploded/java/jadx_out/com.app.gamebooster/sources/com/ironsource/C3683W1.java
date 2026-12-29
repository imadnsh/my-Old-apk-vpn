package com.ironsource;

import android.text.TextUtils;
import java.util.HashSet;

/* renamed from: com.ironsource.W1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3683W1 {

    /* renamed from: c */
    private String f30097c;

    /* renamed from: d */
    private String f30098d;

    /* renamed from: f */
    private int f30100f;

    /* renamed from: b */
    private HashSet<String> f30096b = new HashSet<>();

    /* renamed from: a */
    private boolean f30095a = false;

    /* renamed from: e */
    private boolean f30099e = false;

    /* renamed from: g */
    private boolean f30101g = true;

    /* renamed from: a */
    public void m20018a(boolean z) {
        this.f30095a = z;
    }

    /* renamed from: b */
    public HashSet<String> m20019b() {
        return this.f30096b;
    }

    /* renamed from: c */
    public void m20023c(String str) {
        this.f30097c = str;
    }

    /* renamed from: d */
    public String m20025d() {
        return this.f30097c;
    }

    /* renamed from: e */
    public boolean m20026e() {
        return this.f30099e;
    }

    /* renamed from: f */
    public boolean m20027f() {
        return this.f30095a;
    }

    /* renamed from: g */
    public boolean m20028g() {
        return this.f30101g;
    }

    /* renamed from: a */
    public void m20017a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f30096b.add(str);
    }

    /* renamed from: b */
    public void m20020b(String str) {
        this.f30098d = str;
    }

    /* renamed from: c */
    public String m20022c() {
        return this.f30098d;
    }

    /* renamed from: b */
    public void m20021b(boolean z) {
        this.f30101g = z;
    }

    /* renamed from: c */
    public void m20024c(boolean z) {
        this.f30099e = z;
    }

    /* renamed from: a */
    public int m20015a() {
        return this.f30100f;
    }

    /* renamed from: a */
    public void m20016a(int i) {
        this.f30100f = i;
    }
}
