.class public final LFL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(ILxb2;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LFL;->i:I

    .line 1
    iput p1, p0, LFL;->j:I

    iput-object p2, p0, LFL;->k:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LFL;->i:I

    .line 2
    iput-object p1, p0, LFL;->k:Ljava/lang/Object;

    iput p2, p0, LFL;->j:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LFL;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LFL;->k:Ljava/lang/Object;

    check-cast v0, Lxb2;

    invoke-interface {v0}, Lxb2;->c()I

    move-result v1

    iget v2, p0, LFL;->j:I

    if-ne v2, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, v2}, Lxb2;->b(I)V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LFL;->k:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    iget v1, p0, LFL;->j:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
