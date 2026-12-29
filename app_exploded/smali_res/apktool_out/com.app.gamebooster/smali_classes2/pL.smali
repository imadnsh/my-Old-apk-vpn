.class public final LpL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    iput p2, p0, LpL;->i:I

    iput-object p1, p0, LpL;->j:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LpL;->i:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LLU;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLU;-><init>(I)V

    iget-object v1, p0, LpL;->j:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    new-instance v0, LLU;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LLU;-><init>(I)V

    iget-object v1, p0, LpL;->j:Lkotlin/jvm/functions/Function1;

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
