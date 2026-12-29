.class public final LVy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/LocationListener;


# instance fields
.field public final synthetic a:Ljz2;


# direct methods
.method public constructor <init>(Ljz2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVy2;->a:Ljz2;

    return-void
.end method


# virtual methods
.method public final onLocationChanged(Landroid/location/Location;)V
    .locals 4

    if-nez p1, :cond_0

    const-string p1, "! PassiveLocationHelper::useLocationManager: Location == NULL"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, LVy2;->a:Ljz2;

    iget v1, v0, Ljz2;->b:I

    iget-wide v2, v0, Ljz2;->a:J

    invoke-static {p1, v1, v2, v3}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0, p1}, Ljz2;->c(Ljz2;Landroid/location/Location;)V

    :cond_1
    return-void
.end method

.method public final onProviderDisabled(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final onProviderEnabled(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public final onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    return-void
.end method
