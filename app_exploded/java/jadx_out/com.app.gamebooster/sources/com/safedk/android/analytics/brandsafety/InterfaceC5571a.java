package com.safedk.android.analytics.brandsafety;

import android.graphics.Bitmap;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.InterfaceC5648a;
import java.util.List;

/* renamed from: com.safedk.android.analytics.brandsafety.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5571a extends AppLovinCommunicatorSubscriber, InterfaceC5619f, InterfaceC5648a {
    /* renamed from: a */
    BrandSafetyUtils.AdType mo25666a();

    /* renamed from: a */
    C5573c mo25654a(String str, RedirectDetails redirectDetails, C5627n c5627n, boolean z, boolean z2);

    /* renamed from: a */
    List<CreativeInfo> mo25305a(String str, String str2);

    /* renamed from: a */
    void mo25306a(Bitmap bitmap, C5573c c5573c);

    /* renamed from: a */
    void mo25310a(C5573c c5573c, String str, boolean z);

    /* renamed from: a */
    void mo25314a(String str);

    /* renamed from: a */
    void mo25315a(String str, String str2, String str3);

    /* renamed from: a */
    boolean mo25318a(C5629p c5629p);

    /* renamed from: a */
    boolean mo25319a(String str, C5639z c5639z);

    /* renamed from: a */
    boolean mo25320a(String str, String str2, String str3, boolean z, String str4);

    /* renamed from: a */
    boolean mo25321a(String str, String str2, boolean z, String str3);

    /* renamed from: b */
    List<CreativeInfo> mo25322b(String str);

    /* renamed from: b */
    List<CreativeInfo> mo25323b(String str, String str2);

    /* renamed from: b */
    void mo25324b();

    /* renamed from: b */
    boolean mo25327b(String str, String str2, String str3);

    /* renamed from: c */
    C5573c mo25328c(String str);

    /* renamed from: c */
    void mo25329c();

    /* renamed from: c */
    void mo25596c(String str, String str2, String str3);

    /* renamed from: d */
    C5573c mo25331d(String str);

    /* renamed from: e */
    void mo25332e(String str);

    /* renamed from: f */
    boolean mo25333f(String str);
}
