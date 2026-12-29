.class public Lcom/speedchecker/android/sdk/Public/Model/Client;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public ApplicationHash:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ApplicationHash"
    .end annotation
.end field

.field public Id:I
    .annotation runtime LJQ1;
        value = "Id"
    .end annotation
.end field

.field public LicenseId:J
    .annotation runtime LJQ1;
        value = "LicenseId"
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Client;->Id:I

    const-wide/16 v0, 0x21e

    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Public/Model/Client;->LicenseId:J

    const/16 v0, 0x2f

    if-ne p1, v0, :cond_0

    const-string p1, "21089d9a169e7b7bed8ee88029d2ff65"

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Client;->ApplicationHash:Ljava/lang/String;

    return-void

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Client;->ApplicationHash:Ljava/lang/String;

    return-void
.end method
