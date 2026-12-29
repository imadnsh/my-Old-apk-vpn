package com.ironsource;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC13814x12;
import p000.E12;

/* renamed from: com.ironsource.hf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5039hf {

    /* renamed from: a */
    private final String f35190a;

    /* renamed from: b */
    private final List<String> f35191b;

    /* renamed from: c */
    private final boolean f35192c;

    public C5039hf(String str, List<String> list, boolean z) {
        this.f35190a = str;
        this.f35191b = list;
        this.f35192c = z;
    }

    /* renamed from: a */
    public final boolean m21932a() {
        if (this.f35192c) {
            List<String> list = this.f35191b;
            if (list != null && !list.isEmpty()) {
                for (String str : list) {
                    String str2 = this.f35190a;
                    if (str2 != null && E12.m1735v0(str2, str, false)) {
                        return true;
                    }
                }
            }
            return false;
        }
        List<String> list2 = this.f35191b;
        if (list2 != null && !list2.isEmpty()) {
            for (String str3 : list2) {
                String str4 = this.f35190a;
                if (str4 != null && AbstractC13814x12.m35631y0(str4, str3, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public final String m21933b() {
        return this.f35190a;
    }

    public /* synthetic */ C5039hf(String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? false : z);
    }
}
