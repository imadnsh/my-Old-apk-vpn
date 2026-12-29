.class public final LQ22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR22;
.implements Lqd;
.implements LNw2;
.implements LrB2;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LRP;

    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LRP;-><init>(I)V

    .line 5
    iput-object v0, p0, LQ22;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(FF)V
    .locals 2

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Lu90;

    const v1, 0x3c23d70a    # 0.01f

    .line 8
    invoke-direct {v0, p1, p2, v1}, Lu90;-><init>(FFF)V

    .line 9
    iput-object v0, p0, LQ22;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ22;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SCLocationHelper:requestOneTimeLocation():onFailed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, LQ22;->a:Ljava/lang/Object;

    check-cast v0, Luy2;

    iget-object v1, v0, Luy2;->e:LDh2;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, LDh2;->a(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v0}, Luy2;->a()V

    return-void
.end method

.method public get(I)Ll90;
    .locals 0

    iget-object p1, p0, LQ22;->a:Ljava/lang/Object;

    check-cast p1, Lu90;

    return-object p1
.end method

.method public n(Landroid/location/Location;)V
    .locals 2

    const-string v0, "SCLocationHelper:requestOneTimeLocation():onNewLocation"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v0, p0, LQ22;->a:Ljava/lang/Object;

    check-cast v0, Luy2;

    iget-object v1, v0, Luy2;->e:LDh2;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, LDh2;->n(Landroid/location/Location;)V

    :cond_0
    invoke-virtual {v0}, Luy2;->a()V

    return-void
.end method

.method public zza()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, LQ22;->a:Ljava/lang/Object;

    check-cast v0, LDh2;

    iget-object v0, v0, LDh2;->a:Ljava/lang/Object;

    check-cast v0, Liw;

    iget-object v0, v0, Liw;->a:Landroid/content/Context;

    new-instance v1, LLB2;

    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v2

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v3

    const-string v4, "]  PID: ["

    const-string v5, "] "

    const-string v6, "UID: ["

    invoke-static {v2, v6, v3, v4, v5}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "AppUpdateListenerRegistry"

    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    new-instance v2, Landroid/content/IntentFilter;

    const-string v3, "com.google.android.play.core.install.ACTION_INSTALL_STATUS"

    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    return-object v1
.end method
