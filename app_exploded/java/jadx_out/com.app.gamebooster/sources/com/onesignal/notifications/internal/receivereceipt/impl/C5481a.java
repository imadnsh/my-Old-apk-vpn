package com.onesignal.notifications.internal.receivereceipt.impl;

import com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager;
import p000.AbstractC0017AF;
import p000.InterfaceC8489yF;

/* renamed from: com.onesignal.notifications.internal.receivereceipt.impl.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5481a extends AbstractC0017AF {

    /* renamed from: f */
    public ReceiveReceiptWorkManager.ReceiveReceiptWorker f38493f;

    /* renamed from: g */
    public /* synthetic */ Object f38494g;

    /* renamed from: h */
    public final /* synthetic */ ReceiveReceiptWorkManager.ReceiveReceiptWorker f38495h;

    /* renamed from: i */
    public int f38496i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5481a(ReceiveReceiptWorkManager.ReceiveReceiptWorker receiveReceiptWorker, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f38495h = receiveReceiptWorker;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f38494g = obj;
        this.f38496i |= Integer.MIN_VALUE;
        return this.f38495h.doWork(this);
    }
}
