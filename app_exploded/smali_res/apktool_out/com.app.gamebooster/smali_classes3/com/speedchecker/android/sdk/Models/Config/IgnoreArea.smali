.class public Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private latitude:D
    .annotation runtime LJQ1;
        value = "latitude"
    .end annotation
.end field

.field private longitude:D
    .annotation runtime LJQ1;
        value = "longitude"
    .end annotation
.end field

.field private radius:J
    .annotation runtime LJQ1;
        value = "radius"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(DDJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->latitude:D

    .line 4
    iput-wide p3, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->longitude:D

    .line 5
    iput-wide p5, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->radius:J

    return-void
.end method


# virtual methods
.method public getLatitude()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->latitude:D

    return-wide v0
.end method

.method public getLongitude()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->longitude:D

    return-wide v0
.end method

.method public getRadius()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->radius:J

    return-wide v0
.end method

.method public setLatitude(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->latitude:D

    return-void
.end method

.method public setLongitude(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->longitude:D

    return-void
.end method

.method public setRadius(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;->radius:J

    return-void
.end method
