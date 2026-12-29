.class public final LEx2;
.super Lcom/google/android/gms/location/LocationCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:[Landroid/location/Location;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(I[Landroid/location/Location;I)V
    .locals 0

    iput p1, p0, LEx2;->a:I

    iput-object p2, p0, LEx2;->b:[Landroid/location/Location;

    iput p3, p0, LEx2;->c:I

    invoke-direct {p0}, Lcom/google/android/gms/location/LocationCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLocationResult(Lcom/google/android/gms/location/LocationResult;)V
    .locals 4

    invoke-super {p0, p1}, Lcom/google/android/gms/location/LocationCallback;->onLocationResult(Lcom/google/android/gms/location/LocationResult;)V

    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationResult;->getLocations()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/Location;

    invoke-virtual {v0}, Landroid/location/Location;->getAccuracy()F

    move-result v1

    iget v2, p0, LEx2;->a:I

    int-to-float v2, v2

    cmpg-float v1, v1, v2

    iget-object v2, p0, LEx2;->b:[Landroid/location/Location;

    if-gtz v1, :cond_1

    const/4 v1, 0x0

    aput-object v0, v2, v1

    :cond_1
    invoke-virtual {v0}, Landroid/location/Location;->getAccuracy()F

    move-result v1

    iget v3, p0, LEx2;->c:I

    int-to-float v3, v3

    cmpg-float v1, v1, v3

    if-gtz v1, :cond_0

    const/4 v1, 0x1

    aput-object v0, v2, v1

    goto :goto_0

    :cond_2
    return-void
.end method
