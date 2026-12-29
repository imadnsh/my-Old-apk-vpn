.class public final synthetic LU30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LDe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LU30;->a:I

    iput-object p1, p0, LU30;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LU30;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LU30;->b:Ljava/lang/Object;

    check-cast v0, LNd0;

    check-cast p1, LPc2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LU30;->b:Ljava/lang/Object;

    check-cast v0, LJ7;

    check-cast p1, Landroidx/media3/common/util/Clock;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->o(LJ7;Landroidx/media3/common/util/Clock;)LJ7;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, LU30;->b:Ljava/lang/Object;

    check-cast v0, LJ7;

    check-cast p1, Landroidx/media3/common/util/Clock;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->r(LJ7;Landroidx/media3/common/util/Clock;)LJ7;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
