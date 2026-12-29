.class public Lcom/speedchecker/android/sdk/Models/Config/AppSettings;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public appIds:Ljava/util/List;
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

.field public expectedCollectionTimeSec:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "expectedCollectionTimeSec"
    .end annotation
.end field

.field public fusedLocationRequestInterval:Ljava/lang/Long;
    .annotation runtime LJQ1;
        value = "fusedLocationRequestInterval"
    .end annotation
.end field

.field public maxCollectionTimeSec:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxCollectionTimeSec"
    .end annotation
.end field

.field public maxValidLocationTime:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxValidLocationTime"
    .end annotation
.end field

.field public maxWorkerSessionTime:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxWorkerSessionTime"
    .end annotation
.end field

.field public passiveGridInterval:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "passiveGridInterval"
    .end annotation
.end field

.field public passiveGridSize:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "passiveGridSize"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->appIds:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->fusedLocationRequestInterval:Ljava/lang/Long;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->expectedCollectionTimeSec:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->maxCollectionTimeSec:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->maxValidLocationTime:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->maxWorkerSessionTime:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->passiveGridSize:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->passiveGridInterval:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public allowForAppId(Landroid/content/Context;)Z
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->appIds:Ljava/util/List;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->appIds:Ljava/util/List;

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
