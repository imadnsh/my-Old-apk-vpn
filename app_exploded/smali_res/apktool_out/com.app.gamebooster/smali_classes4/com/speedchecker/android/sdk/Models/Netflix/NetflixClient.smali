.class public Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private asn:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "asn"
    .end annotation
.end field

.field private ip:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ip"
    .end annotation
.end field

.field private isp:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "isp"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getAsn()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;->asn:Ljava/lang/String;

    return-object v0
.end method

.method public getIp()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;->ip:Ljava/lang/String;

    return-object v0
.end method

.method public getIsp()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;->isp:Ljava/lang/String;

    return-object v0
.end method

.method public setAsn(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;->asn:Ljava/lang/String;

    return-void
.end method

.method public setIp(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;->ip:Ljava/lang/String;

    return-void
.end method

.method public setIsp(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixClient;->isp:Ljava/lang/String;

    return-void
.end method
