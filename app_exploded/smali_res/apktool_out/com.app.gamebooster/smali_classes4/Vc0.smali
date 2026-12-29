.class public final LVc0;
.super LXc0;
.source "SourceFile"


# instance fields
.field public final synthetic a:LOe0;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:LG4;

.field public final synthetic d:LE4;

.field public final synthetic e:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;LOe0;Ljava/util/concurrent/atomic/AtomicReference;LG4;LE4;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVc0;->e:Landroidx/fragment/app/o;

    iput-object p2, p0, LVc0;->a:LOe0;

    iput-object p3, p0, LVc0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p4, p0, LVc0;->c:LG4;

    iput-object p5, p0, LVc0;->d:LE4;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, LVc0;->e:Landroidx/fragment/app/o;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->generateActivityResultKey()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LVc0;->a:LOe0;

    const/4 v3, 0x0

    invoke-interface {v2, v3}, LOe0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LS4;

    iget-object v3, p0, LVc0;->c:LG4;

    iget-object v4, p0, LVc0;->d:LE4;

    invoke-virtual {v2, v1, v0, v3, v4}, LS4;->d(Ljava/lang/String;LXN0;LG4;LE4;)LR4;

    move-result-object v0

    iget-object v1, p0, LVc0;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method
