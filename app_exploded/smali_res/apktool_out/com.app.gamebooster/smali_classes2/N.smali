.class public final LN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO;


# direct methods
.method public synthetic constructor <init>(LO;I)V
    .locals 0

    iput p2, p0, LN;->a:I

    iput-object p1, p0, LN;->b:LO;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget v0, p0, LN;->a:I

    iget-object v1, p0, LN;->b:LO;

    packed-switch v0, :pswitch_data_0

    new-instance v0, LhK0;

    invoke-direct {v0, v1}, LhK0;-><init>(Ldx;)V

    return-object v0

    :pswitch_0
    new-instance v0, LAw0;

    invoke-virtual {v1}, LO;->O()LaZ0;

    move-result-object v1

    invoke-direct {v0, v1}, LAw0;-><init>(LaZ0;)V

    return-object v0

    :pswitch_1
    invoke-virtual {v1}, LO;->O()LaZ0;

    move-result-object v6

    new-instance v7, LH;

    const/4 v0, 0x1

    invoke-direct {v7, p0, v0}, LH;-><init>(Ljava/lang/Object;I)V

    sget-object v0, LUg2;->a:LT10;

    invoke-static {v1}, LX10;->f(LlM;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LW10;->k:LW10;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Lzx;->o()Lig2;

    move-result-object v3

    const/4 v0, 0x0

    if-eqz v3, :cond_2

    if-eqz v6, :cond_1

    invoke-interface {v3}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, LUg2;->d(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    sget-object v0, Ldg2;->b:LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Ldg2;->c:Ldg2;

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lje0;->S(Ldg2;Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)LKU1;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_1
    const/16 v1, 0xd

    invoke-static {v1}, LUg2;->a(I)V

    throw v0

    :cond_2
    const/16 v1, 0xc

    invoke-static {v1}, LUg2;->a(I)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
