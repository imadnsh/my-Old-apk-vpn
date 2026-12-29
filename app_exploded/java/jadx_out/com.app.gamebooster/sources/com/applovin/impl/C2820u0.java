package com.applovin.impl;

import com.applovin.impl.C2839w0;
import com.applovin.impl.sdk.utils.StringUtils;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2820u0 {

    /* renamed from: a */
    private final StringBuilder f26021a = new StringBuilder();

    /* renamed from: a */
    public void m15274a(C2839w0 c2839w0, long j) {
        if (c2839w0.m15483d() == C2839w0.b.DECISION) {
            return;
        }
        m15272a(m15270a(c2839w0), j);
    }

    /* renamed from: b */
    public void m15276b() {
        m15271a("Invalid Activity");
    }

    public String toString() {
        return this.f26021a.toString();
    }

    /* renamed from: b */
    public void m15277b(String str) {
        m15271a(AbstractC8323vk.m35202m("Invalid state: ", str));
    }

    /* renamed from: a */
    public void m15275a(C2839w0 c2839w0, boolean z, long j) {
        m15272a(m15270a(c2839w0) + ": " + z, j);
    }

    /* renamed from: a */
    public void m15273a() {
        this.f26021a.setLength(0);
    }

    /* renamed from: a */
    private void m15272a(String str, long j) {
        m15271a(str + " after " + j + "ms");
    }

    /* renamed from: a */
    private void m15271a(String str) {
        StringBuilder sb = this.f26021a;
        sb.append(str);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
    }

    /* renamed from: a */
    private String m15270a(C2839w0 c2839w0) {
        C2839w0.b m15483d = c2839w0.m15483d();
        if (m15483d == C2839w0.b.EVENT) {
            return ((C2866z0) c2839w0).m15825g();
        }
        if (m15483d == C2839w0.b.DECISION) {
            return StringUtils.emptyIfNull(c2839w0.m15480b());
        }
        return StringUtils.emptyIfNull(c2839w0.m15484e());
    }
}
