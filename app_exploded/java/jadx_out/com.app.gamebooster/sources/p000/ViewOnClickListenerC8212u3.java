package p000;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.view.View;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.util.Assertions;
import androidx.media3.p004ui.TrackSelectionView;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: u3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewOnClickListenerC8212u3 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f58163a;

    /* renamed from: b */
    public final /* synthetic */ Object f58164b;

    public /* synthetic */ ViewOnClickListenerC8212u3(Object obj, int i) {
        this.f58163a = i;
        this.f58164b = obj;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        switch (this.f58163a) {
            case 0:
                ((AbstractC0939O3) this.f58164b).mo5114b();
                break;
            case 1:
                C0876N6 c0876n6 = (C0876N6) this.f58164b;
                Message obtain = (view != c0876n6.f9884i || (message3 = c0876n6.f9886k) == null) ? (view != c0876n6.f9887l || (message2 = c0876n6.f9889n) == null) ? (view != c0876n6.f9890o || (message = c0876n6.f9892q) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (obtain != null) {
                    obtain.sendToTarget();
                }
                c0876n6.f9874E.obtainMessage(1, c0876n6.f9877b).sendToTarget();
                break;
            case 2:
                HW0 hw0 = (HW0) this.f58164b;
                int i = hw0.f5814e;
                if (i == 2) {
                    hw0.m3217k(1);
                } else if (i == 1) {
                    hw0.m3217k(2);
                }
                hw0.m3218l(hw0.getView());
                break;
            case 3:
                C13566vZ0 itemData = ((AbstractC10568d71) view).getItemData();
                C0656Jp c0656Jp = (C0656Jp) this.f58164b;
                boolean m33306q = c0656Jp.f46083M.f44658a.m33306q(itemData, c0656Jp.f46082L, 0);
                if (itemData != null && itemData.isCheckable()) {
                    if (!m33306q || itemData.isChecked()) {
                        c0656Jp.setCheckedItem(itemData);
                        break;
                    }
                }
                break;
            case 4:
                C8359wI c8359wI = (C8359wI) this.f58164b;
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = c8359wI.f5730p;
                if (view != c8359wI.f5734t) {
                    if (view != c8359wI.f5736v) {
                        if (view != c8359wI.f5735u) {
                            if (view != c8359wI.f5737w) {
                                if (view == searchView$SearchAutoComplete) {
                                    c8359wI.m3084l();
                                    break;
                                }
                            } else {
                                SearchableInfo searchableInfo = c8359wI.f5725e0;
                                if (searchableInfo != null) {
                                    try {
                                        if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                                            if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(c8359wI.getContext(), c8359wI.m3083k(c8359wI.f5706I, searchableInfo));
                                                break;
                                            }
                                        } else {
                                            Intent intent = new Intent(c8359wI.f5705H);
                                            ComponentName searchActivity = searchableInfo.getSearchActivity();
                                            intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(c8359wI.getContext(), intent);
                                            break;
                                        }
                                    } catch (ActivityNotFoundException unused) {
                                        AbstractC6925S.m30769z("SearchView", "Could not find voice search activity");
                                        return;
                                    }
                                }
                            }
                        } else {
                            c8359wI.m3089q();
                            break;
                        }
                    } else {
                        c8359wI.m3085m();
                        break;
                    }
                } else {
                    c8359wI.m3096x(false);
                    searchView$SearchAutoComplete.requestFocus();
                    searchView$SearchAutoComplete.setImeVisibility(true);
                    View.OnClickListener onClickListener = c8359wI.f5711N;
                    if (onClickListener != null) {
                        onClickListener.onClick(c8359wI);
                        break;
                    }
                }
                break;
            case 5:
                C12434oc2 c12434oc2 = ((Toolbar) this.f58164b).f20516M;
                C13566vZ0 c13566vZ0 = c12434oc2 == null ? null : c12434oc2.f54102b;
                if (c13566vZ0 != null) {
                    c13566vZ0.collapseActionView();
                    break;
                }
                break;
            case 6:
                TrackSelectionView trackSelectionView = (TrackSelectionView) this.f58164b;
                HashMap hashMap = trackSelectionView.f21316g;
                boolean z = true;
                if (view == trackSelectionView.f21312c) {
                    trackSelectionView.f21321l = true;
                    hashMap.clear();
                } else if (view == trackSelectionView.f21313d) {
                    trackSelectionView.f21321l = false;
                    hashMap.clear();
                } else {
                    trackSelectionView.f21321l = false;
                    C10642dd2 c10642dd2 = (C10642dd2) Assertions.checkNotNull(view.getTag());
                    TrackGroup mediaTrackGroup = c10642dd2.f43491a.getMediaTrackGroup();
                    int i2 = c10642dd2.f43492b;
                    TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) hashMap.get(mediaTrackGroup);
                    if (trackSelectionOverride == null) {
                        if (!trackSelectionView.f21318i && hashMap.size() > 0) {
                            hashMap.clear();
                        }
                        hashMap.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, AbstractC12315ns0.m32846u(Integer.valueOf(i2))));
                    } else {
                        ArrayList arrayList = new ArrayList(trackSelectionOverride.trackIndices);
                        boolean isChecked = ((CheckedTextView) view).isChecked();
                        boolean z2 = trackSelectionView.f21317h && c10642dd2.f43491a.isAdaptiveSupported();
                        if (!z2 && (!trackSelectionView.f21318i || trackSelectionView.f21315f.size() <= 1)) {
                            z = false;
                        }
                        if (isChecked && z) {
                            arrayList.remove(Integer.valueOf(i2));
                            if (arrayList.isEmpty()) {
                                hashMap.remove(mediaTrackGroup);
                            } else {
                                hashMap.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, arrayList));
                            }
                        } else if (!isChecked) {
                            if (z2) {
                                arrayList.add(Integer.valueOf(i2));
                                hashMap.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, arrayList));
                            } else {
                                hashMap.put(mediaTrackGroup, new TrackSelectionOverride(mediaTrackGroup, AbstractC12315ns0.m32846u(Integer.valueOf(i2))));
                            }
                        }
                    }
                }
                trackSelectionView.m10252a();
                break;
            default:
                ((C12555pI1) this.f58164b).m33209u();
                break;
        }
    }

    public ViewOnClickListenerC8212u3(C12555pI1 c12555pI1) {
        this.f58163a = 7;
        Objects.requireNonNull(c12555pI1);
        this.f58164b = c12555pI1;
    }
}
