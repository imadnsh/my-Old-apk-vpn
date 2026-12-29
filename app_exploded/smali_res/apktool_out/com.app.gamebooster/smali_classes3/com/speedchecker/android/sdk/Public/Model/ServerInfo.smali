.class public Lcom/speedchecker/android/sdk/Public/Model/ServerInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public ID:I

.field public Server:Ljava/lang/String;

.field public ServerLocation:Ljava/lang/String;

.field public download:Ljava/lang/String;

.field public ping:Ljava/lang/String;

.field public pingValue:I

.field public upload:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2710

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/Model/ServerInfo;->pingValue:I

    return-void
.end method
