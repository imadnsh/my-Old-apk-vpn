.class public final Le9;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LET;


# direct methods
.method public synthetic constructor <init>(LET;I)V
    .locals 0

    iput p2, p0, Le9;->i:I

    iput-object p1, p0, Le9;->j:LET;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Le9;->i:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LMd1;

    iget-object p1, p0, Le9;->j:LET;

    iget-object v0, p1, LET;->e:LCT;

    iget-boolean v0, v0, LCT;->a:Z

    if-eqz v0, :cond_0

    iget-object p1, p1, LET;->d:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LPU;

    iget-object p1, p0, Le9;->j:LET;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    new-instance v0, LL8;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
