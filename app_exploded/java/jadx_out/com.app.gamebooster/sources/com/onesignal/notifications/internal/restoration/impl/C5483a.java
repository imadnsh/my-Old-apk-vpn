package com.onesignal.notifications.internal.restoration.impl;

import android.content.Context;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import p000.AbstractC0017AF;
import p000.InterfaceC8489yF;

/* renamed from: com.onesignal.notifications.internal.restoration.impl.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5483a extends AbstractC0017AF {

    /* renamed from: f */
    public Context f38500f;

    /* renamed from: g */
    public /* synthetic */ Object f38501g;

    /* renamed from: h */
    public final /* synthetic */ NotificationRestoreWorkManager.NotificationRestoreWorker f38502h;

    /* renamed from: i */
    public int f38503i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5483a(NotificationRestoreWorkManager.NotificationRestoreWorker notificationRestoreWorker, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f38502h = notificationRestoreWorker;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f38501g = obj;
        this.f38503i |= Integer.MIN_VALUE;
        return this.f38502h.doWork(this);
    }
}
