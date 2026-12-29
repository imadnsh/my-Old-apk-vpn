.class public final LC91;
.super LOQ;
.source "SourceFile"


# instance fields
.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LKU1;I)V
    .locals 0

    iput p2, p0, LC91;->c:I

    invoke-direct {p0, p1}, LOQ;-><init>(LKU1;)V

    return-void
.end method


# virtual methods
.method public final D0(LKU1;)LNQ;
    .locals 2

    iget v0, p0, LC91;->c:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LC91;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LC91;-><init>(LKU1;I)V

    return-object v0

    :pswitch_0
    new-instance v0, LC91;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LC91;-><init>(LKU1;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final t0()Z
    .locals 1

    iget v0, p0, LC91;->c:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x1

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
