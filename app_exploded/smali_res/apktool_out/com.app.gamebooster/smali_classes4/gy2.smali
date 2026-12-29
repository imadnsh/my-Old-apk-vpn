.class public final Lgy2;
.super Lcom/google/android/gms/location/LocationCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ltx2;


# direct methods
.method public synthetic constructor <init>(Ltx2;I)V
    .locals 0

    iput p2, p0, Lgy2;->a:I

    iput-object p1, p0, Lgy2;->b:Ltx2;

    invoke-direct {p0}, Lcom/google/android/gms/location/LocationCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLocationResult(Lcom/google/android/gms/location/LocationResult;)V
    .locals 5

    iget v0, p0, Lgy2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgy2;->b:Ltx2;

    check-cast v0, Ljz2;

    const-string v1, "PassiveLocationHelper::fusedLocationCallback::onLocationResult()"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationResult;->getLocations()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/location/Location;

    iget v2, v0, Ljz2;->b:I

    iget-wide v3, v0, Ljz2;->a:J

    invoke-static {v1, v2, v3, v4}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v0, v1}, Ljz2;->c(Ljz2;Landroid/location/Location;)V

    goto :goto_0

    :cond_2
    :goto_1
    return-void

    :pswitch_0
    iget-object v0, p0, Lgy2;->b:Ltx2;

    check-cast v0, Luy2;

    iget-boolean v1, v0, Luy2;->i:Z

    if-eqz v1, :cond_3

    const-string p1, "SCLocationHelper::locationCallback::onLocationResult(): STOP!"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {v0}, Luy2;->a()V

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationResult;->getLocations()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/location/Location;

    iget v2, v0, Luy2;->b:I

    iget-wide v3, v0, Luy2;->a:J

    invoke-static {v1, v2, v3, v4}, LUr2;->e(Landroid/location/Location;IJ)Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-static {v0, v1}, Luy2;->e(Luy2;Landroid/location/Location;)V

    iget-object v1, v0, Luy2;->c:Landroid/location/Location;

    invoke-virtual {v1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iget-object v2, v0, Luy2;->c:Landroid/location/Location;

    invoke-virtual {v2}, Landroid/location/Location;->getLongitude()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    iget-object v3, v0, Luy2;->c:Landroid/location/Location;

    invoke-virtual {v3}, Landroid/location/Location;->getAccuracy()F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "SCLocationHelper::locationCallback::onLocationResult(): %f %f acc = %f"

    invoke-static {v2, v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_6
    :goto_3
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
