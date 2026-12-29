.class public Lcom/speedchecker/android/sdk/Public/Model/UserObject;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public Client:Lcom/speedchecker/android/sdk/Public/Model/Client;
    .annotation runtime LJQ1;
        value = "Client"
    .end annotation
.end field

.field public Id:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "Id"
    .end annotation
.end field

.field public Location:Lcom/speedchecker/android/sdk/Public/Model/Location;
    .annotation runtime LJQ1;
        value = "Location"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Integer;Lcom/speedchecker/android/sdk/Public/Model/Client;Lcom/speedchecker/android/sdk/Public/Model/Location;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/UserObject;->Id:Ljava/lang/Integer;

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/UserObject;->Client:Lcom/speedchecker/android/sdk/Public/Model/Client;

    iput-object p3, p0, Lcom/speedchecker/android/sdk/Public/Model/UserObject;->Location:Lcom/speedchecker/android/sdk/Public/Model/Location;

    return-void
.end method
