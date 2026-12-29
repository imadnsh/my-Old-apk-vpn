package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LB1 extends C0134C2 {

    /* renamed from: d */
    public final /* synthetic */ int f8479d;

    /* renamed from: e */
    public final Object f8480e;

    public /* synthetic */ LB1(Object obj, int i) {
        this.f8479d = i;
        this.f8480e = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.C0134C2
    /* renamed from: c */
    public void mo989c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f8479d) {
            case 0:
                AbstractC10379bz0.m10865q(view, "host");
                AbstractC10379bz0.m10865q(accessibilityEvent, "event");
                super.mo989c(view, accessibilityEvent);
                boolean z = view instanceof InterfaceC13804wy1;
                if (!z) {
                    ReactSoftExceptionLogger.logSoftException((String) this.f8480e, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                    break;
                } else {
                    Object tag = view.getTag(2131361810);
                    Integer num = null;
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityEvent.setItemCount(readableMap.getInt("itemCount"));
                        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
                        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                        if (viewGroup2 != null) {
                            int childCount = viewGroup2.getChildCount();
                            Integer num2 = null;
                            for (int i = 0; i < childCount; i++) {
                                View childAt2 = viewGroup2.getChildAt(i);
                                if (!z) {
                                    break;
                                } else {
                                    AbstractC10379bz0.m10862n(childAt2);
                                    boolean mo1681c = ((InterfaceC13804wy1) view).mo1681c(childAt2);
                                    Object tag2 = childAt2.getTag(2131361811);
                                    AbstractC10379bz0.m10863o(tag2, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                                    ReadableMap readableMap2 = (ReadableMap) tag2;
                                    if (!(childAt2 instanceof ViewGroup)) {
                                        break;
                                    } else {
                                        ((ViewGroup) childAt2).getChildCount();
                                        if (mo1681c) {
                                            if (num == null) {
                                                num = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                            }
                                            num2 = Integer.valueOf(readableMap2.getInt("itemIndex"));
                                        }
                                        if (num != null && num2 != null) {
                                            accessibilityEvent.setFromIndex(num.intValue());
                                            accessibilityEvent.setToIndex(num2.intValue());
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 1:
            default:
                super.mo989c(view, accessibilityEvent);
                break;
            case 2:
                super.mo989c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f8480e).f27124d);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        int i = this.f8479d;
        Object obj = this.f8480e;
        View.AccessibilityDelegate accessibilityDelegate = this.f1542a;
        switch (i) {
            case 0:
                AbstractC10379bz0.m10865q(view, "host");
                AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                boolean z = view instanceof InterfaceC13804wy1;
                if (!z) {
                    ReactSoftExceptionLogger.logSoftException((String) obj, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: ".concat(view.getClass().getSimpleName())));
                    break;
                } else {
                    EnumC13315ty1 m34773b = EnumC13315ty1.m34773b(view);
                    if (m34773b != null) {
                        C13641vy1.m35250B(c1592y2, m34773b, view.getContext());
                    }
                    Object tag = view.getTag(2131361810);
                    ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
                    if (readableMap != null) {
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
                    }
                    if (z) {
                        c1592y2.m8378u(((InterfaceC13804wy1) view).getScrollEnabled());
                        break;
                    }
                }
                break;
            case 1:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                accessibilityDelegate.onInitializeAccessibilityNodeInfo((TextView) obj, c1592y2.f18207a);
                c1592y2.m8376s(true);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c1592y2.f18207a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                c1592y2.m8370m(checkableImageButton.f27125e);
                accessibilityNodeInfo2.setChecked(checkableImageButton.f27124d);
                break;
            case 3:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, c1592y2.f18207a);
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                int i2 = MaterialButtonToggleGroup.f27071s;
                int i3 = -1;
                if (view instanceof MaterialButton) {
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i4 < materialButtonToggleGroup.getChildCount()) {
                            if (materialButtonToggleGroup.getChildAt(i4) == view) {
                                i3 = i5;
                            } else {
                                if ((materialButtonToggleGroup.getChildAt(i4) instanceof MaterialButton) && materialButtonToggleGroup.getChildAt(i4).getVisibility() != 8) {
                                    i5++;
                                }
                                i4++;
                            }
                        }
                    }
                }
                c1592y2.m8374q(Ow2.m5453v(0, 1, i3, 1, ((MaterialButton) view).f27065u));
                break;
            case 4:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, c1592y2.f18207a);
                HW0 hw0 = (HW0) obj;
                c1592y2.m8361b(new C1267T2(16, hw0.f5821l.getVisibility() == 0 ? hw0.getString(2131952104) : hw0.getString(2131952101)));
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, c1592y2.f18207a);
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) obj;
                c1592y2.m8370m(navigationMenuItemView.f27138x);
                c1592y2.m8377t(navigationMenuItemView.getResources().getString(2131951915));
                break;
        }
    }

    public LB1() {
        this.f8479d = 0;
        this.f8480e = LB1.class.getSimpleName();
    }
}
