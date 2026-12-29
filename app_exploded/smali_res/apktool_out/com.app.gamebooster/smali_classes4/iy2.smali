.class public final Liy2;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;


# direct methods
.method public constructor <init>(Landroid/os/Looper;Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;)V
    .locals 0

    iput-object p2, p0, Liy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;

    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 1

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v0, p0, Liy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;

    invoke-interface {v0, p1}, Lcom/speedchecker/android/sdk/Public/SpeedTestListener$GetBestServer;->getBestServerCallback(Lcom/speedchecker/android/sdk/Public/Server;)V

    return-void
.end method
