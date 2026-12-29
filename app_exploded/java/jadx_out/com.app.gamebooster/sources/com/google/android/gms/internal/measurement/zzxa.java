package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.Random;
import p000.AbstractC10379bz0;
import p000.InterfaceC0048Ai;
import p000.InterfaceC0245Di;
import p000.YE1;

@SuppressLint({"TikTok.UnpropagatedTraceOnStartActivity"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzxa {
    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    public static final Runnable zza(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        return new zzwz(new YE1(), zzvy.zzb(false), runnable);
    }

    public static final InterfaceC0048Ai zzb(InterfaceC0048Ai interfaceC0048Ai) {
        AbstractC10379bz0.m10865q(interfaceC0048Ai, "asyncCallable");
        return new zzwx(zzvy.zzb(false), interfaceC0048Ai);
    }

    public static final InterfaceC0245Di zzc(InterfaceC0245Di interfaceC0245Di) {
        AbstractC10379bz0.m10865q(interfaceC0245Di, "asyncFunction");
        return new zzwy(zzvy.zzb(false), interfaceC0245Di);
    }
}
