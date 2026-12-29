package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.U4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3650U4 implements InterfaceC5096kf<String> {

    /* renamed from: a */
    private final String f29970a;

    /* renamed from: b */
    private final String f29971b;

    public C3650U4(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "encryptedResponse");
        AbstractC10379bz0.m10865q(str2, "descriptionKey");
        this.f29970a = str;
        this.f29971b = str2;
    }

    @Override // com.ironsource.InterfaceC5096kf
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo18708a() {
        String m21304b = C4936ca.m21304b(this.f29971b, this.f29970a);
        if (m21304b == null || m21304b.length() == 0) {
            throw new IllegalArgumentException("Decryption failed");
        }
        return m21304b;
    }
}
