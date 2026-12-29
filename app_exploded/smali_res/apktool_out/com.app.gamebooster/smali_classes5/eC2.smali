.class public final synthetic LeC2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LnC2;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LnC2;Landroid/os/Bundle;I)V
    .locals 0

    iput p3, p0, LeC2;->a:I

    iput-object p1, p0, LeC2;->b:LnC2;

    iput-object p2, p0, LeC2;->c:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LeC2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LeC2;->b:LnC2;

    iget-object v1, p0, LeC2;->c:Landroid/os/Bundle;

    :try_start_0
    iget-object v0, v0, LnC2;->a:LGB2;

    if-eqz v0, :cond_1

    iget-object v0, v0, LGB2;->k:Landroid/os/IInterface;

    check-cast v0, LIB2;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    check-cast v0, LhB2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zza()Landroid/os/Parcel;

    move-result-object v2

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzc(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 v1, 0x3

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zzb(ILandroid/os/Parcel;)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    throw v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    const-string v1, "HpoaClientImpl"

    const-string v2, "Failed to call hpoaService.endSession"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, LeC2;->b:LnC2;

    iget-object v1, p0, LeC2;->c:Landroid/os/Bundle;

    :try_start_1
    iget-object v0, v0, LnC2;->a:LGB2;

    if-eqz v0, :cond_3

    iget-object v0, v0, LGB2;->k:Landroid/os/IInterface;

    check-cast v0, LIB2;

    if-nez v0, :cond_2

    goto :goto_3

    :cond_2
    check-cast v0, LhB2;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zza()Landroid/os/Parcel;

    move-result-object v2

    invoke-static {v2, v1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzc(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/4 v1, 0x2

    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/internal/playcore_hsdp/zza;->zzb(ILandroid/os/Parcel;)V

    goto :goto_3

    :catch_1
    move-exception v0

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    throw v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    :goto_2
    const-string v1, "HpoaClientImpl"

    const-string v2, "Failed to call hpoaService.show"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_3
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
