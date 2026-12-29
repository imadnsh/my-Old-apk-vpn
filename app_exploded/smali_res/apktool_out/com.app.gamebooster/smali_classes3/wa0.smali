.class public final synthetic Lwa0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lxa0;

.field public final synthetic c:Lza0;


# direct methods
.method public synthetic constructor <init>(Lxa0;Lza0;I)V
    .locals 0

    iput p3, p0, Lwa0;->a:I

    iput-object p1, p0, Lwa0;->b:Lxa0;

    iput-object p2, p0, Lwa0;->c:Lza0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lwa0;->a:I

    check-cast p1, Leo1;

    packed-switch v0, :pswitch_data_0

    if-eqz p1, :cond_0

    iget-object v0, p0, Lwa0;->c:Lza0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Leo1;->l0()I

    move-result v0

    invoke-virtual {p1}, Leo1;->i0()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    move p1, v0

    :goto_0
    invoke-static {v0, p1}, Ltx0;->a(II)J

    move-result-wide v0

    new-instance p1, Ltx0;

    invoke-direct {p1, v0, v1}, Ltx0;-><init>(J)V

    iget-object p1, p0, Lwa0;->b:Lxa0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    if-eqz p1, :cond_1

    iget-object v0, p0, Lwa0;->c:Lza0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Leo1;->l0()I

    move-result v0

    invoke-virtual {p1}, Leo1;->i0()I

    move-result p1

    goto :goto_2

    :cond_1
    const/4 v0, 0x0

    move p1, v0

    :goto_2
    invoke-static {v0, p1}, Ltx0;->a(II)J

    move-result-wide v0

    new-instance p1, Ltx0;

    invoke-direct {p1, v0, v1}, Ltx0;-><init>(J)V

    iget-object p1, p0, Lwa0;->b:Lxa0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
