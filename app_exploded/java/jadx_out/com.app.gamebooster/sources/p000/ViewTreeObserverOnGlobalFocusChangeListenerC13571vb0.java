package p000;

import android.app.Activity;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: vb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0 implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f59178a;

    /* renamed from: b */
    public final /* synthetic */ Object f59179b;

    public /* synthetic */ ViewTreeObserverOnGlobalFocusChangeListenerC13571vb0(Object obj, int i) {
        this.f59178a = i;
        this.f59179b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        EG0 eg0;
        Activity currentActivity;
        Window window;
        View decorView;
        switch (this.f59178a) {
            case 0:
                C13734wb0 c13734wb0 = (C13734wb0) this.f59179b;
                if (view2 == null || view != null) {
                    c13734wb0.m35480b();
                }
                if (view2 instanceof EditText) {
                    EditText editText = (EditText) view2;
                    c13734wb0.f59803e = editText;
                    S92 s92 = (S92) c13734wb0.f59802d;
                    editText.addOnLayoutChangeListener((ViewOnLayoutChangeListenerC0586Iu) c13734wb0.f59807i);
                    c13734wb0.m35481c();
                    C7507k0 c7507k0 = (C7507k0) c13734wb0.f59808j;
                    AbstractC10379bz0.m10865q(c7507k0, "action");
                    C6636gZ c6636gZ = new C6636gZ(new YE1(), c7507k0);
                    View view3 = null;
                    try {
                        Field declaredField = C13155sz1.class.getDeclaredField("mListeners");
                        AbstractC10379bz0.m10864p(declaredField, "getDeclaredField(...)");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(editText);
                        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
                        if (arrayList != null) {
                            if (!arrayList.isEmpty()) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (!(it.next() instanceof TextWatcher)) {
                                    }
                                }
                            }
                            arrayList.add(0, c6636gZ);
                        }
                    } catch (ClassCastException e) {
                        AbstractC10379bz0.m10865q("Can not attach listener because casting failed: " + e.getMessage(), "message");
                    } catch (IllegalArgumentException e2) {
                        AbstractC10379bz0.m10865q("Can not attach listener to be the first in the list: " + e2.getMessage() + ". Attaching to the end...", "message");
                        editText.addTextChangedListener(c6636gZ);
                    } catch (NoSuchFieldException e3) {
                        AbstractC10379bz0.m10865q("Can not attach listener because field `mListeners` not found: " + e3.getMessage() + ". Attaching to the end...", "message");
                        editText.addTextChangedListener(c6636gZ);
                    }
                    c13734wb0.f59805g = c6636gZ;
                    C13408ub0 c13408ub0 = (C13408ub0) c13734wb0.f59809k;
                    AbstractC10379bz0.m10865q(c13408ub0, "action");
                    C10219b00 c10219b00 = new C10219b00(editText, c13408ub0);
                    editText.getViewTreeObserver().addOnPreDrawListener((ViewTreeObserverOnPreDrawListenerC1084QF) c10219b00.f21619f);
                    c13734wb0.f59806h = new C6552fG(c10219b00, 4);
                    AbstractC10379bz0.f22188j = new WeakReference(editText);
                    ViewParent parent = view2 != null ? view2.getParent() : null;
                    while (true) {
                        if (parent == null) {
                            eg0 = null;
                        } else if (parent instanceof EG0) {
                            eg0 = (EG0) parent;
                        } else {
                            parent = parent.getParent();
                        }
                    }
                    if (eg0 != null) {
                        view3 = eg0;
                    } else if (s92 != null && (currentActivity = s92.getCurrentActivity()) != null && (window = currentActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                        view3 = decorView.getRootView();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (view3 instanceof EG0) {
                        EG0 eg02 = (EG0) view3;
                        int childCount = eg02.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            AbstractC11188gw2.m29917u(eg02.getChildAt(i), arrayList2);
                        }
                    } else {
                        AbstractC11188gw2.m29917u(view3, arrayList2);
                    }
                    int indexOf = arrayList2.indexOf(view2);
                    WritableMap createMap = Arguments.createMap();
                    createMap.putInt("current", indexOf);
                    createMap.putInt("count", arrayList2.size());
                    T92.m6943b(s92, "KeyboardController::focusDidSet", createMap);
                }
                if (view2 == null) {
                    c13734wb0.m35479a(H02.f5429d);
                    break;
                }
                break;
            default:
                C10754eG0 c10754eG0 = (C10754eG0) this.f59179b;
                if (view2 instanceof EditText) {
                    c10754eG0.f43991k = ((EditText) view2).getId();
                    C2024cZ c2024cZ = c10754eG0.f43981a;
                    S92 s922 = c10754eG0.f43983c;
                    if (c10754eG0.f43988h && view != null) {
                        T92.m6942a(s922, c2024cZ.getId(), new IG0(c10754eG0.f43985e, c2024cZ.getId(), IG0.f6252g, c10754eG0.f43986f, 1.0d, 0, c10754eG0.f43991k));
                        T92.m6942a(s922, c2024cZ.getId(), new IG0(c10754eG0.f43985e, c2024cZ.getId(), IG0.f6253h, c10754eG0.f43986f, 1.0d, 0, c10754eG0.f43991k));
                        T92.m6943b(s922, "KeyboardController::keyboardWillShow", c10754eG0.m29029d(c10754eG0.f43986f));
                        T92.m6943b(s922, "KeyboardController::keyboardDidShow", c10754eG0.m29029d(c10754eG0.f43986f));
                        break;
                    }
                }
                break;
        }
    }
}
