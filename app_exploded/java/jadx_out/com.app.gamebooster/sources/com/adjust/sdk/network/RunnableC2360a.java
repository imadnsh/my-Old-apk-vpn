package com.adjust.sdk.network;

import com.adjust.sdk.ActivityPackage;
import com.adjust.sdk.network.IActivityPackageSender;
import java.util.Map;

/* renamed from: com.adjust.sdk.network.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC2360a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ IActivityPackageSender.ResponseDataCallbackSubscriber f22947a;

    /* renamed from: b */
    public final /* synthetic */ ActivityPackage f22948b;

    /* renamed from: c */
    public final /* synthetic */ Map f22949c;

    /* renamed from: d */
    public final /* synthetic */ ActivityPackageSender f22950d;

    public RunnableC2360a(ActivityPackageSender activityPackageSender, IActivityPackageSender.ResponseDataCallbackSubscriber responseDataCallbackSubscriber, ActivityPackage activityPackage, Map map) {
        this.f22950d = activityPackageSender;
        this.f22947a = responseDataCallbackSubscriber;
        this.f22948b = activityPackage;
        this.f22949c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22947a.onResponseDataCallback(this.f22950d.sendActivityPackageSync(this.f22948b, this.f22949c));
    }
}
