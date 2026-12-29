.class public final LKP;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroid/view/ViewGroup;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/fragment/app/E;

.field public final synthetic e:Landroidx/fragment/app/e;


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;Landroid/view/View;ZLandroidx/fragment/app/E;Landroidx/fragment/app/e;)V
    .locals 0

    iput-object p1, p0, LKP;->a:Landroid/view/ViewGroup;

    iput-object p2, p0, LKP;->b:Landroid/view/View;

    iput-boolean p3, p0, LKP;->c:Z

    iput-object p4, p0, LKP;->d:Landroidx/fragment/app/E;

    iput-object p5, p0, LKP;->e:Landroidx/fragment/app/e;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 4

    const-string v0, "anim"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LKP;->a:Landroid/view/ViewGroup;

    iget-object v0, p0, LKP;->b:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->endViewTransition(Landroid/view/View;)V

    iget-boolean v1, p0, LKP;->c:Z

    iget-object v2, p0, LKP;->d:Landroidx/fragment/app/E;

    if-nez v1, :cond_0

    iget v1, v2, Landroidx/fragment/app/E;->a:I

    const/4 v3, 0x3

    if-ne v1, v3, :cond_1

    :cond_0
    iget v1, v2, Landroidx/fragment/app/E;->a:I

    const-string v3, "viewToAnimate"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v0, p1}, LMm1;->a(ILandroid/view/View;Landroid/view/ViewGroup;)V

    :cond_1
    iget-object p1, p0, LKP;->e:Landroidx/fragment/app/e;

    iget-object v0, p1, Landroidx/fragment/app/e;->c:Landroidx/fragment/app/d;

    iget-object v0, v0, Landroidx/fragment/app/f;->a:Landroidx/fragment/app/E;

    invoke-virtual {v0, p1}, Landroidx/fragment/app/E;->c(LXX1;)V

    const/4 p1, 0x2

    invoke-static {p1}, Landroidx/fragment/app/x;->M(I)Z

    move-result p1

    if-eqz p1, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Animator from operation "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " has ended."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "FragmentManager"

    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    return-void
.end method
