.class public final LOI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# instance fields
.field public final synthetic a:LQI0;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(LQI0;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOI0;->a:LQI0;

    iput p2, p0, LOI0;->b:I

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LOI0;->a:LQI0;

    invoke-static {p1}, LQI0;->access$getLayoutHandlers$p(LQI0;)Landroid/util/SparseArray;

    move-result-object p1

    iget v0, p0, LOI0;->b:I

    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->remove(I)V

    return-void
.end method

.method public final onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 1

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 2

    const-string v0, "animation"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOI0;->a:LQI0;

    invoke-static {v0}, LQI0;->access$getLayoutHandlers$p(LQI0;)Landroid/util/SparseArray;

    move-result-object v0

    iget v1, p0, LOI0;->b:I

    check-cast p1, LeJ0;

    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method
