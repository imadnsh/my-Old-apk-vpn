package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.C5216o9;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5151h;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.mediationsdk.demandOnly.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5160q {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.q$a */
    public static final class a {

        /* renamed from: a */
        private final String f36359a;

        public a(String str) {
            AbstractC10379bz0.m10865q(str, C5216o9.f36907f);
            this.f36359a = str;
        }

        /* renamed from: a */
        public final IronSourceError m22702a(InterfaceC5151h interfaceC5151h) {
            AbstractC10379bz0.m10865q(interfaceC5151h, "loadParams");
            InterfaceC5151h.b bVar = (InterfaceC5151h.b) interfaceC5151h;
            if (bVar.m22647f() == null) {
                return new IronSourceError(1060, AbstractC0804Lz.m4593j(this.f36359a, " was initialized and loaded without Activity"));
            }
            if (bVar.m22648g() == null) {
                return new IronSourceError(510, "Missing banner layout");
            }
            if (bVar.m22648g().isDestroyed()) {
                return new IronSourceError(510, "Banner layout is destroyed");
            }
            ISBannerSize size = bVar.m22648g().getSize();
            if (size == null) {
                return new IronSourceError(510, "Missing banner size");
            }
            if (C5166j.f36417f == size.getDescription() && (size.getHeight() <= 0 || size.getWidth() <= 0)) {
                return new IronSourceError(510, "Unsupported banner size. Height and width must be bigger than 0");
            }
            if (bVar.mo22645e() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String mo22643b = bVar.mo22643b();
            if ((mo22643b == null || mo22643b.length() == 0) && bVar.mo22644c()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.q$b */
    public static final class b {

        /* renamed from: a */
        private final String f36360a;

        public b(String str) {
            AbstractC10379bz0.m10865q(str, C5216o9.f36907f);
            this.f36360a = str;
        }

        /* renamed from: a */
        public final IronSourceError m22703a(InterfaceC5151h.d dVar) {
            AbstractC10379bz0.m10865q(dVar, "loadParams");
            if (dVar.mo22068d() == null) {
                return new IronSourceError(1060, AbstractC0804Lz.m4593j(this.f36360a, " was initialized and loaded without Activity"));
            }
            if (dVar.mo22645e() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String mo22643b = dVar.mo22643b();
            if ((mo22643b == null || mo22643b.length() == 0) && dVar.mo22644c()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    /* renamed from: a */
    IronSourceError mo22646a();
}
