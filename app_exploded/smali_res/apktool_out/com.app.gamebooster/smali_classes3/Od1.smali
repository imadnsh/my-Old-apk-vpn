.class public final LOd1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LUd1;


# direct methods
.method public synthetic constructor <init>(LUd1;I)V
    .locals 0

    iput p2, p0, LOd1;->i:I

    iput-object p1, p0, LOd1;->j:LUd1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LOd1;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LOd1;->j:LUd1;

    invoke-virtual {v0}, LUd1;->d()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LOd1;->j:LUd1;

    invoke-virtual {v0}, LUd1;->c()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LOd1;->j:LUd1;

    invoke-virtual {v0}, LUd1;->d()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
