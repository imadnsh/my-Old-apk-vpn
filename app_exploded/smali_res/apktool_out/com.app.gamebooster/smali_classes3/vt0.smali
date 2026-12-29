.class public final Lvt0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# instance fields
.field public final synthetic a:Lst0;


# direct methods
.method public constructor <init>(LHu;Lst0;)V
    .locals 0

    iput-object p2, p0, Lvt0;->a:Lst0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 2

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lvt0;->a:Lst0;

    iget-object p1, p1, Lst0;->s:LZr2;

    if-eqz p1, :cond_1

    iget-object v0, p1, LZr2;->a:LVr2;

    iget-boolean v0, v0, LVr2;->m:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p1, LZr2;->b:LVr2;

    iget-object v0, p1, LVr2;->d:LEm0;

    iget-object p1, p1, LVr2;->a:LYs0;

    check-cast v0, LRl0;

    new-instance v1, LOl0;

    invoke-direct {v1, p1}, LOl0;-><init>(LYs0;)V

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public final onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
