.class public Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServers;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private client:Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;
    .annotation runtime LJQ1;
        value = "client"
    .end annotation
.end field

.field private targets:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "targets"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServers;->targets:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public getClient()Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServers;->client:Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;

    return-object v0
.end method

.method public getTargets()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServers;->targets:Ljava/util/List;

    return-object v0
.end method

.method public setClient(Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServers;->client:Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;

    return-void
.end method

.method public setTargets(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServers;->targets:Ljava/util/List;

    return-void
.end method
