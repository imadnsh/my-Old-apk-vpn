.class public Lcom/speedchecker/android/sdk/Public/Server;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Public/Server$Location;
    }
.end annotation


# static fields
.field public static final CUSTOM_SERVER_ID:I


# instance fields
.field public CustomDownloadURL:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CustomDownloadURL"
    .end annotation
.end field

.field public CustomUploadURL:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CustomUploadURL"
    .end annotation
.end field

.field public Domain:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Domain"
    .end annotation
.end field

.field public DownloadFolderPath:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DownloadFolderPath"
    .end annotation
.end field

.field public Id:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "Id"
    .end annotation
.end field

.field public Location:Lcom/speedchecker/android/sdk/Public/Server$Location;
    .annotation runtime LJQ1;
        value = "Location"
    .end annotation
.end field

.field public Scheme:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Scheme"
    .end annotation
.end field

.field public Script:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Script"
    .end annotation
.end field

.field public ServerTime:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ServerTime"
    .end annotation
.end field

.field public UploadFolderPath:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "UploadFolderPath"
    .end annotation
.end field

.field public UserIP:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "UserIP"
    .end annotation
.end field

.field public UserISP:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "UserISP"
    .end annotation
.end field

.field public Version:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "Version"
    .end annotation
.end field

.field public closeServer:Ljava/lang/Boolean;
    .annotation runtime LJQ1;
        value = "closeServer"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Public/Server;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p0, p1}, Lcom/speedchecker/android/sdk/Public/Server;->copy(Lcom/speedchecker/android/sdk/Public/Server;)V

    return-void
.end method


# virtual methods
.method public copy(Lcom/speedchecker/android/sdk/Public/Server;)V
    .locals 3

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Version:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Version:Ljava/lang/Integer;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Scheme:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Scheme:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->Script:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Script:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->DownloadFolderPath:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->DownloadFolderPath:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->UploadFolderPath:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->UploadFolderPath:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->closeServer:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->closeServer:Ljava/lang/Boolean;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->UserIP:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->UserIP:Ljava/lang/String;

    iget-object v0, p1, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;

    new-instance v0, Lcom/speedchecker/android/sdk/Public/Server$Location;

    invoke-direct {v0, p0}, Lcom/speedchecker/android/sdk/Public/Server$Location;-><init>(Lcom/speedchecker/android/sdk/Public/Server;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->ServerTime:Ljava/lang/String;

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->ServerTime:Ljava/lang/String;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    if-eqz v1, :cond_1

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->ContinentCode:Ljava/lang/String;

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Public/Server$Location;->ContinentCode:Ljava/lang/String;

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Public/Server$Location;->CountryCode:Ljava/lang/String;

    iput-object v2, v0, Lcom/speedchecker/android/sdk/Public/Server$Location;->CountryCode:Ljava/lang/String;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$000(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$002(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$100(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$102(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$200(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$202(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/Double;)Ljava/lang/Double;

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$300(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/Double;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$302(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/Double;)Ljava/lang/Double;

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object p1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$400(Lcom/speedchecker/android/sdk/Public/Server$Location;)Ljava/lang/Double;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/speedchecker/android/sdk/Public/Server$Location;->access$402(Lcom/speedchecker/android/sdk/Public/Server$Location;Ljava/lang/Double;)Ljava/lang/Double;

    :cond_1
    :goto_0
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    check-cast p1, Lcom/speedchecker/android/sdk/Public/Server;

    iget-object p1, p1, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    invoke-virtual {v0, p1}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public printInfo()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    if-eqz v0, :cond_0

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    iget-object v1, v0, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    iget-object v0, v0, Lcom/speedchecker/android/sdk/Public/Server$Location;->Country:Ljava/lang/String;

    const-string v2, ", "

    invoke-static {v1, v2, v0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v0, ""

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Server{Id="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->Id:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", Domain=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', Version="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->Version:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", Location="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", Scheme=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->Scheme:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', Script=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->Script:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', DownloadFolderPath=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->DownloadFolderPath:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', UploadFolderPath=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->UploadFolderPath:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', closeServer="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->closeServer:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", UserIP=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->UserIP:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', UserISP=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->UserISP:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', CustomDownloadURL=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->CustomDownloadURL:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', CustomUploadURL=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Server;->CustomUploadURL:Ljava/lang/String;

    const-string v2, "\'}"

    invoke-static {v1, v2, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
