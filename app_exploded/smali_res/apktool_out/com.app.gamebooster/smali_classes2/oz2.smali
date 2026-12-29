.class public final Loz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/GpsStatus$Listener;


# instance fields
.field public final synthetic a:LBz2;


# direct methods
.method public constructor <init>(LBz2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Loz2;->a:LBz2;

    return-void
.end method


# virtual methods
.method public final onGpsStatusChanged(I)V
    .locals 2

    iget-object p1, p0, Loz2;->a:LBz2;

    iget-object v0, p1, LBz2;->C:Landroid/content/Context;

    const-string v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v0, v1}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p1, LBz2;->D:Landroid/location/LocationManager;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->getGpsStatus(Landroid/location/GpsStatus;)Landroid/location/GpsStatus;

    move-result-object v0

    invoke-static {p1, v0}, LBz2;->c(LBz2;Landroid/location/GpsStatus;)V

    return-void
.end method
