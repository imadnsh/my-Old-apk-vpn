package p000;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.widget.RemoteViews;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import java.net.URL;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: ba1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10305ba1 implements InterfaceC8734Bn0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f21863a;

    /* renamed from: b */
    public final InterfaceC9058Hn0 f21864b;

    /* renamed from: c */
    public final InterfaceC11654jp0 f21865c;

    /* renamed from: d */
    public final InterfaceC8680An0 f21866d;

    public C10305ba1(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC9058Hn0 interfaceC9058Hn0, InterfaceC11654jp0 interfaceC11654jp0, InterfaceC8680An0 interfaceC8680An0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC9058Hn0, "_notificationLimitManager");
        AbstractC10379bz0.m10865q(interfaceC11654jp0, "_summaryNotificationDisplayer");
        AbstractC10379bz0.m10865q(interfaceC8680An0, "_notificationDisplayBuilder");
        this.f21863a = interfaceC9864Wl0;
        this.f21864b = interfaceC9058Hn0;
        this.f21865c = interfaceC11654jp0;
        this.f21866d = interfaceC8680An0;
    }

    /* renamed from: a */
    public final void m10664a(JSONObject jSONObject, V91 v91) {
        Bitmap bitmap;
        JSONObject jSONObject2;
        String str;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            PS0.m5639f("Cannot use background images in notifications for device on version: " + i);
            return;
        }
        String optString = jSONObject.optString("bg_img", null);
        if (optString != null) {
            JSONObject jSONObject3 = new JSONObject(optString);
            String optString2 = jSONObject3.optString(C5626m.f40484t, null);
            if (optString2 != null) {
                int length = optString2.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = AbstractC10379bz0.m10869u(optString2.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String obj = optString2.subSequence(i2, length + 1).toString();
                if (E12.m1735v0(obj, AbstractC5606d.f39679v, false) || E12.m1735v0(obj, AbstractC5606d.f39678u, false)) {
                    try {
                        bitmap = BitmapFactory.decodeStream(new URL(obj).openConnection().getInputStream());
                    } catch (Throwable th) {
                        PS0.m5640g("Could not download image!", th);
                    }
                } else {
                    bitmap = m10665b(optString2);
                }
                jSONObject2 = jSONObject3;
            }
            bitmap = null;
            jSONObject2 = jSONObject3;
        } else {
            bitmap = null;
            jSONObject2 = null;
        }
        if (bitmap == null) {
            bitmap = m10665b("onesignal_bgimage_default_image");
        }
        if (bitmap != null) {
            RemoteViews remoteViews = new RemoteViews(m10667d().getPackageName(), 2131559151);
            remoteViews.setTextViewText(2131362426, ((Z91) this.f21866d).m8843n(jSONObject));
            remoteViews.setTextViewText(2131362425, jSONObject.optString("alert"));
            m10669f(remoteViews, jSONObject2, 2131362426, "tc", "onesignal_bgimage_notif_title_color");
            m10669f(remoteViews, jSONObject2, 2131362425, "bc", "onesignal_bgimage_notif_body_color");
            if (jSONObject2 == null || !jSONObject2.has("img_align")) {
                Resources m10666c = m10666c();
                AbstractC10379bz0.m10862n(m10666c);
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f21863a).f38468e;
                AbstractC10379bz0.m10862n(context);
                int identifier = m10666c.getIdentifier("onesignal_bgimage_notif_image_align", "string", context.getPackageName());
                if (identifier != 0) {
                    Resources m10666c2 = m10666c();
                    AbstractC10379bz0.m10862n(m10666c2);
                    str = m10666c2.getString(identifier);
                } else {
                    str = null;
                }
            } else {
                str = jSONObject2.getString("img_align");
            }
            if ("right".equals(str)) {
                remoteViews.setViewPadding(2131362423, -5000, 0, 0, 0);
                remoteViews.setImageViewBitmap(2131362424, bitmap);
                remoteViews.setViewVisibility(2131362424, 0);
                remoteViews.setViewVisibility(2131362422, 8);
            } else {
                remoteViews.setImageViewBitmap(2131362422, bitmap);
            }
            AbstractC10379bz0.m10862n(v91);
            v91.f16104w.contentView = remoteViews;
            v91.m7590f(null);
        }
    }

    /* renamed from: b */
    public final Bitmap m10665b(String str) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(m10667d().getAssets().open(str));
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", BrandSafetyUtils.f38767a, ".gif", ".bmp")) {
                try {
                    bitmap = BitmapFactory.decodeStream(m10667d().getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    return bitmap;
                }
            }
            int m10668e = m10668e(str);
            if (m10668e != 0) {
                return BitmapFactory.decodeResource(m10666c(), m10668e);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* renamed from: c */
    public final Resources m10666c() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f21863a).f38468e;
        AbstractC10379bz0.m10862n(context);
        return context.getResources();
    }

    /* renamed from: d */
    public final Context m10667d() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f21863a).f38468e;
        AbstractC10379bz0.m10862n(context);
        return context;
    }

    /* renamed from: e */
    public final int m10668e(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = AbstractC10379bz0.m10869u(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String obj = str.subSequence(i, length + 1).toString();
        AndroidUtils.f38450a.getClass();
        if (AndroidUtils.m24985g(obj)) {
            Resources m10666c = m10666c();
            AbstractC10379bz0.m10862n(m10666c);
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f21863a).f38468e;
            AbstractC10379bz0.m10862n(context);
            int identifier = m10666c.getIdentifier(obj, "drawable", context.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            try {
                return R.drawable.class.getField(str).getInt(null);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10669f(android.widget.RemoteViews r2, org.json.JSONObject r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r1 = this;
            if (r3 == 0) goto L1c
            boolean r0 = r3.has(r5)     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L1c
            java.math.BigInteger r0 = new java.math.BigInteger     // Catch: java.lang.Throwable -> L1c
            java.lang.String r3 = r3.optString(r5)     // Catch: java.lang.Throwable -> L1c
            r5 = 16
            r0.<init>(r3, r5)     // Catch: java.lang.Throwable -> L1c
            int r3 = r0.intValue()     // Catch: java.lang.Throwable -> L1c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1c
            goto L1d
        L1c:
            r3 = 0
        L1d:
            if (r3 == 0) goto L27
            int r3 = r3.intValue()
            r2.setTextColor(r4, r3)
            goto L4e
        L27:
            android.content.res.Resources r3 = r1.m10666c()
            p000.AbstractC10379bz0.m10862n(r3)
            Wl0 r5 = r1.f21863a
            com.onesignal.core.internal.application.impl.a r5 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r5
            android.content.Context r5 = r5.f38468e
            p000.AbstractC10379bz0.m10862n(r5)
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r0 = "color"
            int r3 = r3.getIdentifier(r6, r0, r5)
            if (r3 == 0) goto L4e
            android.content.Context r5 = r1.m10667d()
            int r3 = r5.getColor(r3)
            r2.setTextColor(r4, r3)
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10305ba1.m10669f(android.widget.RemoteViews, org.json.JSONObject, int, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m10670g(p000.C10632da1 r24, p000.AbstractC0017AF r25) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10305ba1.m10670g(da1, AF):java.lang.Object");
    }
}
