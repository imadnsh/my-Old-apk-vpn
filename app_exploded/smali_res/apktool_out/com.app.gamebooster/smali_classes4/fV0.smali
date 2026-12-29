.class public final synthetic LfV0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LhV0;


# direct methods
.method public synthetic constructor <init>(LhV0;I)V
    .locals 0

    iput p2, p0, LfV0;->a:I

    iput-object p1, p0, LfV0;->b:LhV0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LfV0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LfV0;->b:LhV0;

    iget-object v0, v0, LhV0;->g:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    if-eqz v0, :cond_0

    const-wide/16 v1, 0x0

    invoke-interface {v0, v1, v2}, LYI0;->W(J)J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_0
    new-instance v2, Lsd1;

    invoke-direct {v2, v0, v1}, Lsd1;-><init>(J)V

    return-object v2

    :pswitch_0
    iget-object v0, p0, LfV0;->b:LhV0;

    iget-wide v0, v0, LhV0;->i:J

    new-instance v2, Lsd1;

    invoke-direct {v2, v0, v1}, Lsd1;-><init>(J)V

    return-object v2

    :pswitch_1
    iget-object v0, p0, LfV0;->b:LhV0;

    invoke-virtual {v0}, LhV0;->t0()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
