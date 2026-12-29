package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.uimanager.SimpleViewManager;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.C6558fM;
import p000.C6623gM;
import p000.C7720n9;
import p000.InterfaceC13840xA1;
import p000.InterfaceC6689hM;
import p000.Mc2;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = DebuggingOverlayManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m32050d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LfM;", "LhM;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", AdaptyUiEventListener.VIEW, "Lcom/facebook/react/bridge/ReadableArray;", "providedTraceUpdates", "LTi2;", "highlightTraceUpdates", "(LfM;Lcom/facebook/react/bridge/ReadableArray;)V", "providedElements", "highlightElements", "clearElementsHighlights", "(LfM;)V", "LS92;", "context", "createViewInstance", "(LS92;)LfM;", "", "getName", "()Ljava/lang/String;", "delegate", "LUn2;", "Companion", "gM", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DebuggingOverlayManager extends SimpleViewManager<C6558fM> implements InterfaceC6689hM {
    public static final C6623gM Companion = new C6623gM();
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final Un2 delegate = new C7720n9(this, 6);

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // p000.InterfaceC6689hM
    public void clearElementsHighlights(C6558fM view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.f44909e.clear();
        view.invalidate();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C6558fM createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C6558fM(context);
    }

    @Override // p000.InterfaceC6689hM
    public void highlightElements(C6558fM view, ReadableArray providedElements) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(providedElements, "providedElements");
        ArrayList arrayList = new ArrayList();
        int size = providedElements.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            ReadableMap map = providedElements.getMap(i);
            if (map != null) {
                try {
                    float f = (float) map.getDouble("x");
                    float f2 = (float) map.getDouble("y");
                    arrayList.add(new RectF(AbstractC13263th0.m34703X(f), AbstractC13263th0.m34703X(f2), AbstractC13263th0.m34703X((float) (f + map.getDouble("width"))), AbstractC13263th0.m34703X((float) (f2 + map.getDouble("height")))));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    z = false;
                }
            }
        }
        if (z) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    @Override // p000.InterfaceC6689hM
    public void highlightTraceUpdates(C6558fM view, ReadableArray providedTraceUpdates) {
        boolean z;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(providedTraceUpdates, "providedTraceUpdates");
        ArrayList arrayList = new ArrayList();
        int size = providedTraceUpdates.size();
        boolean z2 = true;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = z2;
                break;
            }
            ReadableMap map = providedTraceUpdates.getMap(i);
            if (map != null) {
                ReadableMap map2 = map.getMap("rectangle");
                if (map2 == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    z = false;
                    break;
                }
                int i2 = map.getInt("id");
                int i3 = map.getInt(C5126m4.i.f35949V);
                try {
                    float f = (float) map2.getDouble("x");
                    float f2 = (float) map2.getDouble("y");
                    arrayList.add(new Mc2(new RectF(AbstractC13263th0.m34703X(f), AbstractC13263th0.m34703X(f2), AbstractC13263th0.m34703X((float) (f + map2.getDouble("width"))), AbstractC13263th0.m34703X((float) (f2 + map2.getDouble("height")))), i2, i3));
                } catch (Exception e) {
                    if (!(e instanceof NoSuchKeyException) && !(e instanceof UnexpectedNativeTypeException)) {
                        throw e;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                    z2 = false;
                }
            }
            i++;
        }
        if (z) {
            view.setTraceUpdates(arrayList);
        }
    }
}
