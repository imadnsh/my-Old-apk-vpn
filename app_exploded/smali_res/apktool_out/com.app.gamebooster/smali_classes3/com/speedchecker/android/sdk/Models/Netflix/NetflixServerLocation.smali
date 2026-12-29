.class public Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private city:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "city"
    .end annotation
.end field

.field private country:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "country"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getCity()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;->city:Ljava/lang/String;

    return-object v0
.end method

.method public getCountry()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;->country:Ljava/lang/String;

    return-object v0
.end method

.method public setCity(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;->city:Ljava/lang/String;

    return-void
.end method

.method public setCountry(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Netflix/NetflixServerLocation;->country:Ljava/lang/String;

    return-void
.end method
