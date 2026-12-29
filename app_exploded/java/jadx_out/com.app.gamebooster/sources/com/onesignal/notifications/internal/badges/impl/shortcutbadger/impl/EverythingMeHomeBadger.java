package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.ironsource.C5126m4;
import java.util.Arrays;
import java.util.List;
import p000.InterfaceC1186Rl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class EverythingMeHomeBadger implements InterfaceC1186Rl {
    @Override // p000.InterfaceC1186Rl
    /* renamed from: a */
    public final List mo6474a() {
        return Arrays.asList("me.everything.launcher");
    }

    @Override // p000.InterfaceC1186Rl
    /* renamed from: b */
    public final void mo6475b(Context context, ComponentName componentName, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(C5126m4.i.f35952Y, componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        context.getContentResolver().insert(Uri.parse("content://me.everything.badger/apps"), contentValues);
    }
}
