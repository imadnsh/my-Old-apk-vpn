.class final Lcom/android/billingclient/api/zzcn;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private zza:Z

.field private zzb:Lte2;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    :try_start_0
    invoke-static {p1}, Lxe2;->b(Landroid/content/Context;)V

    invoke-static {}, Lxe2;->a()Lxe2;

    move-result-object p1

    sget-object v0, Lys;->e:Lys;

    invoke-virtual {p1, v0}, Lxe2;->c(LE00;)Lwe2;

    move-result-object p1

    const-string v0, "PLAY_BILLING_LIBRARY"

    const-string v1, "proto"

    new-instance v2, LL00;

    invoke-direct {v2, v1}, LL00;-><init>(Ljava/lang/String;)V

    new-instance v1, Lcom/android/billingclient/api/zzcm;

    invoke-direct {v1}, Lcom/android/billingclient/api/zzcm;-><init>()V

    invoke-virtual {p1, v0, v2, v1}, Lwe2;->a(Ljava/lang/String;LL00;LNd2;)LO02;

    move-result-object p1

    iput-object p1, p0, Lcom/android/billingclient/api/zzcn;->zzb:Lte2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/android/billingclient/api/zzcn;->zza:Z

    return-void
.end method


# virtual methods
.method public final zza(Lcom/google/android/gms/internal/play_billing/zzji;)V
    .locals 4

    iget-boolean v0, p0, Lcom/android/billingclient/api/zzcn;->zza:Z

    const-string v1, "BillingLogger"

    if-eqz v0, :cond_0

    const-string p1, "Skipping logging since initialization failed."

    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/android/billingclient/api/zzcn;->zzb:Lte2;

    new-instance v2, LLk;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v3}, LLk;-><init>(Ljava/lang/Object;LUk;)V

    check-cast v0, LO02;

    invoke-virtual {v0, v2}, LO02;->j(LLk;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    const-string p1, "logging failed."

    invoke-static {v1, p1}, Lcom/google/android/gms/internal/play_billing/zzc;->zzn(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
