.class public final Lqz2;
.super Landroid/location/GnssStatus$Callback;
.source "SourceFile"


# instance fields
.field public final synthetic a:LBz2;


# direct methods
.method public constructor <init>(LBz2;)V
    .locals 0

    iput-object p1, p0, Lqz2;->a:LBz2;

    invoke-direct {p0}, Landroid/location/GnssStatus$Callback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onSatelliteStatusChanged(Landroid/location/GnssStatus;)V
    .locals 3

    iget-object v0, p0, Lqz2;->a:LBz2;

    iget-object v1, v0, LBz2;->C:Landroid/content/Context;

    const-string v2, "android.permission.ACCESS_FINE_LOCATION"

    invoke-virtual {v1, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_1

    invoke-static {p1}, Lwt2;->f(Landroid/location/GnssStatus;)Landroid/location/GpsStatus;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    invoke-static {v0, p1}, LBz2;->c(LBz2;Landroid/location/GpsStatus;)V

    return-void
.end method
