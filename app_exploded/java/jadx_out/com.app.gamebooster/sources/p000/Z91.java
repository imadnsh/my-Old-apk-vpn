package p000;

import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.facebook.react.modules.dialog.DialogModule;
import com.ironsource.C5126m4;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.notifications.receivers.NotificationDismissReceiver;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z91 implements InterfaceC8680An0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f19062a;

    /* renamed from: b */
    public final InterfaceC14095yn0 f19063b;

    /* renamed from: Z91$a */
    public static final class C1667a {

        /* renamed from: a */
        public V91 f19064a;

        /* renamed from: b */
        public boolean f19065b;

        /* renamed from: c */
        public String f19066c;
    }

    public Z91(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC14095yn0 interfaceC14095yn0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC14095yn0, "_notificationChannelManager");
        this.f19062a = interfaceC9864Wl0;
        this.f19063b = interfaceC14095yn0;
    }

    /* renamed from: a */
    public final void m8830a(JSONObject jSONObject, C9348Mx0 c9348Mx0, V91 v91, int i, String str) {
        int i2;
        AbstractC10379bz0.m10865q(jSONObject, "fcmJson");
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM));
            if (jSONObject2.has("a")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("a");
                if (jSONObject3.has("actionButtons")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("actionButtons");
                    int length = jSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i3);
                        JSONObject jSONObject4 = new JSONObject(jSONObject.toString());
                        Intent m4862a = c9348Mx0.m4862a(i);
                        m4862a.setAction("" + i3);
                        m4862a.putExtra("action_button", true);
                        jSONObject4.put("actionId", optJSONObject.optString("id"));
                        m4862a.putExtra("onesignalData", jSONObject4.toString());
                        if (str != null) {
                            m4862a.putExtra("summary", str);
                        } else if (jSONObject.has("grp")) {
                            m4862a.putExtra("grp", jSONObject.optString("grp"));
                        }
                        PendingIntent activity = PendingIntent.getActivity(c9348Mx0.f9762a, i, m4862a, 201326592);
                        if (optJSONObject.has(C5126m4.i.f35933K0)) {
                            try {
                                i2 = m8842m(optJSONObject.optString(C5126m4.i.f35933K0));
                            } catch (Throwable th) {
                                th = th;
                                th.printStackTrace();
                                return;
                            }
                        } else {
                            i2 = 0;
                        }
                        AbstractC10379bz0.m10862n(v91);
                        v91.f16083b.add(new P91(i2, optJSONObject.optString("text"), activity));
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: b */
    public final void m8831b(C1667a c1667a, Notification notification) {
        AbstractC10379bz0.m10865q(notification, "notification");
        AbstractC10379bz0.m10862n(c1667a);
        if (c1667a.f19065b) {
            try {
                Object newInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Field declaredField = newInstance.getClass().getDeclaredField("customizedIcon");
                declaredField.setAccessible(true);
                declaredField.set(newInstance, Boolean.TRUE);
                Field field = notification.getClass().getField("extraNotification");
                field.setAccessible(true);
                field.set(notification, newInstance);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public final BigInteger m8832c(JSONObject jSONObject) {
        InterfaceC9864Wl0 interfaceC9864Wl0 = this.f19062a;
        try {
            if (jSONObject.has("bgac")) {
                return new BigInteger(jSONObject.optString("bgac", null), 16);
            }
        } catch (Throwable unused) {
        }
        try {
            AndroidUtils androidUtils = AndroidUtils.f38450a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context);
            androidUtils.getClass();
            String m24982d = AndroidUtils.m24982d(context, "onesignal_notification_accent_color", null);
            if (m24982d != null) {
                return new BigInteger(m24982d, 16);
            }
        } catch (Throwable unused2) {
        }
        try {
            AndroidUtils androidUtils2 = AndroidUtils.f38450a;
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).f38468e;
            AbstractC10379bz0.m10862n(context2);
            androidUtils2.getClass();
            Bundle m24981c = AndroidUtils.m24981c(context2);
            String string = m24981c != null ? m24981c.getString("com.onesignal.NotificationAccentColor.DEFAULT") : null;
            if (string != null) {
                return new BigInteger(string, 16);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0201  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.Z91.C1667a m8833d(p000.C10632da1 r15) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Z91.m8833d(da1):Z91$a");
    }

    /* renamed from: e */
    public final Bitmap m8834e(String str) {
        if (str == null) {
            return null;
        }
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
        if (!E12.m1735v0(obj, AbstractC5606d.f39679v, false) && !E12.m1735v0(obj, AbstractC5606d.f39678u, false)) {
            return m8835f(str);
        }
        try {
            return BitmapFactory.decodeStream(new URL(obj).openConnection().getInputStream());
        } catch (Throwable th) {
            PS0.m5640g("Could not download image!", th);
            return null;
        }
    }

    /* renamed from: f */
    public final Bitmap m8835f(String str) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeStream(m8837h().getAssets().open(str));
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", BrandSafetyUtils.f38767a, ".gif", ".bmp")) {
                try {
                    bitmap = BitmapFactory.decodeStream(m8837h().getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    return bitmap;
                }
            }
            int m8842m = m8842m(str);
            if (m8842m != 0) {
                return BitmapFactory.decodeResource(m8836g(), m8842m);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* renamed from: g */
    public final Resources m8836g() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f19062a).f38468e;
        AbstractC10379bz0.m10862n(context);
        return context.getResources();
    }

    /* renamed from: h */
    public final Context m8837h() {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f19062a).f38468e;
        AbstractC10379bz0.m10862n(context);
        return context;
    }

    /* renamed from: i */
    public final int m8838i() {
        int m8839j = m8839j("ic_stat_onesignal_default");
        if (m8839j != 0) {
            return m8839j;
        }
        int m8839j2 = m8839j("corona_statusbar_icon_default");
        if (m8839j2 != 0) {
            return m8839j2;
        }
        int m8839j3 = m8839j("ic_os_notification_fallback_white_24dp");
        return m8839j3 != 0 ? m8839j3 : R.drawable.ic_popup_reminder;
    }

    /* renamed from: j */
    public final int m8839j(String str) {
        Resources m8836g = m8836g();
        AbstractC10379bz0.m10862n(m8836g);
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f19062a).f38468e;
        AbstractC10379bz0.m10862n(context);
        return m8836g.getIdentifier(str, "drawable", context.getPackageName());
    }

    /* renamed from: k */
    public final Intent m8840k(int i) {
        Intent putExtra = new Intent(m8837h(), (Class<?>) NotificationDismissReceiver.class).putExtra("androidNotificationId", i).putExtra(DialogModule.ACTION_DISMISSED, true);
        AbstractC10379bz0.m10864p(putExtra, "putExtra(...)");
        return putExtra;
    }

    /* renamed from: l */
    public final PendingIntent m8841l(int i, Intent intent) {
        PendingIntent broadcast = PendingIntent.getBroadcast(m8837h(), i, intent, 201326592);
        AbstractC10379bz0.m10864p(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    /* renamed from: m */
    public final int m8842m(String str) {
        if (str != null) {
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
                int m8839j = m8839j(obj);
                if (m8839j != 0) {
                    return m8839j;
                }
                try {
                    return R.drawable.class.getField(str).getInt(null);
                } catch (Throwable unused) {
                }
            }
        }
        return 0;
    }

    /* renamed from: n */
    public final CharSequence m8843n(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "fcmJson");
        String optString = jSONObject.optString(C5126m4.i.f35925G0, null);
        if (optString != null) {
            return optString;
        }
        CharSequence applicationLabel = m8837h().getPackageManager().getApplicationLabel(m8837h().getApplicationInfo());
        AbstractC10379bz0.m10864p(applicationLabel, "getApplicationLabel(...)");
        return applicationLabel;
    }

    /* renamed from: o */
    public final Bitmap m8844o(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            Resources m8836g = m8836g();
            AbstractC10379bz0.m10862n(m8836g);
            int dimension = (int) m8836g.getDimension(R.dimen.notification_large_icon_height);
            Resources m8836g2 = m8836g();
            AbstractC10379bz0.m10862n(m8836g2);
            int dimension2 = (int) m8836g2.getDimension(R.dimen.notification_large_icon_width);
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            if (width <= dimension2 && height <= dimension) {
                return bitmap;
            }
            if (height > width) {
                dimension2 = (int) (dimension * (width / height));
            } else if (width > height) {
                dimension = (int) (dimension2 * (height / width));
            }
            return Bitmap.createScaledBitmap(bitmap, dimension2, dimension, true);
        } catch (Throwable unused) {
            return bitmap;
        }
    }
}
