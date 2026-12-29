.class public final Lbd;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final i:Ljava/lang/ThreadLocal;


# instance fields
.field public final a:LcU1;

.field public final b:Ljava/util/ArrayList;

.field public final c:LK71;

.field public final d:Lk5;

.field public final e:Lgz2;

.field public f:Z

.field public g:F

.field public h:LQz0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Lbd;->i:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public constructor <init>(Lgz2;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LcU1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LcU1;-><init>(I)V

    iput-object v0, p0, Lbd;->a:LcU1;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lbd;->b:Ljava/util/ArrayList;

    new-instance v0, LK71;

    const/4 v2, 0x5

    invoke-direct {v0, p0, v2}, LK71;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lbd;->c:LK71;

    new-instance v0, Lk5;

    invoke-direct {v0, p0, v2}, Lk5;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lbd;->d:Lk5;

    iput-boolean v1, p0, Lbd;->f:Z

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lbd;->g:F

    iput-object p1, p0, Lbd;->e:Lgz2;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    iget-object v0, p0, Lbd;->e:Lgz2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/Looper;

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    if-ne v1, v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
