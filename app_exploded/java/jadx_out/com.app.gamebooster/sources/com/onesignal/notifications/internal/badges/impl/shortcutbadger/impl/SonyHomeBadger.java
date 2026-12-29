package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import com.ironsource.C5126m4;
import java.util.Arrays;
import java.util.List;
import p000.DX1;
import p000.InterfaceC1186Rl;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class SonyHomeBadger implements InterfaceC1186Rl {

    /* renamed from: a */
    public final Uri f38480a = Uri.parse("content://com.sonymobile.home.resourceprovider/badge");

    /* renamed from: b */
    public DX1 f38481b;

    @Override // p000.InterfaceC1186Rl
    /* renamed from: a */
    public final List mo6474a() {
        return Arrays.asList("com.sonyericsson.home", "com.sonymobile.home");
    }

    @Override // p000.InterfaceC1186Rl
    /* renamed from: b */
    public final void mo6475b(Context context, ComponentName componentName, int i) {
        if (context.getPackageManager().resolveContentProvider("com.sonymobile.home.resourceprovider", 0) == null) {
            Intent intent = new Intent("com.sonyericsson.home.action.UPDATE_BADGE");
            intent.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", componentName.getPackageName());
            intent.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", componentName.getClassName());
            intent.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(i));
            intent.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", i > 0);
            context.sendBroadcast(intent);
            return;
        }
        if (i < 0) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("badge_count", Integer.valueOf(i));
        contentValues.put(C5126m4.i.f35952Y, componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        Looper myLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        Uri uri = this.f38480a;
        if (myLooper != mainLooper) {
            context.getApplicationContext().getContentResolver().insert(uri, contentValues);
            return;
        }
        if (this.f38481b == null) {
            this.f38481b = new DX1(this, context.getApplicationContext().getContentResolver());
        }
        this.f38481b.startInsert(0, null, uri, contentValues);
    }
}
