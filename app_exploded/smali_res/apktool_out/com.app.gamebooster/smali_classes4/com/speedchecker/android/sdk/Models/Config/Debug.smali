.class public Lcom/speedchecker/android/sdk/Models/Config/Debug;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final UNIQUE_ID_GDPR_MODE:Ljava/lang/String; = "gdpr"

.field public static final UNIQUE_ID_NO_MODE:Ljava/lang/String; = "no"

.field public static final UNIQUE_ID_YES_MODE:Ljava/lang/String; = "yes"


# instance fields
.field private debugCmds:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "debugCommands"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/DebugCmd;",
            ">;"
        }
    .end annotation
.end field

.field private sendUniqueID:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "sendUniqueID"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Debug;->debugCmds:Ljava/util/List;

    const-string v0, "gdpr"

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Debug;->sendUniqueID:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getDebugCmds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/DebugCmd;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Debug;->debugCmds:Ljava/util/List;

    return-object v0
.end method

.method public getSendUniqueID()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Debug;->sendUniqueID:Ljava/lang/String;

    return-object v0
.end method

.method public setSendUniqueID(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Debug;->sendUniqueID:Ljava/lang/String;

    return-void
.end method
