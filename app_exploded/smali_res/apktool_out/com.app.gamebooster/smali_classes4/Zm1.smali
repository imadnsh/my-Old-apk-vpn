.class public final LZm1;
.super LsG1;
.source "SourceFile"


# instance fields
.field public final b:LxS;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    const-string v0, "applicationContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, LsG1;-><init>()V

    new-instance v0, LoS;

    new-instance v1, Le91;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-direct {v0, p1, v1}, LoS;-><init>(Landroid/content/Context;LnS;)V

    new-instance v1, LxS;

    iget-object v2, v0, LoS;->c:LTs;

    invoke-direct {v1, v0, p1, v2}, LxS;-><init>(LoS;Landroid/content/Context;LTs;)V

    iput-object v1, p0, LZm1;->b:LxS;

    return-void
.end method


# virtual methods
.method public final c()V
    .locals 3

    iget-object v0, p0, LZm1;->b:LxS;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LuS;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LuS;-><init>(LxS;I)V

    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    new-array v2, v2, [Ljava/lang/Void;

    invoke-virtual {v1, v0, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void
.end method

.method public final q()V
    .locals 3

    iget-object v0, p0, LZm1;->b:LxS;

    iget-object v1, v0, LxS;->i:Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;

    if-eqz v1, :cond_0

    const-string v0, "ReactNative"

    const-string v1, "Inspector connection already open, nooping."

    invoke-static {v0, v1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    new-instance v1, LuS;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, LuS;-><init>(LxS;I)V

    sget-object v0, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Void;

    invoke-virtual {v1, v0, v2}, Landroid/os/AsyncTask;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void
.end method
