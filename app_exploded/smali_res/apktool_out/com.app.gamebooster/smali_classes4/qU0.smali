.class public final LqU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LlU0;


# direct methods
.method public constructor <init>(LlU0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, LqU0;->a:Z

    iput-object p1, p0, LqU0;->b:LlU0;

    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 3

    const-string v0, "v"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LlU0;

    iget-boolean v0, p0, LqU0;->a:Z

    iget-object v1, p0, LqU0;->b:LlU0;

    if-eqz v0, :cond_0

    invoke-virtual {v1}, LlU0;->e()V

    goto :goto_0

    :cond_0
    iget-object v0, v1, LlU0;->n:Ljava/util/HashSet;

    sget-object v2, LjU0;->f:LjU0;

    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, v1, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->o()V

    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    const-string v0, "v"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LlU0;

    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    return-void
.end method
