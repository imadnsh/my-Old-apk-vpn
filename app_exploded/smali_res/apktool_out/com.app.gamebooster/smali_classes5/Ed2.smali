.class public final synthetic LEd2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lum;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LEd2;->a:I

    iput-object p1, p0, LEd2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget v0, p0, LEd2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEd2;->b:Ljava/lang/Object;

    check-cast v0, Lym;

    iget-object v1, v0, Lym;->r:Ls90;

    invoke-virtual {v1}, Ls90;->l()F

    move-result v1

    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float v1, v1, v2

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iget-boolean v2, v0, Lym;->x:Z

    if-eq v1, v2, :cond_1

    iput-boolean v1, v0, Lym;->x:Z

    iget-object v0, v0, Lym;->o:LIU0;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    :cond_1
    return-void

    :pswitch_0
    iget-object v0, p0, LEd2;->b:Ljava/lang/Object;

    check-cast v0, LFd2;

    const/4 v1, 0x1

    iput-boolean v1, v0, LFd2;->k:Z

    return-void

    :pswitch_1
    iget-object v0, p0, LEd2;->b:Ljava/lang/Object;

    check-cast v0, LFd2;

    const/4 v1, 0x1

    iput-boolean v1, v0, LFd2;->k:Z

    return-void

    :pswitch_2
    iget-object v0, p0, LEd2;->b:Ljava/lang/Object;

    check-cast v0, LFd2;

    const/4 v1, 0x1

    iput-boolean v1, v0, LFd2;->k:Z

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
