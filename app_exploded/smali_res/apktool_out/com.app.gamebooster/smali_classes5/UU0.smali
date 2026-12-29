.class public final LUU0;
.super LA;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LUU0;->c:I

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LA;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final F0()Lpq1;
    .locals 1

    iget v0, p0, LUU0;->c:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LtV1;

    invoke-direct {v0, p0}, LtV1;-><init>(LUU0;)V

    return-object v0

    :pswitch_0
    new-instance v0, LTU0;

    invoke-direct {v0, p0}, LTU0;-><init>(LUU0;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
