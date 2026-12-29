package p000;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function1;

/* renamed from: G8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewTranslationCallbackC0401G8 implements ViewTranslationCallback {

    /* renamed from: a */
    public static final ViewTranslationCallbackC0401G8 f4787a = new ViewTranslationCallbackC0401G8();

    public final boolean onClearTranslation(View view) {
        InterfaceC13254te0 interfaceC13254te0;
        AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC1210S8 contentCaptureManager = ((AndroidComposeView) view).getContentCaptureManager();
        contentCaptureManager.getClass();
        contentCaptureManager.f13685f = EnumC1077Q8.f12259a;
        AbstractC13800wx0 m6652d = contentCaptureManager.m6652d();
        Object[] objArr = m6652d.f60033c;
        long[] jArr = m6652d.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        O31 o31 = ((SP1) objArr[(i << 3) + i3]).f13869a.f12459d.f7900a;
                        Object m5135g = o31.m5135g(UP1.f15396D);
                        if (m5135g == null) {
                            m5135g = null;
                        }
                        if (m5135g != null) {
                            Object m5135g2 = o31.m5135g(JP1.f7118n);
                            C8543z2 c8543z2 = (C8543z2) (m5135g2 != null ? m5135g2 : null);
                            if (c8543z2 != null && (interfaceC13254te0 = (InterfaceC13254te0) c8543z2.f61603b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        Function1 function1;
        AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC1210S8 contentCaptureManager = ((AndroidComposeView) view).getContentCaptureManager();
        contentCaptureManager.getClass();
        contentCaptureManager.f13685f = EnumC1077Q8.f12259a;
        AbstractC13800wx0 m6652d = contentCaptureManager.m6652d();
        Object[] objArr = m6652d.f60033c;
        long[] jArr = m6652d.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        O31 o31 = ((SP1) objArr[(i << 3) + i3]).f13869a.f12459d.f7900a;
                        Object m5135g = o31.m5135g(UP1.f15396D);
                        if (m5135g == null) {
                            m5135g = null;
                        }
                        if (AbstractC10379bz0.m10859k(m5135g, Boolean.TRUE)) {
                            Object m5135g2 = o31.m5135g(JP1.f7117m);
                            C8543z2 c8543z2 = (C8543z2) (m5135g2 != null ? m5135g2 : null);
                            if (c8543z2 != null && (function1 = (Function1) c8543z2.f61603b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        Function1 function1;
        AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC1210S8 contentCaptureManager = ((AndroidComposeView) view).getContentCaptureManager();
        contentCaptureManager.getClass();
        contentCaptureManager.f13685f = EnumC1077Q8.f12260b;
        AbstractC13800wx0 m6652d = contentCaptureManager.m6652d();
        Object[] objArr = m6652d.f60033c;
        long[] jArr = m6652d.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        O31 o31 = ((SP1) objArr[(i << 3) + i3]).f13869a.f12459d.f7900a;
                        Object m5135g = o31.m5135g(UP1.f15396D);
                        if (m5135g == null) {
                            m5135g = null;
                        }
                        if (AbstractC10379bz0.m10859k(m5135g, Boolean.FALSE)) {
                            Object m5135g2 = o31.m5135g(JP1.f7117m);
                            C8543z2 c8543z2 = (C8543z2) (m5135g2 != null ? m5135g2 : null);
                            if (c8543z2 != null && (function1 = (Function1) c8543z2.f61603b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
