.class public final LiC2;
.super Lcom/google/android/gms/internal/playcore_hsdp/zzb;
.source "SourceFile"


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/IBinder;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Lql0;

.field public final synthetic g:Ljava/util/Map;

.field public final synthetic h:LnC2;


# direct methods
.method public constructor <init>(LnC2;Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;IILql0;Ljava/util/Map;)V
    .locals 0

    iput-object p2, p0, LiC2;->a:Ljava/lang/String;

    iput-object p3, p0, LiC2;->b:Ljava/lang/String;

    iput-object p4, p0, LiC2;->c:Landroid/os/IBinder;

    iput p5, p0, LiC2;->d:I

    iput p6, p0, LiC2;->e:I

    iput-object p7, p0, LiC2;->f:Lql0;

    iput-object p8, p0, LiC2;->g:Ljava/util/Map;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LiC2;->h:LnC2;

    const-string p1, "com.google.android.play.core.hsdp.protocol.IHpoaServiceListener"

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzb;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "com.google.ads"

    invoke-static {p1, v0}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->detectAdClick(Landroid/content/Intent;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public static safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "com.google.ads"

    invoke-static {p1, v0}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->detectAdClick(Landroid/content/Intent;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final zza(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 6

    const/4 p3, 0x0

    const/4 p4, 0x1

    if-ne p1, p4, :cond_9

    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zza(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    invoke-static {p2}, Lcom/google/android/gms/internal/playcore_hsdp/zzc;->zzb(Landroid/os/Parcel;)V

    const-string p2, "statusCode"

    const/16 v0, 0x2436

    invoke-virtual {p1, p2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result p1

    const/16 p2, 0x2441

    const-string v0, "HpoaClientImpl"

    if-eq p1, p2, :cond_8

    const/16 p2, 0x2442

    iget-object v1, p0, LiC2;->b:Ljava/lang/String;

    iget-object v2, p0, LiC2;->a:Ljava/lang/String;

    iget-object v3, p0, LiC2;->h:LnC2;

    if-eq p1, p2, :cond_6

    const-string p2, "callerId"

    const-string p3, "appId"

    const-string v4, "HPOA service is not available"

    iget-object v5, p0, LiC2;->f:Lql0;

    packed-switch p1, :pswitch_data_0

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "HPOA error: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    const/16 p3, 0x243e

    const-string v0, "errorMessage"

    if-ne p1, p3, :cond_0

    const-string p1, "HPOA internal error"

    invoke-virtual {p2, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/16 p3, 0x243f

    if-ne p1, p3, :cond_1

    const-string p1, "HPOA authentication error"

    invoke-virtual {p2, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const/16 p3, 0x2440

    if-ne p1, p3, :cond_2

    const-string p1, "HPOA invalid parameter"

    invoke-virtual {p2, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    const-string p1, "HPOA unknown error"

    invoke-virtual {p2, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v5, p2}, Lql0;->onError(Landroid/os/Bundle;)V

    iget-object p1, v3, LnC2;->a:LGB2;

    if-eqz p1, :cond_4

    new-instance p2, LDB2;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, LDB2;-><init>(LGB2;I)V

    invoke-virtual {p1, p2}, LGB2;->c(Ljava/lang/Runnable;)V

    return p4

    :pswitch_0
    const-string p1, "HPOA service requests to be disconnected"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, v3, LnC2;->a:LGB2;

    if-nez p1, :cond_3

    invoke-static {v0, v4}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return p4

    :cond_3
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v0, p3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, p2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p2, LeC2;

    const/4 p3, 0x1

    invoke-direct {p2, v3, v0, p3}, LeC2;-><init>(LnC2;Landroid/os/Bundle;I)V

    invoke-virtual {p1, p2}, LGB2;->a(Ljava/lang/Runnable;)V

    return p4

    :pswitch_1
    const-string p1, "HPOA UI detached"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-interface {v5}, Lql0;->onAffordanceEnded()V

    return p4

    :pswitch_2
    const-string p1, "HPOA UI to be removed"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return p4

    :pswitch_3
    const-string p1, "HPOA UI attached"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-interface {v5}, Lql0;->onAffordanceStarted()V

    return p4

    :pswitch_4
    const-string p1, "HPOA UI to be added"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return p4

    :pswitch_5
    const-string p1, "HPOA session ended"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, v3, LnC2;->a:LGB2;

    if-eqz p1, :cond_4

    new-instance p2, LDB2;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, LDB2;-><init>(LGB2;I)V

    invoke-virtual {p1, p2}, LGB2;->c(Ljava/lang/Runnable;)V

    :cond_4
    return p4

    :pswitch_6
    const-string p1, "HPOA session started"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, v3, LnC2;->a:LGB2;

    if-nez p1, :cond_5

    invoke-static {v0, v4}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return p4

    :cond_5
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v0, p3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, p2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p2, "windowToken"

    iget-object p3, p0, LiC2;->c:Landroid/os/IBinder;

    invoke-virtual {v0, p2, p3}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    const-string p2, "clientWindowWidthPx"

    iget p3, p0, LiC2;->d:I

    invoke-virtual {v0, p2, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string p2, "clientWindowHeightPx"

    iget p3, p0, LiC2;->e:I

    invoke-virtual {v0, p2, p3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    new-instance p2, LeC2;

    const/4 p3, 0x0

    invoke-direct {p2, v3, v0, p3}, LeC2;-><init>(LnC2;Landroid/os/Bundle;I)V

    invoke-virtual {p1, p2}, LGB2;->a(Ljava/lang/Runnable;)V

    return p4

    :cond_6
    iget-object p1, v3, LnC2;->b:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, LiC2;->g:Ljava/util/Map;

    invoke-static {v2, v1, p2, v0}, LXo2;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p2

    const/high16 v3, 0x20000000

    invoke-virtual {p2, v3}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    const/high16 v4, 0x10000

    invoke-virtual {v3, p2, v4}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-static {p1, p2, p3}, LiC2;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    return p4

    :cond_7
    invoke-static {v2, v1, v0}, LXo2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p2

    invoke-static {p1, p2}, LiC2;->safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Landroid/app/Activity;Landroid/content/Intent;)V

    return p4

    :cond_8
    const-string p1, "onStateChange: HPOA_SERVICE_NO_OP"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return p4

    :cond_9
    return p3

    :pswitch_data_0
    .packed-switch 0x2437
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
