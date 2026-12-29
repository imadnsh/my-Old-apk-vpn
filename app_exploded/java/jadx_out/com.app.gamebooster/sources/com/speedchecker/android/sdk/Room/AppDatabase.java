package com.speedchecker.android.sdk.Room;

import android.content.Context;
import android.content.Intent;
import androidx.room.MultiInstanceInvalidationService;
import p000.AbstractC13372uJ1;
import p000.C11197gz2;
import p000.C13046sJ1;
import p000.QF0;
import p000.Xx2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AppDatabase extends AbstractC13372uJ1 {

    /* renamed from: a */
    public static volatile AppDatabase f41270a;

    /* renamed from: d */
    public static AppDatabase m27046d(Context context) {
        if (f41270a == null) {
            synchronized (AppDatabase.class) {
                try {
                    if (f41270a == null) {
                        C13046sJ1 m5991w = QF0.m5991w(context, AppDatabase.class, "SpeedCheckerSDK_DB");
                        m5991w.f56893m = false;
                        m5991w.f56894n = true;
                        m5991w.f56892l = m5991w.f56883c != null ? new Intent(m5991w.f56881a, (Class<?>) MultiInstanceInvalidationService.class) : null;
                        m5991w.f56890j = true;
                        f41270a = (AppDatabase) m5991w.m34217b();
                    }
                } finally {
                }
            }
        }
        return f41270a;
    }

    /* renamed from: c */
    public abstract Xx2 mo27047c();

    /* renamed from: e */
    public abstract C11197gz2 mo27048e();
}
