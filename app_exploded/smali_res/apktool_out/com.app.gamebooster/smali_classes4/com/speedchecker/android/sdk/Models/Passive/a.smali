.class public final Lcom/speedchecker/android/sdk/Models/Passive/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/speedchecker/android/sdk/Models/Passive/PState;


# direct methods
.method public constructor <init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Passive/a;->b:Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iput-boolean p2, p0, Lcom/speedchecker/android/sdk/Models/Passive/a;->a:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Passive/a;->b:Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget-object v1, v0, Lcom/speedchecker/android/sdk/Models/Passive/PState;->listenersLooperForPState:[Landroid/os/Looper;

    const/4 v2, 0x0

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v3

    aput-object v3, v1, v2

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Models/Passive/a;->a:Z

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->access$000(Lcom/speedchecker/android/sdk/Models/Passive/PState;Z)V

    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void
.end method
