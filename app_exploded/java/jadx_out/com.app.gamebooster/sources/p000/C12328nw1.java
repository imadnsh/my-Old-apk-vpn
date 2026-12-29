package p000;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import java.util.Map;

/* renamed from: nw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12328nw1 extends ActionMode.Callback2 {

    /* renamed from: a */
    public final /* synthetic */ ActionMode.Callback f53639a;

    /* renamed from: b */
    public final /* synthetic */ C12657pw1 f53640b;

    public C12328nw1(C12657pw1 c12657pw1, ActionMode.Callback callback) {
        this.f53640b = c12657pw1;
        this.f53639a = callback;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        this.f53640b.evaluateJavascript("(function(){return {selection: window.getSelection().toString()} })()", new C12165mw1(this, menuItem, Arguments.createMap(), actionMode));
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        int i = 0;
        while (true) {
            C12657pw1 c12657pw1 = this.f53640b;
            if (i >= c12657pw1.f55224n.size()) {
                return true;
            }
            menu.add(0, i, i, (CharSequence) ((Map) c12657pw1.f55224n.get(i)).get("label"));
            i++;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        ActionMode.Callback callback = this.f53639a;
        if (callback instanceof ActionMode.Callback2) {
            ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
        } else {
            super.onGetContentRect(actionMode, view, rect);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
