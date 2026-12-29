.class public final synthetic LVs1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lbt1;


# direct methods
.method public synthetic constructor <init>(Lbt1;I)V
    .locals 0

    iput p2, p0, LVs1;->a:I

    iput-object p1, p0, LVs1;->b:Lbt1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LVs1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVs1;->b:Lbt1;

    iget-boolean v1, v0, Lbt1;->N:Z

    if-nez v1, :cond_0

    iget-object v1, v0, Lbt1;->r:LlY0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LlY0;

    invoke-interface {v1, v0}, LsQ1;->onContinueLoadingRequested(LtQ1;)V

    :cond_0
    return-void

    :pswitch_0
    iget-object v0, p0, LVs1;->b:Lbt1;

    invoke-virtual {v0}, Lbt1;->y()V

    return-void

    :pswitch_1
    iget-object v0, p0, LVs1;->b:Lbt1;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lbt1;->H:Z

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
