.class public final synthetic Lqj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/features/overlay/OverlayService;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V
    .locals 0

    iput p2, p0, Lqj1;->a:I

    iput-object p1, p0, Lqj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lqj1;->a:I

    sget-object v1, LTi2;->a:LTi2;

    iget-object v2, p0, Lqj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    packed-switch v0, :pswitch_data_0

    sget-object v0, LAi1;->a:LAi1;

    iget-object v3, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    invoke-virtual {v3, v0}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    return-object v1

    :pswitch_0
    sget-object v0, LQi1;->a:LQi1;

    iget-object v3, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    invoke-virtual {v3, v0}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    return-object v1

    :pswitch_1
    sget-object v0, LCi1;->a:LCi1;

    iget-object v3, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    invoke-virtual {v3, v0}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    return-object v1

    :pswitch_2
    sget-object v0, LDi1;->a:LDi1;

    iget-object v3, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    invoke-virtual {v3, v0}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    return-object v1

    :pswitch_3
    iget-object v0, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    sget-object v3, Lyi1;->a:Lyi1;

    invoke-virtual {v0, v3}, Lgz2;->m(LRi1;)V

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->i()V

    return-object v1

    :pswitch_4
    sget v0, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->h()V

    iget-boolean v0, v2, Lcom/app/gamebooster/features/overlay/OverlayService;->o:Z

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Lcom/app/gamebooster/features/overlay/OverlayService;->o()V

    :cond_0
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
