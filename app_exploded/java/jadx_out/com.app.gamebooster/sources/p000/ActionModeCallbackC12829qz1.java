package p000;

import android.R;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.ironsource.C5126m4;

/* renamed from: qz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ActionModeCallbackC12829qz1 implements ActionMode.Callback {

    /* renamed from: a */
    public final /* synthetic */ C13155sz1 f55882a;

    public ActionModeCallbackC12829qz1(C13155sz1 c13155sz1) {
        this.f55882a = c13155sz1;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        AbstractC10379bz0.m10865q(actionMode, C5126m4.a.f35779t);
        AbstractC10379bz0.m10865q(menuItem, "item");
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        AbstractC10379bz0.m10865q(actionMode, C5126m4.a.f35779t);
        AbstractC10379bz0.m10865q(menu, "menu");
        if (this.f55882a.f57461E) {
            return false;
        }
        menu.removeItem(R.id.pasteAsPlainText);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        AbstractC10379bz0.m10865q(actionMode, C5126m4.a.f35779t);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        AbstractC10379bz0.m10865q(actionMode, C5126m4.a.f35779t);
        AbstractC10379bz0.m10865q(menu, "menu");
        return true;
    }
}
