package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.s4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2751s4 {

    /* renamed from: a */
    private final Activity f25470a;

    /* renamed from: b */
    private final int f25471b;

    /* renamed from: c */
    private final int f25472c;

    /* renamed from: d */
    private final boolean f25473d;

    /* renamed from: e */
    private final boolean f25474e;

    public C2751s4(Activity activity) {
        this.f25470a = activity;
        int m15217d = AbstractC2817t7.m15217d(activity);
        this.f25472c = m15217d;
        boolean isTablet = AppLovinSdkUtils.isTablet(activity);
        this.f25473d = isTablet;
        this.f25471b = m14107a(m15217d, isTablet);
        this.f25474e = isTablet && 2 == m14108a(activity);
    }

    /* renamed from: a */
    public void m14111a(AbstractC2770b abstractC2770b) {
        int i;
        if (!abstractC2770b.m14407y0() || (i = this.f25471b) == -1) {
            m14110a(abstractC2770b.m14346Z());
        } else {
            m14109a(i);
        }
    }

    /* renamed from: a */
    private int m14107a(int i, boolean z) {
        if (z && this.f25474e) {
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 9;
            }
            if (i == 2) {
                return 8;
            }
            return i == 3 ? 1 : -1;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 9;
        }
        return i == 3 ? 8 : -1;
    }

    /* renamed from: a */
    private void m14110a(AbstractC2770b.c cVar) {
        if (cVar == AbstractC2770b.c.ACTIVITY_PORTRAIT) {
            if (this.f25473d && this.f25474e) {
                int i = this.f25472c;
                if (i != 1 && i != 3) {
                    m14109a(1);
                    return;
                } else if (i == 1) {
                    m14109a(9);
                    return;
                } else {
                    m14109a(1);
                    return;
                }
            }
            int i2 = this.f25472c;
            if (i2 != 0 && i2 != 2) {
                m14109a(1);
                return;
            } else {
                m14109a(i2 != 0 ? 9 : 1);
                return;
            }
        }
        if (cVar == AbstractC2770b.c.ACTIVITY_LANDSCAPE) {
            if (this.f25473d && this.f25474e) {
                int i3 = this.f25472c;
                if (i3 != 0 && i3 != 2) {
                    m14109a(0);
                    return;
                } else {
                    m14109a(i3 != 2 ? 0 : 8);
                    return;
                }
            }
            int i4 = this.f25472c;
            if (i4 != 1 && i4 != 3) {
                m14109a(0);
            } else {
                m14109a(i4 == 1 ? 0 : 8);
            }
        }
    }

    /* renamed from: a */
    private static int m14108a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = AbstractC2817t7.m15226f(context).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    /* renamed from: a */
    private void m14109a(int i) {
        try {
            this.f25470a.setRequestedOrientation(i);
        } catch (Throwable unused) {
        }
    }
}
