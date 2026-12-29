package p000;

import android.content.IntentFilter;
import android.location.Location;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;

/* renamed from: dm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC10668dm1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43603a;

    /* renamed from: b */
    public final /* synthetic */ PassiveMeasurementsService f43604b;

    public /* synthetic */ RunnableC10668dm1(PassiveMeasurementsService passiveMeasurementsService, int i) {
        this.f43603a = i;
        this.f43604b = passiveMeasurementsService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C13132sr2 c13132sr2;
        int i = this.f43603a;
        PassiveMeasurementsService passiveMeasurementsService = this.f43604b;
        int i2 = 1;
        switch (i) {
            case 0:
                boolean z = PassiveMeasurementsService.f41279p;
                try {
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
                if (!AbstractC10684dr2.m28923a(passiveMeasurementsService.getApplicationContext()).f60823d) {
                    EDebug.m27038l("PassiveMeasurementsService::initPMS: PassiveWorker - permission denied");
                    passiveMeasurementsService.m27062d();
                    break;
                } else if (AbstractC10684dr2.m28923a(passiveMeasurementsService.getApplicationContext()).f60828i && !Sw2.m6824I(passiveMeasurementsService.getApplicationContext())) {
                    EDebug.m27038l("PassiveMeasurementsService::initPMS: - TestsWithWifiConnectionOnly");
                    passiveMeasurementsService.m27062d();
                    break;
                } else if (!Dz2.m1692h(passiveMeasurementsService.getApplicationContext()).m1716z()) {
                    EDebug.m27038l("PassiveMeasurementsService::initPMS: getSettingsBackgroundNetworkTesting == false");
                    passiveMeasurementsService.m27062d();
                    break;
                } else if (!Ur2.m7441j(passiveMeasurementsService.getApplicationContext())) {
                    EDebug.m27038l("@ PassiveMeasurementsService::initPMS() LocationPermission not allowed");
                    passiveMeasurementsService.m27062d();
                    break;
                } else {
                    Config m35549a = AbstractC13802wx2.m35549a(passiveMeasurementsService.getApplicationContext(), null);
                    if (m35549a != null && m35549a.getSettings() != null && m35549a.getSettings().getPassiveMeasurement() != null) {
                        PassiveMeasurementsService.f41275C = m35549a.getSettings().getPassiveMeasurement().getActiveLocationTime(passiveMeasurementsService.getApplicationContext());
                        if (PassiveMeasurementsService.f41273A == null) {
                            PassiveMeasurementsService.f41273A = Long.valueOf((m35549a.getSettings().getPassiveMeasurement().getMaxWorkerSessionTime(passiveMeasurementsService.getApplicationContext()).intValue() * 1000) + System.currentTimeMillis());
                        }
                        if (PassiveMeasurementsService.f41274B == null) {
                            PassiveMeasurementsService.f41274B = Long.valueOf((m35549a.getSettings().getPassiveMeasurement().getMaxWorkerSessionTimeInCharging(passiveMeasurementsService.getApplicationContext()) * 1000) + System.currentTimeMillis());
                        }
                        passiveMeasurementsService.f41290a = m35549a.getSettings().getPassiveMeasurement().getMaxValidLocationTime(passiveMeasurementsService.getApplicationContext()) * 1000;
                        if (m35549a.getSettings().getPassiveMeasurement().isEnablePingModule != null) {
                            PassiveMeasurementsService.f41279p = m35549a.getSettings().getPassiveMeasurement().isEnablePingModule.booleanValue();
                        }
                        if (m35549a.getSettings().getPassiveMeasurement().pingCount != null) {
                            PassiveMeasurementsService.f41285v = m35549a.getSettings().getPassiveMeasurement().pingCount;
                        }
                        if (m35549a.getSettings().getPassiveMeasurement().pingHost != null) {
                            PassiveMeasurementsService.f41283t = m35549a.getSettings().getPassiveMeasurement().pingHost;
                        }
                        if (m35549a.getSettings().getPassiveMeasurement().pingTimeout != null) {
                            PassiveMeasurementsService.f41284u = Long.valueOf(m35549a.getSettings().getPassiveMeasurement().pingTimeout.longValue() * 1000);
                        }
                        if (m35549a.getSettings().getPassiveMeasurement().isEnableActiveIndoorOutdoorDetection != null) {
                            PassiveMeasurementsService.f41280q = m35549a.getSettings().getPassiveMeasurement().isEnableActiveIndoorOutdoorDetection.booleanValue();
                        }
                        if (m35549a.getSettings().getPassiveMeasurement().MLUsageFrequency != null) {
                            PassiveMeasurementsService.f41281r = m35549a.getSettings().getPassiveMeasurement().MLUsageFrequency;
                        }
                        PassiveMeasurementsService.f41286w = m35549a.getSettings().getPassiveMeasurement().getGridSize(passiveMeasurementsService.getApplicationContext());
                        PassiveMeasurementsService.f41287x = m35549a.getSettings().getPassiveMeasurement().getGridInterval(passiveMeasurementsService.getApplicationContext());
                    }
                    if (PassiveMeasurementsService.f41273A == null) {
                        PassiveMeasurementsService.f41273A = Long.valueOf(System.currentTimeMillis() + 540000);
                    }
                    if (PassiveMeasurementsService.f41274B == null) {
                        PassiveMeasurementsService.f41274B = Long.valueOf(System.currentTimeMillis() + 540000);
                    }
                    Sw2.m6850o(passiveMeasurementsService.getApplicationContext(), MA2.m4658g("state", "PMS_STARTED"));
                    Oz2.m5474b().m5478d(passiveMeasurementsService.getApplicationContext(), Lz2.f9078j, null);
                    passiveMeasurementsService.f41298i = new C7623lf(passiveMeasurementsService, 4);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.speedchecker.android.sdk.ACTIVE_TEST_IS_WORKING_ACTION");
                    intentFilter.addAction("com.speedchecker.android.sdk.ACTIVE_TEST_FINISHED_ACTION");
                    intentFilter.addAction("com.speedchecker.android.sdk.LOCATION_REQUIRED_ACTION");
                    passiveMeasurementsService.registerReceiver(passiveMeasurementsService.f41298i, intentFilter, 4);
                    passiveMeasurementsService.f41299j = new C11707k62(3);
                    boolean m7441j = Ur2.m7441j(passiveMeasurementsService.getApplicationContext());
                    boolean m7440i = Ur2.m7440i(passiveMeasurementsService.getApplicationContext());
                    boolean z2 = ((m7441j && m7440i) || Ur2.m7432a(passiveMeasurementsService.getApplicationContext()) == null) ? false : true;
                    if (!m7441j) {
                        EDebug.m27038l("@ PassiveMeasurementsService: PMServ_disallowed_location_perm");
                    }
                    if (!m7440i) {
                        EDebug.m27038l("@ PassiveMeasurementsService: PMServ_location_not_enabled");
                    }
                    if (z2) {
                        EDebug.m27038l("@ PassiveMeasurementsService: PMServ_db_location");
                    }
                    if ((!m7441j || !m7440i) && !z2) {
                        EDebug.m27038l("@ PassiveMeasurementsService: PMServ_none_location");
                    }
                    Thread thread = new Thread(new RunnableC10668dm1(passiveMeasurementsService, i2));
                    passiveMeasurementsService.f41292c = thread;
                    thread.start();
                    HandlerThreadC13476ux2 handlerThreadC13476ux2 = HandlerThreadC13476ux2.f58732n;
                    if (handlerThreadC13476ux2 == null) {
                        HandlerThreadC13476ux2.f58732n = new HandlerThreadC13476ux2();
                    } else if (handlerThreadC13476ux2.getState() == Thread.State.TERMINATED) {
                        ArrayList arrayList = HandlerThreadC13476ux2.f58732n.f58736b;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            Iterator it = HandlerThreadC13476ux2.f58732n.f58736b.iterator();
                            while (it.hasNext()) {
                                ((Pw2) it.next()).mo5778c();
                            }
                            HandlerThreadC13476ux2.f58732n.f58736b.clear();
                        }
                        HandlerThreadC13476ux2.f58732n = new HandlerThreadC13476ux2();
                    }
                    HandlerThreadC13476ux2 handlerThreadC13476ux22 = HandlerThreadC13476ux2.f58732n;
                    passiveMeasurementsService.f41294e = handlerThreadC13476ux22;
                    handlerThreadC13476ux22.f58737c = passiveMeasurementsService.getApplicationContext();
                    try {
                        passiveMeasurementsService.f41294e.start();
                        while (passiveMeasurementsService.f41294e.f58735a == null) {
                            Thread.sleep(10L);
                        }
                    } catch (Exception e2) {
                        EDebug.m27040l(e2);
                    }
                    passiveMeasurementsService.m27059a();
                    Long l = PassiveMeasurementsService.f41275C;
                    if (l != null && l.longValue() > 0) {
                        try {
                            Timer timer = passiveMeasurementsService.f41302m;
                            if (timer != null) {
                                timer.cancel();
                                passiveMeasurementsService.f41302m = null;
                            }
                        } catch (Exception unused) {
                        }
                        Timer timer2 = new Timer();
                        passiveMeasurementsService.f41302m = timer2;
                        timer2.schedule(new C10831em1(passiveMeasurementsService, 0), 0L, PassiveMeasurementsService.f41275C.longValue());
                        break;
                    }
                }
                break;
            case 1:
                ArrayList arrayList2 = PassiveMeasurementsService.f41277E;
                while (!Thread.interrupted()) {
                    passiveMeasurementsService.f41303n++;
                    EDebug.m27038l("#### ObserverThread: PassiveMeasurementsService:: size: " + arrayList2.size() + " counter: " + passiveMeasurementsService.f41303n);
                    if (passiveMeasurementsService.m27060b()) {
                        passiveMeasurementsService.m27061c();
                        break;
                    } else {
                        try {
                            Thread.sleep(60000L);
                            try {
                            } catch (Exception e3) {
                                EDebug.m27040l(e3);
                            }
                            if (passiveMeasurementsService.m27060b()) {
                                passiveMeasurementsService.m27061c();
                                break;
                            } else {
                                if (!passiveMeasurementsService.f41297h) {
                                    passiveMeasurementsService.m27059a();
                                }
                                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                    try {
                                        try {
                                            ((Messenger) arrayList2.get(size)).send(Message.obtain(null, 3, passiveMeasurementsService.f41303n, 0));
                                        } catch (Exception unused2) {
                                        }
                                    } catch (RemoteException unused3) {
                                        arrayList2.remove(size);
                                    } catch (Exception e4) {
                                        EDebug.m27040l(e4);
                                    }
                                }
                            }
                        } catch (Exception e5) {
                            EDebug.m27040l(e5);
                            return;
                        }
                    }
                }
                break;
            default:
                boolean z3 = PassiveMeasurementsService.f41279p;
                try {
                    Thread.sleep(passiveMeasurementsService.f41290a);
                    Location m7432a = Ur2.m7432a(passiveMeasurementsService.getApplicationContext());
                    if (m7432a != null && (c13132sr2 = passiveMeasurementsService.f41296g) != null) {
                        c13132sr2.mo1250n(m7432a);
                    } else if (PassiveMeasurementsService.f41276D) {
                        HandlerThreadC13476ux2 handlerThreadC13476ux23 = passiveMeasurementsService.f41294e;
                        handlerThreadC13476ux23.getClass();
                        Message message = new Message();
                        message.what = 1;
                        message.arg1 = 1;
                        handlerThreadC13476ux23.f58735a.sendMessage(message);
                    }
                    break;
                } catch (InterruptedException unused4) {
                    return;
                } catch (Exception e6) {
                    EDebug.m27040l(e6);
                    return;
                }
        }
    }
}
