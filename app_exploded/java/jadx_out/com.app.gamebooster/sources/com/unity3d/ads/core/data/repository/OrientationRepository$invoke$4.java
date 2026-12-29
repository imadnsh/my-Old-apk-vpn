package com.unity3d.ads.core.data.repository;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.C11037g02;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.W31;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.OrientationRepository$invoke$4", m28806f = "OrientationRepository.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activity", "LTi2;", "<anonymous>", "(Ljava/lang/ref/WeakReference;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OrientationRepository$invoke$4 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OrientationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrientationRepository$invoke$4(OrientationRepository orientationRepository, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = orientationRepository;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        OrientationRepository$invoke$4 orientationRepository$invoke$4 = new OrientationRepository$invoke$4(this.this$0, interfaceC8489yF);
        orientationRepository$invoke$4.L$0 = obj;
        return orientationRepository$invoke$4;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        W31 w31;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        WeakReference weakReference = (WeakReference) this.L$0;
        w31 = this.this$0._resumedActivityOrientation;
        Activity activity = (Activity) weakReference.get();
        Integer num = new Integer(activity != null ? activity.getRequestedOrientation() : -1);
        C11037g02 c11037g02 = (C11037g02) w31;
        c11037g02.getClass();
        c11037g02.m29682k(null, num);
        return Ti2.f14964a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WeakReference<Activity> weakReference, InterfaceC8489yF interfaceC8489yF) {
        return ((OrientationRepository$invoke$4) create(weakReference, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
