package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import p000.C12214nC2;
import p000.InterfaceC13112sl0;
import p000.RB2;

@Keep
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HsdpDeepLinkServiceFactory {
    private static final String HPOA_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hpoa.service.HpoaService";
    private static final String HPOA_SERVICE_CLASS_NAME_FOR_TESTING = "com.google.android.play.core.hsdp.testapp.FakeHpoaService";
    private static final String HSDP_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hsdp.service.HsdpService";

    private HsdpDeepLinkServiceFactory() {
    }

    @Keep
    public static InterfaceC13112sl0 create(Activity activity) {
        return create(activity, false);
    }

    private static Intent createHpoaServiceIntent(Context context, boolean z) {
        return z ? new Intent().setClassName(context.getPackageName(), HPOA_SERVICE_CLASS_NAME_FOR_TESTING) : new Intent().setClassName("com.android.vending", HPOA_SERVICE_CLASS_NAME);
    }

    public static Intent createHsdpServiceIntent() {
        return new Intent().setClassName("com.android.vending", HSDP_SERVICE_CLASS_NAME);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r0 != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static p000.InterfaceC13112sl0 createInternal(android.content.Context r11, boolean r12, boolean r13) {
        /*
            if (r13 != 0) goto Lf
            boolean r0 = r11 instanceof android.app.Activity
            if (r0 == 0) goto L7
            goto Lf
        L7:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Context must be an Activity when using activity-based HSDP."
            r11.<init>(r12)
            throw r11
        Lf:
            if (r12 == 0) goto L1e
            boolean r0 = r11 instanceof android.app.Activity
            if (r0 == 0) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Context must be an Activity when enabling loading panel."
            r11.<init>(r12)
            throw r11
        L1e:
            boolean r0 = android.app.ActivityManager.isRunningInTestHarness()
            r1 = 1
            if (r0 != 0) goto L32
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            r3 = 0
            if (r0 < r2) goto L34
            boolean r0 = p000.AbstractC14080yi0.m36189p()
            if (r0 == 0) goto L34
        L32:
            r8 = r1
            goto L35
        L34:
            r8 = r3
        L35:
            GL1 r4 = new GL1
            xJ1 r0 = new xJ1
            r0.<init>(r11, r8)
            com.google.android.gms.internal.playcore_hsdp.zzg r6 = com.google.android.gms.internal.playcore_hsdp.zzj.zza(r0)
            B9 r0 = new B9
            r1 = 4
            r0.<init>(r11, r1)
            com.google.android.gms.internal.playcore_hsdp.zzg r7 = com.google.android.gms.internal.playcore_hsdp.zzj.zza(r0)
            r5 = r11
            r10 = r12
            r9 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory.createInternal(android.content.Context, boolean, boolean):sl0");
    }

    public static /* synthetic */ RB2 lambda$createInternal$0(Context context, boolean z) {
        return new C12214nC2((Activity) context, createHpoaServiceIntent(context, z));
    }

    @Keep
    public static InterfaceC13112sl0 create(Activity activity, boolean z) {
        return create(activity, z, false);
    }

    @Keep
    public static InterfaceC13112sl0 create(Activity activity, boolean z, boolean z2) {
        return createInternal(activity, z, z2);
    }

    @Keep
    public static InterfaceC13112sl0 create(Context context) {
        return createInternal(context, false, true);
    }
}
