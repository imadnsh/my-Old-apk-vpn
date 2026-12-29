package com.ironsource.mediationsdk.demandOnly;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.mediationsdk.demandOnly.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5159p {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.p$a */
    public static class a implements InterfaceC5159p {

        /* renamed from: a */
        private final String f36358a;

        public a(String str) {
            AbstractC10379bz0.m10865q(str, "plumbus");
            this.f36358a = str;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5159p
        public String value() {
            return this.f36358a;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.p$b */
    public static final class b extends a {
        public b() {
            super("");
        }
    }

    String value();
}
