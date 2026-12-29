.class public final LJy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/LocationListener;


# instance fields
.field public final synthetic a:LNy2;


# direct methods
.method public constructor <init>(LNy2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJy2;->a:LNy2;

    return-void
.end method


# virtual methods
.method public final onLocationChanged(Landroid/location/Location;)V
    .locals 4

    iget-object v0, p0, LJy2;->a:LNy2;

    iget-boolean v1, v0, LNy2;->h:Z

    if-eqz v1, :cond_0

    const-string p1, "SCOldLocationManagerHelper::onLocationChanged::onLocationResult(): STOP!"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v0}, LNy2;->a()V

    return-void

    :cond_0
    iget v1, v0, LNy2;->b:I

    iget-wide v2, v0, LNy2;->a:J

    invoke-static {p1, v1, v2, v3}, LNy2;->e(Landroid/location/Location;IJ)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {v0, p1}, LNy2;->d(LNy2;Landroid/location/Location;)V

    iget-object p1, v0, LNy2;->c:Landroid/location/Location;

    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iget-object v1, v0, LNy2;->c:Landroid/location/Location;

    invoke-virtual {v1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iget-object v0, v0, LNy2;->c:Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getAccuracy()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {p1, v1, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "SCOldLocationManagerHelper::locationCallback::onLocationResult(): %f %f acc = %f"

    invoke-static {v0, p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
