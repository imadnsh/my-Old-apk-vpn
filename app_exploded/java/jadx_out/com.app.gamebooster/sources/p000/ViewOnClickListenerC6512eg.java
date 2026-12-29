package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: eg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnClickListenerC6512eg implements View.OnClickListener {

    /* renamed from: a */
    public final View f44297a;

    /* renamed from: b */
    public final String f44298b;

    /* renamed from: c */
    public Method f44299c;

    /* renamed from: d */
    public Context f44300d;

    public ViewOnClickListenerC6512eg(View view, String str) {
        this.f44297a = view;
        this.f44298b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f44299c == null) {
            View view2 = this.f44297a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f44298b;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder m4597n = AbstractC0804Lz.m4597n("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    m4597n.append(view2.getClass());
                    m4597n.append(str);
                    throw new IllegalStateException(m4597n.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f44299c = method;
                        this.f44300d = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f44299c.invoke(this.f44300d, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }
}
