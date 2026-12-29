.class public Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private location:Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;
    .annotation runtime LJQ1;
        value = "location"
    .end annotation
.end field

.field private name:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "name"
    .end annotation
.end field

.field private url:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "url"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getLocation()Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;->location:Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;->name:Ljava/lang/String;

    return-object v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;->url:Ljava/lang/String;

    return-object v0
.end method

.method public setLocation(Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;->location:Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;

    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;->name:Ljava/lang/String;

    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServer;->url:Ljava/lang/String;

    return-void
.end method
