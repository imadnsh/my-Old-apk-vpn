.class public final synthetic LIK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LIK0;->a:I

    iput p1, p0, LIK0;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LIK0;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LxM0;

    iget v1, p0, LIK0;->b:I

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LxM0;-><init>(II)V

    return-object v0

    :pswitch_0
    new-instance v0, LHK0;

    iget v1, p0, LIK0;->b:I

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LHK0;-><init>(II)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
