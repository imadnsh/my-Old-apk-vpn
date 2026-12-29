package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.rg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5280rg {

    /* renamed from: a */
    private String f37186a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5280rg() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final String m23588a() {
        return this.f37186a;
    }

    /* renamed from: b */
    public final String m23589b() {
        return this.f37186a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5280rg) && AbstractC10379bz0.m10859k(this.f37186a, ((C5280rg) obj).f37186a);
    }

    public int hashCode() {
        String str = this.f37186a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC8323vk.m35203n("TestSuiteSettings(controllerUrl=", this.f37186a, ")");
    }

    public C5280rg(String str) {
        this.f37186a = str;
    }

    /* renamed from: a */
    public final C5280rg m23587a(String str) {
        return new C5280rg(str);
    }

    /* renamed from: b */
    public final void m23590b(String str) {
        this.f37186a = str;
    }

    public /* synthetic */ C5280rg(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    /* renamed from: a */
    public static /* synthetic */ C5280rg m23586a(C5280rg c5280rg, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5280rg.f37186a;
        }
        return c5280rg.m23587a(str);
    }
}
