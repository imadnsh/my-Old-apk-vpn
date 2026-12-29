.class public Lcom/speedchecker/android/sdk/Models/Config/Job;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private actionBufferExpireTime:J
    .annotation runtime LJQ1;
        value = "actionBufferExpireTime"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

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

.field private commands:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "commands"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command;",
            ">;"
        }
    .end annotation
.end field

.field private countries:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "countries"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private gridSize:J
    .annotation runtime LJQ1;
        value = "gridSize"
    .end annotation
.end field

.field public hourlyFrequency:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "hourlyFrequency"
    .end annotation
.end field

.field private id:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "id"
    .end annotation
.end field

.field private ignoreAreas:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "ignoreAreas"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;",
            ">;"
        }
    .end annotation
.end field

.field private sdkVersions:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "sdkVersions"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private testAreas:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "testAreas"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/TestArea;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->appIds:Ljava/util/List;

    .line 3
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->countries:Ljava/util/List;

    .line 4
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->sdkVersions:Ljava/util/List;

    .line 5
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->testAreas:Ljava/util/List;

    .line 6
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->ignoreAreas:Ljava/util/List;

    const-wide/16 v1, 0x0

    .line 7
    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->actionBufferExpireTime:J

    .line 8
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->commands:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/TestArea;",
            ">;",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;",
            ">;J",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command;",
            ">;)V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->countries:Ljava/util/List;

    .line 11
    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->sdkVersions:Ljava/util/List;

    const-wide/16 v0, 0x0

    .line 12
    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->actionBufferExpireTime:J

    .line 13
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->id:Ljava/lang/String;

    .line 14
    iput-object p2, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->appIds:Ljava/util/List;

    .line 15
    iput-object p3, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->testAreas:Ljava/util/List;

    .line 16
    iput-object p4, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->ignoreAreas:Ljava/util/List;

    .line 17
    iput-wide p5, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->gridSize:J

    .line 18
    iput-object p7, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->commands:Ljava/util/List;

    return-void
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

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->appIds:Ljava/util/List;

    return-object v0
.end method

.method public getCommands()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->commands:Ljava/util/List;

    return-object v0
.end method

.method public getCountries()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->countries:Ljava/util/List;

    return-object v0
.end method

.method public getGridSize()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->gridSize:J

    return-wide v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->id:Ljava/lang/String;

    return-object v0
.end method

.method public getIgnoreAreas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->ignoreAreas:Ljava/util/List;

    return-object v0
.end method

.method public getSdkVersions()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->sdkVersions:Ljava/util/List;

    return-object v0
.end method

.method public getTestAreas()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/TestArea;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->testAreas:Ljava/util/List;

    return-object v0
.end method

.method public setAppIds(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->appIds:Ljava/util/List;

    return-void
.end method

.method public setCommands(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/Command;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->commands:Ljava/util/List;

    return-void
.end method

.method public setGridSize(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->gridSize:J

    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->id:Ljava/lang/String;

    return-void
.end method

.method public setIgnoreAreas(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/IgnoreArea;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->ignoreAreas:Ljava/util/List;

    return-void
.end method

.method public setSdkVersions(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->sdkVersions:Ljava/util/List;

    return-void
.end method

.method public setTestAreas(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/TestArea;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Job;->testAreas:Ljava/util/List;

    return-void
.end method
