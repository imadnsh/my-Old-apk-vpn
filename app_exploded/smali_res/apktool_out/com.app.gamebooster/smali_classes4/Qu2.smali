.class public final LQu2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final g:Ljava/lang/String;


# instance fields
.field public final a:LnS1;

.field public final b:Landroid/content/Context;

.field public final c:Lpv2;

.field public final d:LBP0;

.field public final e:LSu2;

.field public final f:Lv62;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WorkForegroundRunnable"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LQu2;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lpv2;LBP0;LSu2;Lev2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LnS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LQu2;->a:LnS1;

    iput-object p1, p0, LQu2;->b:Landroid/content/Context;

    iput-object p2, p0, LQu2;->c:Lpv2;

    iput-object p3, p0, LQu2;->d:LBP0;

    iput-object p4, p0, LQu2;->e:LSu2;

    iput-object p5, p0, LQu2;->f:Lv62;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, LQu2;->c:Lpv2;

    iget-boolean v0, v0, Lpv2;->q:Z

    if-eqz v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LnS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LQu2;->f:Lv62;

    check-cast v1, Lev2;

    iget-object v2, v1, Lev2;->d:Lkp;

    new-instance v3, Lhr2;

    const/4 v4, 0x5

    invoke-direct {v3, v4, p0, v0}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3}, Lkp;->execute(Ljava/lang/Runnable;)V

    new-instance v2, Lp80;

    const/16 v3, 0x13

    invoke-direct {v2, v3, p0, v0}, Lp80;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v1, v1, Lev2;->d:Lkp;

    invoke-virtual {v0, v2, v1}, La1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, LQu2;->a:LnS1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LnS1;->h(Ljava/lang/Object;)Z

    return-void
.end method
