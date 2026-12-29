.class public final synthetic Lui;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Leo1;


# direct methods
.method public synthetic constructor <init>(Leo1;I)V
    .locals 0

    iput p2, p0, Lui;->a:I

    iput-object p1, p0, Lui;->b:Leo1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, Lui;->a:I

    check-cast p1, Ldo1;

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->q(Ldo1;Leo1;II)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->m(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_1
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->q(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_2
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->m(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_3
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->q(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_4
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->m(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_5
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->m(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_6
    invoke-virtual {p1}, Ldo1;->f()LbJ0;

    move-result-object v0

    sget-object v1, LbJ0;->a:LbJ0;

    iget-object v2, p0, Lui;->b:Leo1;

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-eq v0, v1, :cond_1

    invoke-virtual {p1}, Ldo1;->j()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Ldo1;->j()I

    move-result v0

    iget v1, v2, Leo1;->a:I

    sub-int/2addr v0, v1

    long-to-int v1, v3

    sub-int/2addr v0, v1

    int-to-long v3, v0

    const/16 v0, 0x20

    shl-long/2addr v3, v0

    int-to-long v0, v1

    const-wide v7, 0xffffffffL

    and-long/2addr v0, v7

    or-long/2addr v0, v3

    invoke-static {p1, v2}, Ldo1;->a(Ldo1;Leo1;)V

    iget-wide v3, v2, Leo1;->e:J

    invoke-static {v0, v1, v3, v4}, Lyx0;->c(JJ)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1, v5, v6}, Leo1;->q0(JFLkotlin/jvm/functions/Function1;)V

    goto :goto_2

    :cond_1
    :goto_1
    invoke-static {p1, v2}, Ldo1;->a(Ldo1;Leo1;)V

    iget-wide v0, v2, Leo1;->e:J

    invoke-static {v3, v4, v0, v1}, Lyx0;->c(JJ)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1, v5, v6}, Leo1;->q0(JFLkotlin/jvm/functions/Function1;)V

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_7
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->q(Ldo1;Leo1;II)V

    goto :goto_0

    :pswitch_8
    const/4 v0, 0x0

    iget-object v1, p0, Lui;->b:Leo1;

    invoke-static {p1, v1, v0, v0}, Ldo1;->q(Ldo1;Leo1;II)V

    goto/16 :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
