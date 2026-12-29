package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.InterfaceC3328C5;
import com.ironsource.InterfaceC4938cc;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.mediationsdk.demandOnly.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5158o extends InterfaceC3328C5<String> {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.o$a */
    public static final class a implements InterfaceC5158o {

        /* renamed from: a */
        private final String f36357a;

        public a(String str) {
            AbstractC10379bz0.m10865q(str, "rowAdm");
            this.f36357a = str;
        }

        @Override // com.ironsource.InterfaceC3328C5
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo17893a() {
            return this.f36357a;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5158o
        /* renamed from: a */
        public <T> T mo22700a(InterfaceC4938cc<String, T> interfaceC4938cc) {
            AbstractC10379bz0.m10865q(interfaceC4938cc, "mapper");
            return interfaceC4938cc.mo17801a(this.f36357a);
        }
    }

    /* renamed from: a */
    <T> T mo22700a(InterfaceC4938cc<String, T> interfaceC4938cc);
}
