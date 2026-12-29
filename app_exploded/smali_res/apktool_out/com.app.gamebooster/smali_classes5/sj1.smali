.class public final synthetic Lsj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/features/overlay/OverlayService;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V
    .locals 0

    iput p2, p0, Lsj1;->a:I

    iput-object p1, p0, Lsj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lsj1;->a:I

    iget-object v1, p0, Lsj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    new-instance v2, Lxi1;

    iget-object v3, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v3, LuD1;

    iget-object v3, v3, LuD1;->a:Lg02;

    invoke-virtual {v3}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXi1;

    iget-boolean v3, v3, LXi1;->n:Z

    invoke-direct {v2, v3}, Lxi1;-><init>(Z)V

    invoke-virtual {v0, v2}, Lgz2;->m(LRi1;)V

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->j()V

    return-void

    :pswitch_0
    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->a()V

    return-void

    :pswitch_1
    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v1}, Lcom/app/gamebooster/features/overlay/OverlayService;->a()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
