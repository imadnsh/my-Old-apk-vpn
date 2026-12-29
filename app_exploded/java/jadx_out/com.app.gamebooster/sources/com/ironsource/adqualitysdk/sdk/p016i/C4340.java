package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐴ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4340 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ AbstractRunnableC4637 f32547;

    /* renamed from: ﾇ */
    public final /* synthetic */ AtomicBoolean f32548;

    public C4340(AtomicBoolean atomicBoolean, AbstractRunnableC4637 abstractRunnableC4637) {
        this.f32548 = atomicBoolean;
        this.f32547 = abstractRunnableC4637;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (this.f32548.compareAndSet(false, true)) {
            this.f32547.run();
        }
    }
}
