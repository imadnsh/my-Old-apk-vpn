package p000;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.app.gamebooster.turbomodule.androidoverlay.NativeAndroidOverlayModule;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.ironsource.C3478Kb;
import com.ironsource.C3499Le;
import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.react.expo.C7326a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class SB0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f13733a;

    public /* synthetic */ SB0(int i) {
        this.f13733a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CharSequence m18861a;
        CharSequence m18965d;
        Ti2 requestOverlayPermission$lambda$0;
        Ti2 startOverlay$lambda$4;
        int i = this.f13733a;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                C8070rx c8070rx = (C8070rx) obj;
                AbstractC10379bz0.m10865q(c8070rx, "$this$buildSerialDescriptor");
                C8070rx.m34027a(c8070rx, "JsonPrimitive", new UB0(new C12125mj0(18)));
                C8070rx.m34027a(c8070rx, "JsonNull", new UB0(new C12125mj0(19)));
                C8070rx.m34027a(c8070rx, "JsonLiteral", new UB0(new C12125mj0(20)));
                C8070rx.m34027a(c8070rx, "JsonObject", new UB0(new C12125mj0(21)));
                C8070rx.m34027a(c8070rx, "JsonArray", new UB0(new C12125mj0(22)));
                return ti2;
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC10379bz0.m10865q(entry, "<destruct>");
                String str = (String) entry.getKey();
                OB0 ob0 = (OB0) entry.getValue();
                StringBuilder sb = new StringBuilder();
                AbstractC13162t12.m34546a(sb, str);
                sb.append(':');
                sb.append(ob0);
                String sb2 = sb.toString();
                AbstractC10379bz0.m10864p(sb2, "toString(...)");
                return sb2;
            case 2:
                m18861a = C3478Kb.m18861a((Map.Entry) obj);
                return m18861a;
            case 3:
                List list = (List) obj;
                return new HK0(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 4:
                ((Integer) obj).getClass();
                C13699wK0 c13699wK0 = KK0.f7862a;
                return C12994s00.f56619a;
            case 5:
                ((Integer) obj).getClass();
                C13699wK0 c13699wK02 = KK0.f7862a;
                return -1;
            case 6:
                List list2 = (List) obj;
                return new C13866xM0(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
            case 7:
                return ti2;
            case 8:
                m18965d = C3499Le.m18965d((StackTraceElement) obj);
                return m18965d;
            case 9:
                return ti2;
            case 10:
                return ti2;
            case 11:
                return ti2;
            case 12:
                Context context = (Context) obj;
                AbstractC10379bz0.m10865q(context, "context");
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231121);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "rotation", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 360.0f);
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.setRepeatCount(-1);
                ofFloat.setRepeatMode(1);
                ofFloat.setDuration(1000);
                ofFloat.start();
                imageView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(ofFloat, 6));
                return imageView;
            case 13:
                ((Long) obj).getClass();
                return ti2;
            case 14:
                C12132ml1 c12132ml1 = (C12132ml1) obj;
                StringBuilder sb3 = new StringBuilder(C5126m4.j.f36037d);
                sb3.append(c12132ml1.f52691b);
                sb3.append(", ");
                return AbstractC8323vk.m35204o(sb3, c12132ml1.f52692c, ')');
            case 15:
                requestOverlayPermission$lambda$0 = NativeAndroidOverlayModule.requestOverlayPermission$lambda$0((WritableMap) obj);
                return requestOverlayPermission$lambda$0;
            case 16:
                startOverlay$lambda$4 = NativeAndroidOverlayModule.startOverlay$lambda$4((WritableMap) obj);
                return startOverlay$lambda$4;
            case 17:
                EnumC10922fI1 enumC10922fI1 = (EnumC10922fI1) obj;
                AbstractC10379bz0.m10865q(enumC10922fI1, "it");
                return String.valueOf(enumC10922fI1.f44880a);
            case 18:
                C7684ma c7684ma = ((N81) obj).f9936a;
                if (c7684ma != null) {
                    c7684ma.invoke();
                }
                return ti2;
            case 19:
                InterfaceC13119sn1 interfaceC13119sn1 = (InterfaceC13119sn1) obj;
                int i2 = AbstractC1666Z9.f19059a;
                D02 d02 = AbstractC1010P8.f11357b;
                interfaceC13119sn1.getClass();
                Context context2 = (Context) QF0.m5961O(interfaceC13119sn1, d02);
                InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) QF0.m5961O(interfaceC13119sn1, AbstractC1277TC.f14551h);
                C8781Cj1 c8781Cj1 = (C8781Cj1) QF0.m5961O(interfaceC13119sn1, AbstractC8835Dj1.f2865a);
                if (c8781Cj1 == null) {
                    return null;
                }
                return new C8153t9(context2, interfaceC2015cR, c8781Cj1.f2173a, c8781Cj1.f2174b);
            case 20:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 21:
                Context context3 = (Context) obj;
                List<ResolveInfo> queryIntentActivities = context3.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(queryIntentActivities.size());
                int size = queryIntentActivities.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ResolveInfo resolveInfo = queryIntentActivities.get(i3);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (!context3.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported) {
                            String str2 = activityInfo.permission;
                            if (str2 != null && context3.checkSelfPermission(str2) != 0) {
                            }
                        }
                    }
                    arrayList.add(resolveInfo);
                }
                return arrayList;
            case 22:
                C9123Is1 c9123Is1 = C9123Is1.f6665d;
                InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                XP1 xp1 = UP1.f15411c;
                InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[1];
                ((YP1) obj).mo100a(xp1, c9123Is1);
                return ti2;
            case 23:
                View view = (View) obj;
                AbstractC10379bz0.m10865q(view, "it");
                return Integer.valueOf(view.getId());
            case 24:
                obj.getClass();
                throw new ClassCastException();
            case 25:
                obj.getClass();
                throw new ClassCastException();
            case 26:
                ((C7326a) obj).getClass();
                return null;
            case 27:
                ((C7326a) obj).getClass();
                return null;
            case 28:
                ((C7326a) obj).getClass();
                return null;
            default:
                BV0 bv0 = (BV0) obj;
                AV0[] av0Arr = ReadableMapBuffer.f26760d;
                AbstractC10379bz0.m10865q(bv0, "entry");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(bv0.getKey());
                sb4.append(C3597R5.f29677U);
                int ordinal = bv0.getType().ordinal();
                if (ordinal == 0) {
                    sb4.append(bv0.mo650f());
                } else if (ordinal == 1) {
                    sb4.append(bv0.mo648d());
                } else if (ordinal == 2) {
                    sb4.append(bv0.mo646b());
                } else if (ordinal == 3) {
                    sb4.append('\"');
                    sb4.append(bv0.mo647c());
                    sb4.append('\"');
                } else if (ordinal == 4) {
                    sb4.append(bv0.mo649e().toString());
                } else {
                    if (ordinal != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    sb4.append(bv0.mo645a());
                }
                return sb4;
        }
    }

    public /* synthetic */ SB0(int i, C12398oM0 c12398oM0) {
        this.f13733a = 7;
    }

    public /* synthetic */ SB0(C9513Py1 c9513Py1, int i) {
        this.f13733a = i;
    }
}
