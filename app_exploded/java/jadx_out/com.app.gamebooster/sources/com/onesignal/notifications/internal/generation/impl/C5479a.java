package com.onesignal.notifications.internal.generation.impl;

import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import p000.AbstractC0017AF;
import p000.InterfaceC8489yF;

/* renamed from: com.onesignal.notifications.internal.generation.impl.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5479a extends AbstractC0017AF {

    /* renamed from: f */
    public Object f38486f;

    /* renamed from: g */
    public /* synthetic */ Object f38487g;

    /* renamed from: h */
    public final /* synthetic */ NotificationGenerationWorkManager.NotificationGenerationWorker f38488h;

    /* renamed from: i */
    public int f38489i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5479a(NotificationGenerationWorkManager.NotificationGenerationWorker notificationGenerationWorker, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f38488h = notificationGenerationWorker;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f38487g = obj;
        this.f38489i |= Integer.MIN_VALUE;
        return this.f38488h.doWork(this);
    }
}
