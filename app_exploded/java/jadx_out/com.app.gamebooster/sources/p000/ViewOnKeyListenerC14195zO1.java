package p000;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import com.safedk.android.utils.Logger;

/* renamed from: zO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnKeyListenerC14195zO1 implements View.OnKeyListener {

    /* renamed from: a */
    public final /* synthetic */ C8359wI f61812a;

    public ViewOnKeyListenerC14195zO1(C8359wI c8359wI) {
        this.f61812a = c8359wI;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        C8359wI c8359wI = this.f61812a;
        SearchView$SearchAutoComplete searchView$SearchAutoComplete = c8359wI.f5730p;
        if (c8359wI.f5725e0 != null) {
            if (!searchView$SearchAutoComplete.isPopupShowing() || searchView$SearchAutoComplete.getListSelection() == -1) {
                if (TextUtils.getTrimmedLength(searchView$SearchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i == 66) {
                    view.cancelLongPress();
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(c8359wI.getContext(), c8359wI.m3082j(null, "android.intent.action.SEARCH", null, searchView$SearchAutoComplete.getText().toString()));
                    return true;
                }
            } else if (c8359wI.f5725e0 != null && c8359wI.f5714Q != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                if (i == 66 || i == 84 || i == 61) {
                    c8359wI.m3086n(searchView$SearchAutoComplete.getListSelection());
                    return true;
                }
                if (i == 21 || i == 22) {
                    searchView$SearchAutoComplete.setSelection(i == 21 ? 0 : searchView$SearchAutoComplete.length());
                    searchView$SearchAutoComplete.setListSelection(0);
                    searchView$SearchAutoComplete.clearListSelection();
                    searchView$SearchAutoComplete.m9398a();
                    return true;
                }
                if (i == 19) {
                    searchView$SearchAutoComplete.getListSelection();
                    return false;
                }
            }
        }
        return false;
    }
}
