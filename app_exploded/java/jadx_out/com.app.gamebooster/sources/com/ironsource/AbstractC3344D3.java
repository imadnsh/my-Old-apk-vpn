package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.D3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC3344D3 {

    /* renamed from: a */
    private final int f28264a;

    /* renamed from: b */
    private final String f28265b;

    /* renamed from: c */
    private final boolean f28266c;

    /* renamed from: d */
    private final C3354Dd f28267d;

    public AbstractC3344D3(int i, String str, boolean z, C3354Dd c3354Dd) {
        AbstractC10379bz0.m10865q(str, "placementName");
        this.f28264a = i;
        this.f28265b = str;
        this.f28266c = z;
        this.f28267d = c3354Dd;
    }

    /* renamed from: a */
    public final C3354Dd m18017a() {
        return this.f28267d;
    }

    /* renamed from: b */
    public final int m18019b() {
        return this.f28264a;
    }

    /* renamed from: c */
    public final String m18020c() {
        return this.f28265b;
    }

    /* renamed from: d */
    public final boolean m18021d() {
        return this.f28266c;
    }

    public String toString() {
        return AbstractC8323vk.m35202m("placement name: ", this.f28265b);
    }

    /* renamed from: a */
    public final boolean m18018a(int i) {
        return this.f28264a == i;
    }

    public /* synthetic */ AbstractC3344D3(int i, String str, boolean z, C3354Dd c3354Dd, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : c3354Dd);
    }
}
