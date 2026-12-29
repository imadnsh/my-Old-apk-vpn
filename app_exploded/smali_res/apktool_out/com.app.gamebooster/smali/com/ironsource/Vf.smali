.class public final Lcom/ironsource/Vf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Wf;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Vf$a;
    }
.end annotation


# static fields
.field public static final d:Lcom/ironsource/Vf$a;

.field private static e:Lcom/ironsource/Yf;


# instance fields
.field private final a:Lcom/ironsource/Yf;

.field private final b:Lcom/ironsource/wg;

.field private final c:Lcom/ironsource/wg;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/Vf$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/Vf$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/Vf;->d:Lcom/ironsource/Vf$a;

    new-instance v0, Lcom/ironsource/b6;

    sget-object v1, Lcom/ironsource/environment/thread/IronSourceThreadManager;->INSTANCE:Lcom/ironsource/environment/thread/IronSourceThreadManager;

    invoke-virtual {v1}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->getLevelPlayThread()Lcom/ironsource/environment/thread/b;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/b6;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    sput-object v0, Lcom/ironsource/Vf;->e:Lcom/ironsource/Yf;

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/ironsource/Vf;-><init>(Lcom/ironsource/Yf;Lcom/ironsource/wg;Lcom/ironsource/wg;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/Yf;Lcom/ironsource/wg;Lcom/ironsource/wg;)V
    .locals 1

    const-string v0, "engine"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "levelPlayDispatcher"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mainDispatcher"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ironsource/Vf;->a:Lcom/ironsource/Yf;

    .line 4
    iput-object p2, p0, Lcom/ironsource/Vf;->b:Lcom/ironsource/wg;

    .line 5
    iput-object p3, p0, Lcom/ironsource/Vf;->c:Lcom/ironsource/wg;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/Yf;Lcom/ironsource/wg;Lcom/ironsource/wg;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 6
    sget-object p1, Lcom/ironsource/Vf;->e:Lcom/ironsource/Yf;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 7
    sget-object p2, Lcom/ironsource/environment/thread/IronSourceThreadManager;->INSTANCE:Lcom/ironsource/environment/thread/IronSourceThreadManager;

    invoke-virtual {p2}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->getLevelPlayThread()Lcom/ironsource/environment/thread/b;

    move-result-object p2

    invoke-static {p2}, Lcom/ironsource/xg;->a(Lcom/ironsource/environment/thread/b;)Lcom/ironsource/wg;

    move-result-object p2

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 8
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-static {p3}, Lcom/ironsource/xg;->a(Landroid/os/Handler;)Lcom/ironsource/wg;

    move-result-object p3

    .line 9
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/Vf;-><init>(Lcom/ironsource/Yf;Lcom/ironsource/wg;Lcom/ironsource/wg;)V

    return-void
.end method

.method private final a(Ljava/lang/Runnable;JLcom/ironsource/wg;)Lcom/ironsource/Wf$a;
    .locals 3

    .line 4
    sget-object v0, Lcom/ironsource/environment/thread/a;->a:Lcom/ironsource/environment/thread/a$a;

    invoke-virtual {v0, p1}, Lcom/ironsource/environment/thread/a$a;->a(Ljava/lang/Runnable;)Lcom/ironsource/environment/thread/a;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/ironsource/Vf;->a:Lcom/ironsource/Yf;

    invoke-static {p2, p3}, LZX;->f(J)J

    move-result-wide p2

    new-instance v1, LQI1;

    const/16 v2, 0x1a

    invoke-direct {v1, v2, p4, p1}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, p2, p3, v1}, Lcom/ironsource/Yf;->a(JLjava/lang/Runnable;)Lcom/ironsource/Yf$a;

    move-result-object p1

    .line 6
    new-instance p2, Lcom/ironsource/Wf$a;

    invoke-direct {p2, p1}, Lcom/ironsource/Wf$a;-><init>(Lcom/ironsource/Yf$a;)V

    return-object p2
.end method

.method public static final synthetic a()Lcom/ironsource/Yf;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/Vf;->e:Lcom/ironsource/Yf;

    return-object v0
.end method

.method public static final synthetic a(Lcom/ironsource/Yf;)V
    .locals 0

    .line 2
    sput-object p0, Lcom/ironsource/Vf;->e:Lcom/ironsource/Yf;

    return-void
.end method

.method private static final a(Lcom/ironsource/wg;Lcom/ironsource/environment/thread/a;)V
    .locals 1

    .line 7
    new-instance v0, Lcom/ironsource/Vf$b;

    invoke-direct {v0, p1}, Lcom/ironsource/Vf$b;-><init>(Ljava/lang/Object;)V

    invoke-interface {p0, v0}, Lcom/ironsource/wg;->a(Lte0;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/wg;Lcom/ironsource/environment/thread/a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/Vf;->a(Lcom/ironsource/wg;Lcom/ironsource/environment/thread/a;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;
    .locals 1

    const-string v0, "task"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/Vf;->c:Lcom/ironsource/wg;

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ironsource/Vf;->a(Ljava/lang/Runnable;JLcom/ironsource/wg;)Lcom/ironsource/Wf$a;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/Runnable;J)Lcom/ironsource/Wf$a;
    .locals 1

    const-string v0, "task"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/Vf;->b:Lcom/ironsource/wg;

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/ironsource/Vf;->a(Ljava/lang/Runnable;JLcom/ironsource/wg;)Lcom/ironsource/Wf$a;

    move-result-object p1

    return-object p1
.end method
