package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.Message;
import androidx.media3.common.AudioAttributes;
import com.ironsource.C4933c7;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;
import com.speedchecker.android.sdk.Workers.PassiveWorker;

/* renamed from: lf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7623lf extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ int f51696a;

    /* renamed from: b */
    public final /* synthetic */ Object f51697b;

    public /* synthetic */ C7623lf(Object obj, int i) {
        this.f51696a = i;
        this.f51697b = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f51696a) {
            case 0:
                ((AbstractC0595J2) this.f51697b).mo3732j();
                break;
            case 1:
                if (!isInitialStickyBroadcast()) {
                    C0575Ij c0575Ij = (C0575Ij) this.f51697b;
                    c0575Ij.m3656a(C0310Ej.m1951b(context, intent, (AudioAttributes) c0575Ij.f6558j, (C0650Jj) c0575Ij.f6557i));
                    break;
                }
                break;
            case 2:
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(intent, "intent");
                C8060rn c8060rn = (C8060rn) this.f51697b;
                switch (c8060rn.f56455g) {
                    case 0:
                        String action = intent.getAction();
                        if (action != null) {
                            C13996y80.m35989h().m35991e(AbstractC8123sn.f57223a, "Received ".concat(action));
                            switch (action.hashCode()) {
                                case -1886648615:
                                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                        c8060rn.m31454h(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case -54942926:
                                    if (action.equals("android.os.action.DISCHARGING")) {
                                        c8060rn.m31454h(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case 948344062:
                                    if (action.equals("android.os.action.CHARGING")) {
                                        c8060rn.m31454h(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                                case 1019184907:
                                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                        c8060rn.m31454h(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 1:
                        if (intent.getAction() != null) {
                            C13996y80.m35989h().m35991e(AbstractC8259un.f58651a, "Received " + intent.getAction());
                            String action2 = intent.getAction();
                            if (action2 != null) {
                                int hashCode = action2.hashCode();
                                if (hashCode == -1980154005) {
                                    if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                        c8060rn.m31454h(Boolean.TRUE);
                                        break;
                                    }
                                } else if (hashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                    c8060rn.m31454h(Boolean.FALSE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (intent.getAction() != null) {
                            C13996y80.m35989h().m35991e(X02.f17358a, "Received " + intent.getAction());
                            String action3 = intent.getAction();
                            if (action3 != null) {
                                int hashCode2 = action3.hashCode();
                                if (hashCode2 == -1181163412) {
                                    if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                        c8060rn.m31454h(Boolean.FALSE);
                                        break;
                                    }
                                } else if (hashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                    c8060rn.m31454h(Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        break;
                }
            case 3:
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(intent, "intent");
                if (AbstractC10379bz0.m10859k(context.getPackageName() + ".RELOAD_APP_ACTION", intent.getAction())) {
                    ((C7983qq) this.f51697b).mo622u();
                    break;
                }
                break;
            case 4:
                EDebug.m27038l("! listenActiveTestsChanges()");
                if (intent != null && intent.getAction() != null) {
                    Bundle extras = intent.getExtras();
                    EDebug.m27038l("! listenActiveTestsChanges(): action -> " + intent.getAction());
                    if (!intent.getAction().contentEquals("com.speedchecker.android.sdk.ACTIVE_TEST_IS_WORKING_ACTION")) {
                        if (!intent.getAction().contentEquals("com.speedchecker.android.sdk.ACTIVE_TEST_FINISHED_ACTION")) {
                            if (intent.getAction().contentEquals("com.speedchecker.android.sdk.LOCATION_REQUIRED_ACTION") && extras != null) {
                                boolean z = extras.getBoolean("isLocation", true);
                                PassiveMeasurementsService.f41276D = z;
                                if (!z) {
                                    EDebug.m27038l("*DEBUG -> DUMMY LOCATION: onCreate");
                                    ((PassiveMeasurementsService) this.f51697b).f41296g.mo1250n(new Location("DEBUG"));
                                    break;
                                } else {
                                    ((PassiveMeasurementsService) this.f51697b).f41296g.mo1250n(null);
                                    break;
                                }
                            }
                        } else {
                            PassiveMeasurementsService.f41288y = false;
                            break;
                        }
                    } else {
                        PassiveMeasurementsService.f41288y = true;
                        break;
                    }
                }
                break;
            case 5:
                if (intent != null) {
                    try {
                        if (intent.getExtras() != null && intent.getExtras().getString("state", null) != null && intent.getExtras().getString("state", "").contentEquals("PM_CLT")) {
                            long j = intent.getExtras().getLong(C4933c7.f34641N0, 0L);
                            EDebug.m27038l("PassiveWorker::listenSDKStates():PM_CLT: newServiceLivingTime -> " + j);
                            if (j > 0) {
                                EDebug.m27038l("PassiveWorker::listenSDKStates(): changing timeout: BEFORE: " + PassiveWorker.f41312g + " | " + PassiveWorker.f41313h);
                                int i = (int) j;
                                PassiveWorker.f41312g = i / 1000;
                                PassiveWorker.f41313h = i / 1000;
                                EDebug.m27038l("PassiveWorker::listenSDKStates(): changing timeout: AFTER: " + PassiveWorker.f41312g + " | " + PassiveWorker.f41313h);
                                try {
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("serviceLivingTime", j);
                                    ((PassiveWorker) this.f51697b).f41315a.send(Message.obtain(null, 6, bundle));
                                } catch (Exception e) {
                                    EDebug.m27040l(e);
                                }
                            }
                        }
                        break;
                    } catch (Exception e2) {
                        EDebug.m27040l(e2);
                        return;
                    }
                }
                break;
            default:
                C11366i12 c11366i12 = (C11366i12) this.f51697b;
                c11366i12.f46774b.post(new RunnableC10740eA1(c11366i12, 16));
                break;
        }
    }
}
