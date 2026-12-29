package io.sentry.transport;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* renamed from: io.sentry.transport.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7373l extends Authenticator {

    /* renamed from: a */
    public final String f49373a;

    /* renamed from: b */
    public final String f49374b;

    /* renamed from: c */
    public final String f49375c;

    public C7373l(String str, String str2, String str3) {
        this.f49373a = str;
        this.f49374b = str2;
        this.f49375c = str3;
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() != Authenticator.RequestorType.PROXY || !this.f49375c.equals(getRequestingHost())) {
            return null;
        }
        return new PasswordAuthentication(this.f49373a, this.f49374b.toCharArray());
    }
}
