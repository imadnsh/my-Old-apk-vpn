.class public final synthetic LoU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LlU0;


# direct methods
.method public synthetic constructor <init>(LlU0;I)V
    .locals 0

    iput p2, p0, LoU0;->a:I

    iput-object p1, p0, LoU0;->b:LlU0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LoU0;->a:I

    sget-object v1, LjU0;->f:LjU0;

    const/4 v2, 0x0

    iget-object v3, p0, LoU0;->b:LlU0;

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_0

    iput-boolean v2, v3, LlU0;->l:Z

    iget-object v0, v3, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->l()V

    :cond_0
    return-void

    :pswitch_0
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v3, LlU0;->n:Ljava/util/HashSet;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, v3, LlU0;->h:LIU0;

    invoke-virtual {v0}, LIU0;->o()V

    :cond_1
    return-void

    :pswitch_1
    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_3

    iput-boolean v2, v3, LlU0;->l:Z

    iget-object v0, v3, LlU0;->n:Ljava/util/HashSet;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, v3, LlU0;->h:LIU0;

    iget-object v1, v0, LIU0;->f:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v1, v0, LIU0;->b:LSU0;

    invoke-virtual {v1}, LSU0;->cancel()V

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x1

    iput v1, v0, LIU0;->R:I

    :cond_2
    const/4 v0, 0x0

    invoke-virtual {v3, v0}, LlU0;->setProgress(F)V

    :cond_3
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
