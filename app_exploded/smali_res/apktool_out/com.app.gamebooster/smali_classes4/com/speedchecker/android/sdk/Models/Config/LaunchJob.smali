.class public Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;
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

.field public commands:Ljava/util/List;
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

.field public countries:Ljava/util/List;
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

.field public launchFrequency:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "launchFrequency"
    .end annotation
.end field

.field public launchMode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "launchMode"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->appIds:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->launchMode:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->launchFrequency:Ljava/lang/Double;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->commands:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/LaunchJob;->countries:Ljava/util/List;

    return-void
.end method
