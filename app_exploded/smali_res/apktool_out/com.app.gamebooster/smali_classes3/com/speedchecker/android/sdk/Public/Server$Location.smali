.class public Lcom/speedchecker/android/sdk/Public/Server$Location;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/Public/Server;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Location"
.end annotation


# instance fields
.field private Accuracy:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "Accuracy"
    .end annotation
.end field

.field public City:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "City"
    .end annotation
.end field

.field public ContinentCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ContinentCode"
    .end annotation
.end field

.field public Country:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Country"
    .end annotation
.end field

.field public CountryCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CountryCode"
    .end annotation
.end field

.field private IPAddress:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "IPAddress"
    .end annotation
.end field

.field private Latitude:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "Latitude"
    .end annotation
.end field

.field private Longitude:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "Longitude"
    .end annotation
.end field

.field private PostCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "PostCode"
    .end annotation
.end field

.field final synthetic this$0:Lcom/speedchecker/android/sdk/Public/Server;


# direct methods
.method public constructor <init>(Lcom/speedchecker/android/sdk/Public/Server;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->this$0:Lcom/speedchecker/android/sdk/Public/Server;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string p1, ""

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->ContinentCode:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->CountryCode:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->PostCode:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->IPAddress:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->PostCode:Ljava/lang/String;

    return-object p0
.end method

.method public static synthetic access$002(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->PostCode:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$100(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->IPAddress:Ljava/lang/String;

    return-object p0
.end method

.method public static synthetic access$102(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->IPAddress:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$200(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/Double;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Latitude:Ljava/lang/Double;

    return-object p0
.end method

.method public static synthetic access$202(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/Double;)Ljava/lang/Double;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Latitude:Ljava/lang/Double;

    return-object p1
.end method

.method public static synthetic access$300(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/Double;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Longitude:Ljava/lang/Double;

    return-object p0
.end method

.method public static synthetic access$302(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/Double;)Ljava/lang/Double;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Longitude:Ljava/lang/Double;

    return-object p1
.end method

.method public static synthetic access$400(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/Double;
    .locals 0

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Accuracy:Ljava/lang/Double;

    return-object p0
.end method

.method public static synthetic access$402(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/Double;)Ljava/lang/Double;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Accuracy:Ljava/lang/Double;

    return-object p1
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Location{City=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', ContinentCode=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->ContinentCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', Country=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', CountryCode=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->CountryCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', PostCode=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->PostCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', IPAddress=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->IPAddress:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', Latitude="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Latitude:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", Longitude="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Longitude:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", Accuracy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Accuracy:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
