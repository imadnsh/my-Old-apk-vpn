.class public final Lut0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lst0;

.field public final synthetic b:LSq2;


# direct methods
.method public constructor <init>(Lst0;LSq2;)V
    .locals 0

    iput-object p1, p0, Lut0;->a:Lst0;

    iput-object p2, p0, Lut0;->b:LSq2;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 3

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lut0;->a:Lst0;

    sget v0, Lst0;->w:I

    invoke-virtual {p1}, Lst0;->h()V

    iget-object p1, p1, Lst0;->s:LZr2;

    if-eqz p1, :cond_0

    iget-object v0, p1, LZr2;->a:LVr2;

    iget-object v1, v0, LVr2;->l:Ljava/lang/Object;

    monitor-enter v1

    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, v0, LVr2;->m:Z

    iput-boolean v2, v0, LVr2;->p:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    iget-object p1, p1, LZr2;->a:LVr2;

    invoke-virtual {p1}, LVr2;->e()V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_0
    :goto_0
    iget-object p1, p0, Lut0;->b:LSq2;

    invoke-virtual {p1}, LSq2;->a()V

    return-void
.end method
