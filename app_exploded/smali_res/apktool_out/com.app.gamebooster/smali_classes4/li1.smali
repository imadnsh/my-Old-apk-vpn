.class public final synthetic Lli1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Lte0;

.field public final synthetic d:Lte0;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lzz;


# direct methods
.method public synthetic constructor <init>(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;I)V
    .locals 0

    iput p6, p0, Lli1;->a:I

    iput p1, p0, Lli1;->b:F

    iput-object p2, p0, Lli1;->c:Lte0;

    iput-object p3, p0, Lli1;->d:Lte0;

    iput-object p4, p0, Lli1;->e:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, Lli1;->f:Lzz;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lli1;->a:I

    check-cast p1, LQc;

    move-object v5, p2

    check-cast v5, LXB;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    packed-switch v0, :pswitch_data_0

    const-string p2, "$this$AnimatedVisibility"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    iget v0, p0, Lli1;->b:F

    iget-object v1, p0, Lli1;->c:Lte0;

    iget-object v2, p0, Lli1;->d:Lte0;

    iget-object v3, p0, Lli1;->e:Lkotlin/jvm/functions/Function2;

    iget-object v4, p0, Lli1;->f:Lzz;

    invoke-static/range {v0 .. v6}, LFB1;->H(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;LXB;I)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const-string p2, "$this$AnimatedVisibility"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    iget v0, p0, Lli1;->b:F

    iget-object v1, p0, Lli1;->c:Lte0;

    iget-object v2, p0, Lli1;->d:Lte0;

    iget-object v3, p0, Lli1;->e:Lkotlin/jvm/functions/Function2;

    iget-object v4, p0, Lli1;->f:Lzz;

    invoke-static/range {v0 .. v6}, LFB1;->H(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;LXB;I)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
