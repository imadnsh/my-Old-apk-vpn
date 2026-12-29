package com.ironsource.sdk.controller;

import android.content.Context;
import android.content.Intent;
import com.ironsource.InterfaceC5004g;
import com.ironsource.InterfaceC5023h;
import com.unity3d.ironsourceads.internal.services.InlineStoreActivity;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.sdk.controller.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5317k {

    /* renamed from: com.ironsource.sdk.controller.k$a */
    public static final class a implements InterfaceC5004g {
        @Override // com.ironsource.InterfaceC5004g
        /* renamed from: a */
        public Intent mo21755a() {
            return new Intent("android.intent.action.VIEW");
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$b */
    public static final class b implements InterfaceC5023h {
        @Override // com.ironsource.InterfaceC5023h
        /* renamed from: a */
        public Intent mo21850a(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            return new Intent(context, (Class<?>) InlineStoreActivity.class);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$c */
    public static final class c implements InterfaceC5023h {
        @Override // com.ironsource.InterfaceC5023h
        /* renamed from: a */
        public Intent mo21850a(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            return new Intent(context, (Class<?>) OpenUrlActivity.class);
        }
    }
}
