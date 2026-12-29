package com.google.android.gms.auth.api.signin.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface zbr extends IInterface {
    void zbb(GoogleSignInAccount googleSignInAccount, Status status) throws RemoteException;

    void zbc(Status status) throws RemoteException;

    void zbd(Status status) throws RemoteException;
}
