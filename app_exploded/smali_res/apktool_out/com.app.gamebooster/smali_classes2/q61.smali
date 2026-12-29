.class public final synthetic Lq61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LDM1;


# direct methods
.method public synthetic constructor <init>(LDM1;I)V
    .locals 0

    iput p2, p0, Lq61;->a:I

    iput-object p1, p0, Lq61;->b:LDM1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lq61;->a:I

    iget-object v1, p0, Lq61;->b:LDM1;

    packed-switch v0, :pswitch_data_0

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/ViewParent;->requestLayout()V

    invoke-virtual {v1}, LDM1;->e()V

    return-void

    :pswitch_0
    sget-object v0, Lcom/swmansion/rnscreens/NativeProxy;->a:Ljava/util/concurrent/ConcurrentHashMap;

    iget-boolean v0, v1, LDM1;->q:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, v1, LDM1;->q:Z

    invoke-virtual {v1, v1}, LDM1;->g(Landroid/view/ViewGroup;)V

    :cond_0
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
