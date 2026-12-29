.class public Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private appIds:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "appIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private locationTimeout:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "locationTimeout"
    .end annotation
.end field

.field private maxValidAccuracy:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxValidAccuracy"
    .end annotation
.end field

.field private maxValidTimeMs:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxValidTimeMs"
    .end annotation
.end field

.field private minValidAccuracy:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "minValidAccuracy"
    .end annotation
.end field

.field private type:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "type"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x64

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->minValidAccuracy:Ljava/lang/Integer;

    const/16 v0, 0x1f4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidAccuracy:Ljava/lang/Integer;

    const v0, 0xea60

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidTimeMs:Ljava/lang/Integer;

    const/16 v0, 0x2710

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->locationTimeout:Ljava/lang/Integer;

    const-string v0, "SC_MAIN"

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->type:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->appIds:Ljava/util/List;

    return-void
.end method

.method private allowForAppId(Landroid/content/Context;)Z
    .locals 3

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->getAppIds()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->getAppIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->getAppIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_1

    invoke-virtual {v2, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    return v1
.end method


# virtual methods
.method public getAppIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->appIds:Ljava/util/List;

    return-object v0
.end method

.method public getLocationTimeout(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->locationTimeout:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->locationTimeout:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_0
    const/16 p1, 0x2710

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public getMaxAccuracy(Landroid/content/Context;)I
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidAccuracy:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidAccuracy:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/16 p1, 0x1f4

    return p1
.end method

.method public getMaxValidTimeMs(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidTimeMs:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidTimeMs:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_0
    const p1, 0xea60

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public getMinAccuracy(Landroid/content/Context;)I
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->minValidAccuracy:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->minValidAccuracy:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/16 p1, 0x64

    return p1
.end method

.method public getType(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->type:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->type:Ljava/lang/String;

    return-object p1

    :cond_0
    const-string p1, "SC_MAIN"

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LocationHelper{minValidAccuracy="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->minValidAccuracy:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", maxValidTimeMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->maxValidTimeMs:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", type=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;->type:Ljava/lang/String;

    const-string v2, "\'}"

    invoke-static {v1, v2, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
