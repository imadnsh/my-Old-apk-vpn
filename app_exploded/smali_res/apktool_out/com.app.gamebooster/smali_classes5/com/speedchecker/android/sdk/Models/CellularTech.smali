.class public Lcom/speedchecker/android/sdk/Models/CellularTech;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final _2G:I = 0x0

.field private static final _3G:I = 0x1

.field private static final _4G:I = 0x2

.field private static final _5G:I = 0x3

.field private static final _UNKNOWN:I = -0x1


# instance fields
.field private currentTech:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, LSw2;->t(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    return-void

    :cond_0
    invoke-static {p1}, LSw2;->A(I)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x1

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    return-void

    :cond_1
    invoke-static {p1}, LSw2;->H(I)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 p1, 0x2

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    return-void

    :cond_2
    invoke-static {p1}, LSw2;->M(I)Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 p1, 0x3

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    return-void

    :cond_3
    const/4 p1, -0x1

    iput p1, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    return-void
.end method


# virtual methods
.method public getTech()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    return v0
.end method

.method public getTechStr()Ljava/lang/String;
    .locals 2

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    if-nez v0, :cond_0

    const-string v0, "2G"

    return-object v0

    :cond_0
    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    const-string v0, "3G"

    return-object v0

    :cond_1
    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    const-string v0, "4G"

    return-object v0

    :cond_2
    const/4 v1, 0x3

    if-ne v0, v1, :cond_3

    const-string v0, "5G"

    return-object v0

    :cond_3
    const-string v0, "UNKNOWN"

    return-object v0
.end method

.method public isEqual(Lcom/speedchecker/android/sdk/Models/CellularTech;)Z
    .locals 1

    if-eqz p1, :cond_0

    iget v0, p0, Lcom/speedchecker/android/sdk/Models/CellularTech;->currentTech:I

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/CellularTech;->getTech()I

    move-result p1

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
