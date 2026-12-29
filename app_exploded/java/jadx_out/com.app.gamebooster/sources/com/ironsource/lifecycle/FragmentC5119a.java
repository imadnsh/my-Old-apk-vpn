package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;

/* renamed from: com.ironsource.lifecycle.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class FragmentC5119a extends Fragment {

    /* renamed from: b */
    private static final String f35701b = "com.ironsource.lifecycle.IronsourceLifecycleFragment";

    /* renamed from: a */
    private a f35702a;

    /* renamed from: com.ironsource.lifecycle.a$a */
    public interface a {
        /* renamed from: a */
        void mo22358a(Activity activity);

        /* renamed from: b */
        void mo22359b(Activity activity);

        /* renamed from: c */
        void mo22360c(Activity activity);
    }

    /* renamed from: a */
    public static FragmentC5119a m22352a(Activity activity) {
        return (FragmentC5119a) activity.getFragmentManager().findFragmentByTag(f35701b);
    }

    /* renamed from: b */
    public static void m22354b(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null || fragmentManager.findFragmentByTag(f35701b) != null) {
            return;
        }
        fragmentManager.beginTransaction().add(new FragmentC5119a(), f35701b).commit();
        fragmentManager.executePendingTransactions();
    }

    /* renamed from: c */
    private void m22356c(a aVar) {
        if (aVar != null) {
            aVar.mo22359b(getActivity());
        }
    }

    /* renamed from: d */
    public void m22357d(a aVar) {
        this.f35702a = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m22353a(this.f35702a);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f35702a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m22355b(this.f35702a);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m22356c(this.f35702a);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* renamed from: a */
    private void m22353a(a aVar) {
        if (aVar != null) {
            aVar.mo22360c(getActivity());
        }
    }

    /* renamed from: b */
    private void m22355b(a aVar) {
        if (aVar != null) {
            aVar.mo22358a(getActivity());
        }
    }
}
