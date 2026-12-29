.class public final LmB2;
.super Lcom/google/android/gms/internal/playcore_hsdp/zzb;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LsB2;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LsB2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LmB2;->a:I

    .line 1
    iput-object p1, p0, LmB2;->c:Ljava/lang/Object;

    .line 2
    iput-object p1, p0, LmB2;->b:LsB2;

    .line 3
    const-string p1, "com.google.android.play.core.hsdp.protocol.IHsdpServiceListener"

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzb;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LsB2;Lrl0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LmB2;->a:I

    .line 4
    iput-object p2, p0, LmB2;->c:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, LmB2;->b:LsB2;

    .line 6
    const-string p1, "com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener"

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzb;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final zza(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 7

    iget p3, p0, LmB2;->a:I

    packed-switch p3, :pswitch_data_0

    const/4 p3, 0x2

    const/4 p4, 0x1

    if-eq p1, p4, :cond_1

    if-eq p1, p3, :cond_0

    const/4 p4, 0x0

    :goto_0
    :pswitch_0
    move-object v2, p0

    goto/16 :goto_2

    :cond_0
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    invoke-static {p2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzb(Landroid/os/Parcel;)V

    iget-object p1, p0, LmB2;->b:LsB2;

    iget-object p1, p1, LsB2;->b:LGB2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, LDB2;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, LDB2;-><init>(LGB2;I)V

    invoke-virtual {p1, p2}, LGB2;->c(Ljava/lang/Runnable;)V

    goto :goto_0

    :cond_1
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    invoke-static {p2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzb(Landroid/os/Parcel;)V

    iget-object p2, p0, LmB2;->c:Ljava/lang/Object;

    check-cast p2, LsB2;

    const-string v0, "hsdpStatusCode"

    invoke-virtual {p1, v0, p4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v4

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "HsdpClientImpl"

    if-nez v0, :cond_2

    const-string v0, "HsdpServiceListener.onStateChange: cannot find status code"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    const-string v0, "targetPackage"

    const-string v2, ""

    invoke-virtual {p1, v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v0, 0x4

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    const-string v5, " for target package: "

    if-eqz v2, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "HsdpServiceListener.onStateChange: "

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_4

    const-string p1, "HsdpServiceListener.onStateChange: cannot find target package"

    invoke-static {v1, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_4
    const/4 v2, 0x0

    const-string v6, "errorMessage"

    packed-switch v4, :pswitch_data_1

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Ignoring HSDP service unsupported status code: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_0

    :pswitch_1
    const-string p3, "HSDP service cancelled"

    invoke-virtual {p1, v6, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v1, LnB2;

    const/4 v6, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LnB2;-><init>(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;I)V

    invoke-static {p2, v3, v0, v1}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    goto :goto_2

    :pswitch_2
    move-object v2, p0

    new-instance p1, LpB2;

    const/4 p3, 0x1

    invoke-direct {p1, p0, v3, p3}, LpB2;-><init>(LmB2;Ljava/lang/String;I)V

    const/4 p3, 0x5

    invoke-static {p2, v3, p3, p1}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    goto :goto_2

    :pswitch_3
    move-object v2, p0

    const-string p3, "HSDP service error"

    invoke-virtual {p1, v6, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v1, LnB2;

    const/4 v6, 0x0

    invoke-direct/range {v1 .. v6}, LnB2;-><init>(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;I)V

    move-object p1, v1

    move-object v1, v2

    invoke-static {p2, v3, v0, p1}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    goto :goto_2

    :pswitch_4
    move-object v1, p0

    new-instance p1, LpB2;

    const/4 p3, 0x0

    invoke-direct {p1, p0, v3, p3}, LpB2;-><init>(LmB2;Ljava/lang/String;I)V

    invoke-static {p2, v3, v0, p1}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    :goto_1
    move-object v2, v1

    goto :goto_2

    :pswitch_5
    move-object v1, p0

    const/4 p1, 0x3

    invoke-static {p2, v3, p1, v2}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    goto :goto_1

    :pswitch_6
    move-object v1, p0

    invoke-static {p2, v3, p3, v2}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    goto :goto_1

    :pswitch_7
    move-object v1, p0

    const-string p3, "HSDP service unknown status"

    invoke-virtual {p1, v6, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v1, LnB2;

    const/4 v6, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LnB2;-><init>(Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;I)V

    invoke-static {p2, v3, v0, v1}, LsB2;->b(LsB2;Ljava/lang/String;ILjava/lang/Runnable;)V

    :goto_2
    return p4

    :pswitch_8
    move-object v2, p0

    const/4 p3, 0x2

    const/4 p4, 0x1

    if-eq p1, p4, :cond_6

    if-eq p1, p3, :cond_5

    const/4 p4, 0x0

    goto/16 :goto_3

    :cond_5
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    invoke-static {p2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzb(Landroid/os/Parcel;)V

    iget-object p1, v2, LmB2;->b:LsB2;

    iget-object p1, p1, LsB2;->b:LGB2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p2, LDB2;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, LDB2;-><init>(LGB2;I)V

    invoke-virtual {p1, p2}, LGB2;->c(Ljava/lang/Runnable;)V

    goto :goto_3

    :cond_6
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    invoke-static {p2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzb(Landroid/os/Parcel;)V

    iget-object p2, v2, LmB2;->c:Ljava/lang/Object;

    check-cast p2, Lrl0;

    const-string v0, "hsdpPrewarmStatusCode"

    invoke-virtual {p1, v0, p4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    const-string v3, "HsdpClientImpl"

    if-nez v0, :cond_7

    const-string v0, "HsdpServicePrewarmListener.onStateChange: cannot find status code"

    invoke-static {v3, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_7
    const/4 v0, 0x3

    invoke-static {v3, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "HsdpServicePrewarmListener.onStateChange: "

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_8
    const-string v0, ""

    const-string v3, "errorMessage"

    invoke-virtual {p1, v3, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eq v1, p3, :cond_a

    const/4 p3, 0x6

    if-eq v1, p3, :cond_9

    new-instance p3, Landroid/os/Bundle;

    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    const-string v0, "errorCode"

    invoke-virtual {p3, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {p3, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {p2, p3}, Lrl0;->onError(Landroid/os/Bundle;)V

    goto :goto_3

    :cond_9
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    invoke-interface {p2, p1}, Lrl0;->onCompleted(Landroid/os/Bundle;)V

    :cond_a
    :goto_3
    return p4

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
