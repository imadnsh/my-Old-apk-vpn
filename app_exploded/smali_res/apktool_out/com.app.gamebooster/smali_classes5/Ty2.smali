.class public final synthetic LTy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/tasks/OnSuccessListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Liz2;

.field public final synthetic c:Landroid/location/Location;


# direct methods
.method public synthetic constructor <init>(Liz2;Landroid/location/Location;I)V
    .locals 0

    iput p3, p0, LTy2;->a:I

    iput-object p1, p0, LTy2;->b:Liz2;

    iput-object p2, p0, LTy2;->c:Landroid/location/Location;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 6

    iget v0, p0, LTy2;->a:I

    check-cast p1, Ljava/lang/Void;

    packed-switch v0, :pswitch_data_0

    const-string p1, "GeofenceHelper::registerGeofence::onSuccess"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, p0, LTy2;->b:Liz2;

    iget-object v0, p1, Liz2;->d:LTi0;

    iget-object p1, p1, Liz2;->c:Landroid/content/Context;

    invoke-static {p1}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object p1

    iget-object v1, p0, LTy2;->c:Landroid/location/Location;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "PREF:getTestFirstLocationsJson"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v2, 0x0

    const-string v3, "TEST_FIRST_LOCATIONS_JSON"

    invoke-virtual {p1, v3, v2}, LDz2;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-virtual {v0, v1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "PREF:setTestFirstLocationsJson: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-virtual {p1, v3, v2}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v0, v1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "PREF:setLastActiveTestGeofenceLocation: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "LAST_ACTIVE_TEST_GEOFENCE_LOCATION"

    invoke-virtual {p1, v1, v0}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object p1, p0, LTy2;->b:Liz2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "GeofenceHelper::registerBigGeofence::onSuccess"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p1, Liz2;->c:Landroid/content/Context;

    invoke-static {v0}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    iget-object v1, p0, LTy2;->c:Landroid/location/Location;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/SimpleLocation;

    move-result-object v1

    iget-object p1, p1, Liz2;->d:LTi0;

    invoke-virtual {p1, v1}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "PREF:setBigTestAreaLocationsJson: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v1, "TEST_BIG_AREA_LOCATION_JSON"

    invoke-virtual {v0, v1, p1}, LDz2;->q(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
