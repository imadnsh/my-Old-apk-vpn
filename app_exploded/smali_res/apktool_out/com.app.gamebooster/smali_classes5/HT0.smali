.class public final synthetic LHT0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LB72;


# direct methods
.method public synthetic constructor <init>(LB72;I)V
    .locals 0

    iput p2, p0, LHT0;->a:I

    iput-object p1, p0, LHT0;->b:LB72;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LHT0;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LUp1;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LpY0;->B(LUp1;Z)J

    move-result-wide v0

    iget-object v2, p0, LHT0;->b:LB72;

    invoke-interface {v2, v0, v1}, LB72;->d(J)V

    invoke-virtual {p1}, LUp1;->a()V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LUp1;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LpY0;->B(LUp1;Z)J

    move-result-wide v0

    iget-object v2, p0, LHT0;->b:LB72;

    invoke-interface {v2, v0, v1}, LB72;->d(J)V

    invoke-virtual {p1}, LUp1;->a()V

    goto :goto_0

    :pswitch_1
    check-cast p1, Lsd1;

    iget-wide v0, p1, Lsd1;->a:J

    sget-object p1, LZ81;->k:LqP1;

    iget-object v2, p0, LHT0;->b:LB72;

    invoke-interface {v2, v0, v1, p1}, LB72;->a(JLqP1;)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
