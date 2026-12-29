package p000;

import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class QI0 {
    private static final NI0 Companion = new NI0();
    private Runnable completionRunnable;
    private boolean shouldAnimateLayout;
    private final AbstractC6537f1 layoutCreateAnimation = new ZI0();
    private final AbstractC6537f1 layoutUpdateAnimation = new C10599dK0();
    private final AbstractC6537f1 layoutDeleteAnimation = new C10107aJ0();
    private final SparseArray<InterfaceC10760eJ0> layoutHandlers = new SparseArray<>(0);
    private long maxAnimationDuration = -1;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    /* renamed from: a */
    public static void m6000a(View view) {
        view.setClickable(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                m6000a(childAt);
            }
        }
    }

    public void applyLayoutUpdate(View view, int i, int i2, int i3, int i4) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        UiThreadUtil.assertOnUiThread();
        int id = view.getId();
        InterfaceC10760eJ0 interfaceC10760eJ0 = this.layoutHandlers.get(id);
        if (interfaceC10760eJ0 != null) {
            C8741Bq1 c8741Bq1 = (C8741Bq1) interfaceC10760eJ0;
            if (c8741Bq1.f1315a.get() != null) {
                c8741Bq1.m880a(i, i2, i3, i4);
                return;
            }
            this.layoutHandlers.remove(id);
        }
        Animation m29274a = ((view.getWidth() == 0 || view.getHeight() == 0) ? this.layoutCreateAnimation : this.layoutUpdateAnimation).m29274a(view, i, i2, i3, i4);
        if (m29274a instanceof InterfaceC10760eJ0) {
            m29274a.setAnimationListener(new OI0(this, id));
        } else {
            view.layout(i, i2, i + i3, i2 + i4);
        }
        if (m29274a != null) {
            long duration = m29274a.getDuration();
            if (duration > this.maxAnimationDuration) {
                this.maxAnimationDuration = duration;
                if (this.completionRunnable != null) {
                    Handler uiThreadHandler = UiThreadUtil.getUiThreadHandler();
                    Runnable runnable = this.completionRunnable;
                    AbstractC10379bz0.m10862n(runnable);
                    uiThreadHandler.removeCallbacks(runnable);
                    Runnable runnable2 = this.completionRunnable;
                    AbstractC10379bz0.m10862n(runnable2);
                    uiThreadHandler.postDelayed(runnable2, duration);
                }
            }
            view.startAnimation(m29274a);
        }
    }

    public void deleteView(View view, RI0 ri0) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(ri0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        UiThreadUtil.assertOnUiThread();
        Animation m29274a = this.layoutDeleteAnimation.m29274a(view, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        if (m29274a == null) {
            ((C1306Te) ri0).m7048i();
            return;
        }
        m6000a(view);
        m29274a.setAnimationListener(new PI0(ri0, 0));
        long duration = m29274a.getDuration();
        if (duration > this.maxAnimationDuration) {
            if (this.completionRunnable != null) {
                Handler uiThreadHandler = UiThreadUtil.getUiThreadHandler();
                Runnable runnable = this.completionRunnable;
                AbstractC10379bz0.m10862n(runnable);
                uiThreadHandler.removeCallbacks(runnable);
                Runnable runnable2 = this.completionRunnable;
                AbstractC10379bz0.m10862n(runnable2);
                uiThreadHandler.postDelayed(runnable2, duration);
            }
            this.maxAnimationDuration = duration;
        }
        view.startAnimation(m29274a);
    }

    public final void initializeFromConfig(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            reset();
            return;
        }
        this.shouldAnimateLayout = false;
        int i = readableMap.hasKey("duration") ? readableMap.getInt("duration") : 0;
        C8364wN c8364wN = SI0.f13774a;
        SI0 si0 = SI0.f13775b;
        c8364wN.getClass();
        if (readableMap.hasKey(C8364wN.m35366P(si0))) {
            AbstractC6537f1 abstractC6537f1 = this.layoutCreateAnimation;
            ReadableMap map = readableMap.getMap(C8364wN.m35366P(si0));
            AbstractC10379bz0.m10862n(map);
            abstractC6537f1.m29275c(i, map);
            this.shouldAnimateLayout = true;
        }
        SI0 si02 = SI0.f13776c;
        if (readableMap.hasKey(C8364wN.m35366P(si02))) {
            AbstractC6537f1 abstractC6537f12 = this.layoutUpdateAnimation;
            ReadableMap map2 = readableMap.getMap(C8364wN.m35366P(si02));
            AbstractC10379bz0.m10862n(map2);
            abstractC6537f12.m29275c(i, map2);
            this.shouldAnimateLayout = true;
        }
        SI0 si03 = SI0.f13777d;
        if (readableMap.hasKey(C8364wN.m35366P(si03))) {
            AbstractC6537f1 abstractC6537f13 = this.layoutDeleteAnimation;
            ReadableMap map3 = readableMap.getMap(C8364wN.m35366P(si03));
            AbstractC10379bz0.m10862n(map3);
            abstractC6537f13.m29275c(i, map3);
            this.shouldAnimateLayout = true;
        }
        if (!this.shouldAnimateLayout || callback == null) {
            return;
        }
        this.completionRunnable = new RunnableC1027PP(callback, 22);
    }

    public void reset() {
        AbstractC6537f1 abstractC6537f1 = this.layoutCreateAnimation;
        abstractC6537f1.f44571c = null;
        abstractC6537f1.f44572d = 0;
        abstractC6537f1.f44570b = 0;
        abstractC6537f1.f44569a = null;
        AbstractC6537f1 abstractC6537f12 = this.layoutUpdateAnimation;
        abstractC6537f12.f44571c = null;
        abstractC6537f12.f44572d = 0;
        abstractC6537f12.f44570b = 0;
        abstractC6537f12.f44569a = null;
        AbstractC6537f1 abstractC6537f13 = this.layoutDeleteAnimation;
        abstractC6537f13.f44571c = null;
        abstractC6537f13.f44572d = 0;
        abstractC6537f13.f44570b = 0;
        abstractC6537f13.f44569a = null;
        this.completionRunnable = null;
        this.shouldAnimateLayout = false;
        this.maxAnimationDuration = -1L;
        int size = this.layoutHandlers.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            InterfaceC10760eJ0 valueAt = this.layoutHandlers.valueAt(size);
            AbstractC10379bz0.m10862n(valueAt);
            if (((C8741Bq1) valueAt).f1315a.get() == null) {
                this.layoutHandlers.removeAt(size);
            }
        }
    }

    public boolean shouldAnimateLayout(View view) {
        if (view == null) {
            return false;
        }
        return (this.shouldAnimateLayout && view.getParent() != null) || this.layoutHandlers.get(view.getId()) != null;
    }
}
